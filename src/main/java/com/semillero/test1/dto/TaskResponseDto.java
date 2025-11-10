package com.semillero.test1.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TaskResponseDto {
    private Long idTask;
    private String taskTitle;
    private String taskDescription;
    private Long idState;
    private String stateDescription;
    private Long userId;
    private String createdAt;
    private String updatedAt;

    TaskResponseDto(Long idTask, String taskTitle, String taskDescription, Long idState, String stateDescription, Long userId, java.time.LocalDateTime createdAt, java.time.LocalDateTime updatedAt) {
        this.idTask = idTask;
        this.taskTitle = taskTitle;
        this.taskDescription = taskDescription;
        this.idState = idState;
        this.stateDescription = stateDescription;
        this.userId = userId;
        this.createdAt = createdAt != null ? createdAt.toString() : null;
        this.updatedAt = updatedAt != null ? updatedAt.toString() : null;
    }
}
