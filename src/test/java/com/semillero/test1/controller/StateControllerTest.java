package com.semillero.test1.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.semillero.test1.dto.StateRequestDto;
import com.semillero.test1.dto.StateResponseDto;

import com.semillero.test1.models.StateEntity;
import com.semillero.test1.service.IStateService;



@ExtendWith(MockitoExtension.class)
public class StateControllerTest {

    private final StateRequestDto STATE_REQUESTDTO = new StateRequestDto();
    private final StateResponseDto STATE_RESPONSEDTO = new StateResponseDto();
    private final StateEntity STATE = new StateEntity();
    private final Long ID = 1L;

    @Mock
    IStateService stateService;

    // @Mock
    // StateMapper stateMapper;

    @InjectMocks
    StateController stateController;

    @BeforeEach
    public void setup() {
        
        STATE.setIdState(1L);
        STATE.setStateDescription("Descripción de prueba");
        STATE.setStateComment("Comentario de prueba");
        STATE.setCreatedAt( LocalDateTime.of(2024, 1, 1, 10, 0, 0) );
        STATE.setUpdatedAt( LocalDateTime.of(2024, 1, 1, 10, 0, 0) );
        
        STATE_RESPONSEDTO.setIdState(1L);
        STATE_RESPONSEDTO.setStateDescription("Descripción de prueba");
        STATE_RESPONSEDTO.setStateComment("Comentario de prueba");
        STATE_RESPONSEDTO.setCreatedAt("01-01-2024 10:00:00");
        STATE_RESPONSEDTO.setUpdatedAt("01-01-2024 10:00:00");

        STATE_REQUESTDTO.setStateDescription("Descripción de prueba");
        STATE_REQUESTDTO.setStateComment("Comentario de prueba");
    }

    @Test
    public void create(){

        var expected = ResponseEntity.status(HttpStatus.CREATED).body(STATE_RESPONSEDTO);

        when(stateService.save(STATE_REQUESTDTO)).thenReturn(STATE_RESPONSEDTO);
        ResponseEntity<StateResponseDto> response = stateController.create(STATE_REQUESTDTO);
        

        assertEquals(expected, response);

    }

    @Test
    public void update(){
        var expected = ResponseEntity.status(HttpStatus.OK).body(STATE_RESPONSEDTO);

        when(stateService.update(ID, STATE_REQUESTDTO)).thenReturn(STATE_RESPONSEDTO);
        ResponseEntity<StateResponseDto> response = stateController.update(ID, STATE_REQUESTDTO);
        

        assertEquals(expected, response);

    }

    @Test
    public void get(){

        var expected = ResponseEntity.status(HttpStatus.OK).body(STATE_RESPONSEDTO);
        when(stateService.findById(ID)).thenReturn(STATE_RESPONSEDTO);
        ResponseEntity<StateResponseDto> response = stateController.get(ID);

        assertEquals(expected, response);

    }


}
