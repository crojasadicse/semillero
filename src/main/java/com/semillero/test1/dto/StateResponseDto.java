package com.semillero.test1.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StateResponseDto {
    private Long idState;
    private String stateDescription;
    private String stateComment;
    private String updatedAt;
    private String createdAt;

    @JsonIgnore
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    
    public StateResponseDto(Long idState, String stateDescription, String stateComment, LocalDateTime createdAt, LocalDateTime updatedAt) {

        this.idState = idState;
        this.stateDescription = stateDescription;
        this.stateComment = stateComment;
        this.createdAt = createdAt != null ? createdAt.format(formatter) : null;
        this.updatedAt = updatedAt != null ? updatedAt.format(formatter) : null;
    }

}
