package com.semillero.test1.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.semillero.test1.dto.StateRequestDto;
import com.semillero.test1.dto.StateResponseDto;
import com.semillero.test1.mappers.StateMapper;
import com.semillero.test1.models.StateEntity;
import com.semillero.test1.repository.IStateRepository;
import com.semillero.test1.service.impl.StateServiceImpl;


@ExtendWith(MockitoExtension.class)
public class StateServiceImplTest {

    @Mock
    private IStateRepository iStateRepository;

    @Mock
    private StateMapper stateMapper;

    @InjectMocks
    private StateServiceImpl stateService;


    private StateRequestDto requestDto;
    private StateEntity entity;
    private StateEntity savedEntity;
    private StateResponseDto responseDto;    

    @BeforeEach
    void setup() {
        requestDto = new StateRequestDto();
        requestDto.setStateDescription("Descripción de prueba");
        requestDto.setStateComment("Comentario de prueba");

        entity = new StateEntity();
        entity.setStateDescription("Descripción de prueba");
        entity.setStateComment("Comentario de prueba");

        savedEntity = new StateEntity();
        savedEntity.setStateDescription("Descripción de prueba");
        savedEntity.setStateComment("Comentario de prueba");

        responseDto = new StateResponseDto();
        responseDto.setStateDescription("Descripción de prueba");
        responseDto.setStateComment("Comentario de prueba");
    }    

    @Test
    void save() {



        when(stateMapper.toEntity(requestDto)).thenReturn(entity);
        when(iStateRepository.save(entity)).thenReturn(savedEntity);
        when(stateMapper.toDto(savedEntity)).thenReturn(responseDto);

        // Act
        StateResponseDto result = stateService.save(requestDto);

        // Assert
        assertEquals(responseDto, result);
    }

}
