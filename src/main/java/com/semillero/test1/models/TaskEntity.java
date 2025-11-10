package com.semillero.test1.models;

import java.time.LocalDateTime;

import com.semillero.test1.dto.TaskResponseDto;

import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@SqlResultSetMapping(
    name = "TaskResponseDtoMapping",
    classes = @ConstructorResult(
        targetClass = TaskResponseDto.class,
        columns = {
            @ColumnResult(name = "idTask", type = Long.class),
            @ColumnResult(name = "taskTitle", type = String.class),
            @ColumnResult(name = "taskDescription", type = String.class),
            @ColumnResult(name = "idState", type = Long.class),
            @ColumnResult(name = "stateDescription", type = String.class),
            @ColumnResult(name = "userId", type = Long.class),
            @ColumnResult(name = "createdAt", type = String.class),
            @ColumnResult(name = "updatedAt", type = String.class)
        }
    )
)



@Table(name = "tasks")
public class TaskEntity  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_task")
    private Long idTask;

    @Column(name = "task_title")
    private String taskTitle;

    @Column(name = "task_description")
    private String taskDescription;


    
    @ManyToOne
    @JoinColumn(name = "id_state")
    private StateEntity state;

    

    @Column(name = "id_user")
    private Long idUser;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;


    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }       
    
}


