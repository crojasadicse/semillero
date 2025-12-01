package com.semillero.test1.service.impl;




import java.time.LocalDateTime;
import java.util.List;


import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.semillero.test1.commons.IPaginationCommons;
import com.semillero.test1.commons.PaginationModel;
import com.semillero.test1.dto.StateRequestDto;
import com.semillero.test1.dto.StateResponseDto;
import com.semillero.test1.exception.ResourceNotFoundException;
import com.semillero.test1.mappers.StateMapper;
import com.semillero.test1.models.StateEntity;
import com.semillero.test1.repository.IStateRepository;
import com.semillero.test1.service.IStateService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StateServiceImpl implements IStateService {

    private final IStateRepository iStateRepository;
    private final StateMapper stateMapper;    
    private final EntityManager entityManager;

    @Override
    public StateResponseDto save(StateRequestDto stateRequestDto) {
        StateEntity stateEntity = stateMapper.toEntity(stateRequestDto);

        StateEntity savedEntity = iStateRepository.save(stateEntity);
        return stateMapper.toDto(savedEntity);

    }

    @Override
    public StateResponseDto update(Long id, StateRequestDto stateRequestDto) {
        StateEntity existing = iStateRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("No existe el IdEstado"));
        StateEntity stateEntity = stateMapper.toEntity(stateRequestDto);

        BeanUtils.copyProperties(stateEntity, existing, "idState", "createdAt");
        existing.setUpdatedAt(LocalDateTime.now());
        StateEntity updatedEntity = iStateRepository.save(existing);
        return stateMapper.toDto(updatedEntity);

    }

    @Override
    public StateResponseDto findById(Long id) {
        StateEntity existing = iStateRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("No existe el IdEstado"));
        return stateMapper.toDto(existing);
    }

    @Override
    public StateResponseDto delete(Long id) {
        StateEntity existing = iStateRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("No existe el IdEstado"));

        iStateRepository.delete(existing);
        return stateMapper.toDto(existing);

    }

    @Override
    public List<StateResponseDto> findAll() {
        List<StateEntity> entities = iStateRepository.findAll();
        return stateMapper.toDtoList(entities);
    }

    @Override
    public PageImpl<StateResponseDto> getPagination(PaginationModel paginationModel) {
        Integer page = paginationModel.getPageNumber();
        Integer rowPage = paginationModel.getRowsPerPage();

        Pageable pageable =  PageRequest.of(page, rowPage);

        Long totalRegistros = 0L;
        
        String sql = "SELECT new com.semillero.test1.dto.StateResponseDto " 
        + "(s.idState, s.stateDescription, s.stateComment, s.createdAt, s.updatedAt) FROM StateEntity s";
        
        String sqlCount = " SELECT COUNT(s.idState) FROM StateEntity s";

        TypedQuery<StateResponseDto> query = entityManager.createQuery(sql,StateResponseDto.class);
        query.setFirstResult((int)pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        TypedQuery<Long> queryCount = entityManager.createQuery(sqlCount, Long.class);

        List<StateResponseDto> results = query.getResultList();
        totalRegistros = queryCount.getSingleResult();

        return new PageImpl<>(results, pageable, totalRegistros);
            

        
    }




}
