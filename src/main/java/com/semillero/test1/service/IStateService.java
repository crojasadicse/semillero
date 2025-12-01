package com.semillero.test1.service;



import java.util.List;


import com.semillero.test1.commons.ICrudCommonsDto;
import com.semillero.test1.commons.IPaginationCommons;
import com.semillero.test1.dto.StateRequestDto;
import com.semillero.test1.dto.StateResponseDto;


public interface IStateService extends ICrudCommonsDto< StateRequestDto, StateResponseDto, Long> , IPaginationCommons<StateResponseDto> {

    List<StateResponseDto> findAll();

}
