package com.semillero.test1.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.semillero.test1.dto.TaskResponseDto;
import com.semillero.test1.models.TaskEntity;

public interface ITaskRepository extends JpaRepository<TaskEntity, Long> {


    // @Query("SELECT new com.semillero.test1.dto.TaskResponseDto(t.idTask, t.taskTitle, t.taskDescription, t.state.idState as idState, s.stateDescription, t.userId, t.createdAt, t.updatedAt) "
    //         + "FROM TaskEntity t JOIN StateEntity s ")
    // List<TaskResponseDto> findAllToDto();
    @Query("SELECT new com.semillero.test1.dto.TaskResponseDto "
            + "(t.idTask, t.taskTitle, t.taskDescription, t.state.idState as idState, s.stateDescription, t.idUser as userId, t.createdAt, t.updatedAt) "
            + "FROM TaskEntity t JOIN StateEntity s ON t.state.idState = s.idState")
    List<TaskResponseDto> findAllToDto();

    @Query("SELECT new com.semillero.test1.dto.TaskResponseDto "
            + "(t.idTask, t.taskTitle, t.taskDescription, t.state.idState as idState, s.stateDescription, t.idUser as userId, t.createdAt, t.updatedAt) "
            + "FROM TaskEntity t JOIN StateEntity s ON t.state.idState = s.idState")
    List<TaskResponseDto> findAllToDtoPageable(Pageable pageable);

}
