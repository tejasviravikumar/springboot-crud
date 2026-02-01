package com.example.project.models;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity // It uses JPA dependency to map the classes into database
@Data // It uses lombok dependency to reduce the boiler plate code
public class Todo {
    @Id // It uses JPA dedency to mark a field as primary key
    @GeneratedValue // It uses JPA dependency to automatically generate values (auto-increment)
    Long id;

    @NotBlank // It uses Jakarta Validation to ensure its not null ,empty or only spaces
    @Schema(name="title", example = "Complete spring boot") // From Swagger/OpenAPI used only for documentation
    String title;

    Boolean isCompleted;

}
