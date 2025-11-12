package com.semillero.test1.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.BeanUtils;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.semillero.test1.dto.TaskRequestDto;
import com.semillero.test1.dto.TaskResponseDto;
import com.semillero.test1.exception.ResourceNotFoundException;
import com.semillero.test1.mappers.TaskMapper;
import com.semillero.test1.models.StateEntity;
import com.semillero.test1.models.TaskEntity;
import com.semillero.test1.repository.IStateRepository;
import com.semillero.test1.repository.ITaskRepository;
import com.semillero.test1.service.ITaskService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
@Transactional
public class TaskServiceImpl implements  ITaskService {


    private final ITaskRepository iTaskRepository;
    private final TaskMapper taskMapper;
    private final IStateRepository iStateRepository;
    private final EntityManager entityManager;

    @Override
    public TaskResponseDto save(TaskRequestDto taskRequestDto) {

        //convertir dto a entity
        TaskEntity taskEntity = taskMapper.toEntity(taskRequestDto);

        // buscar el estado
        Long idState = taskRequestDto.getIdState();
        StateEntity stateEntity = iStateRepository.findById(idState).orElseThrow(() -> new ResourceNotFoundException("No existe el IdEstado"));
        
        // asignar el estado a la tarea (task)
        taskEntity.setState(stateEntity);

        // guardar la tarea

        TaskEntity savedEntity = iTaskRepository.save(taskEntity);
        return taskMapper.toDto(savedEntity);



    }

    @Override
    public TaskResponseDto update(Long id, TaskRequestDto entity) {
        TaskEntity existing = iTaskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        TaskEntity taskEntity = taskMapper.toEntity(entity);

        BeanUtils.copyProperties(taskEntity, existing, "idTask", "createdAt");
        existing.setUpdatedAt(LocalDateTime.now());
        TaskEntity updatedEntity = iTaskRepository.save(existing);
        return taskMapper.toDto(updatedEntity);

    }

    @Override
    public TaskResponseDto findById(Long id) {
        TaskEntity existing = iTaskRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("No existe el IdTask"));
        return taskMapper.toDto(existing);

    }

    @Override
    public TaskResponseDto delete(Long id) {
        TaskEntity existing = iTaskRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("No existe el IdTask"));
        iTaskRepository.delete(existing);
        return taskMapper.toDto(existing);

    }

    @Override
    public List<TaskResponseDto> getAll() {
        List<TaskEntity> tasks = iTaskRepository.findAll();
        return taskMapper.toDtoList(tasks);
    }

    @Override
    public List<TaskResponseDto> findAllToDto() {
        return iTaskRepository.findAllToDto();
    }

    // -------------------------------------------------

    @Override
    public List<TaskResponseDto> findAllToDtoWithEntityManager() {
        String jpql = "SELECT new com.semillero.test1.dto.TaskResponseDto(t.idTask, t.taskTitle, t.taskDescription, t.state.idState as idState, s.stateDescription, t.idUser as userId, t.createdAt, t.updatedAt) "
                + "FROM TaskEntity t JOIN StateEntity s ON t.state.idState = s.idState";
        return entityManager.createQuery(jpql, TaskResponseDto.class).getResultList();
    }

    @Override
    public List<TaskResponseDto> findAllToDtoWithEntityManagerQuery() {

        
        String jpql = "SELECT new com.semillero.test1.dto.TaskResponseDto(t.idTask, t.taskTitle, t.taskDescription, t.state.idState as idState, s.stateDescription, t.idUser as userId, t.createdAt, t.updatedAt) "
                + "FROM TaskEntity t JOIN StateEntity s ON t.state.idState = s.idState "
                + "WHERE t.idTask = :idTask";

         TypedQuery<TaskResponseDto> query = entityManager.createQuery(jpql, TaskResponseDto.class);
         //Query queryNative = entityManager.createNativeQuery("");
         query.setParameter("idTask", 3L);

        return query.getResultList();

        
    }

    @Override
    public List<TaskResponseDto> findAllToDtoWithEntityManagerQueryNative() {

        String sqlNative = "SELECT t.id_task as idTask, t.task_title as taskTitle, t.task_description as taskDescription, t.id_state as idState, s.state_description as stateDescription, t.id_user as userId, t.created_at as createdAt, t.updated_at as updatedAt "
                + "FROM tasks t JOIN states s ON t.id_state = s.id_state WHERE t.id_task = :idTask";

         Query queryNative = entityManager.createNativeQuery(sqlNative, "TaskResponseDtoMapping");
         queryNative.setParameter("idTask", 3L);

         @SuppressWarnings("unchecked")
         List<TaskResponseDto> resultList = queryNative.getResultList();

         return resultList;

    }

    @Override
    public List<TaskResponseDto> findAllToDtoWithEntityManagerQueryNativeTuple() {

        String sqlNative = "SELECT t.id_task as idTask, t.task_title as taskTitle, t.task_description as taskDescription, "
                + "t.id_state as idState, s.state_description as stateDescription, t.id_user as userId, t.created_at as createdAt, t.updated_at as updatedAt "
                + "FROM tasks t JOIN states s ON t.id_state = s.id_state WHERE t.id_task = :idTask";


         Query queryNative = entityManager.createNativeQuery(sqlNative);
         queryNative.setParameter("idTask", 3L);

         @SuppressWarnings("unchecked")
         List<Object[]> resultList = queryNative.getResultList();

         List<TaskResponseDto> taskResponseDtos = new ArrayList<>();
            for (Object[] row : resultList) {

                TaskResponseDto dto = new TaskResponseDto();

                dto.setIdTask(((Number) row[0]).longValue());
                dto.setTaskTitle((String) row[1]);
                dto.setTaskDescription((String) row[2]);
                dto.setIdState(((Number) row[3]).longValue());
                dto.setStateDescription((String) row[4]);
                dto.setUserId(((Number) row[5]).longValue());
                dto.setCreatedAt(row[6] != null ? row[6].toString() : null);
                dto.setUpdatedAt(row[7] != null ? row[7].toString() : null);
                taskResponseDtos.add(dto);
            }

         return taskResponseDtos;        

    }

    @Override
    public Page<TaskResponseDto> findAllToDtoPageable( Integer page, Integer size) {
 
        Sort sort = Sort.by(Sort.Direction.ASC, "idTask");
        Pageable pageable = PageRequest.of(page, size,sort);
        
        List<TaskResponseDto> pageResult = iTaskRepository.findAllToDtoPageable(pageable);
        return new PageImpl<>(pageResult, pageable, pageResult.size());

    }


}
