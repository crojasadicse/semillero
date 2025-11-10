package com.semillero.test1.service;


import java.util.List;

import com.semillero.test1.commons.ICrudCommonsDto;
import com.semillero.test1.dto.TaskRequestDto;
import com.semillero.test1.dto.TaskResponseDto;


public interface ITaskService extends ICrudCommonsDto< TaskRequestDto, TaskResponseDto, Long>  {

    // Métodos específicos para la entidad Task
    List<TaskResponseDto> getAll();
    List<TaskResponseDto> findAllToDto();
    List<TaskResponseDto> findAllToDtoWithEntityManager();
    List<TaskResponseDto> findAllToDtoWithEntityManagerQuery();
    List<TaskResponseDto> findAllToDtoWithEntityManagerQueryNative();
    List<TaskResponseDto> findAllToDtoWithEntityManagerQueryNativeTuple();



}
