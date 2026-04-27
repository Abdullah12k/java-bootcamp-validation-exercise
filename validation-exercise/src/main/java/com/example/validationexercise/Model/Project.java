package com.example.validationexercise.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {

    @NotNull(message = "id should not be null")
    @Min(100) // so the id become over 2 digits
    private int id;

    @NotEmpty(message = "title must be not null")
    @Size(min = 9) // length more than 8
    private String title;

    @NotEmpty(message = "description cant be null")
    @Size(min = 15) // length more than 15
    private String description;

    @NotEmpty(message = "status must be not null")
    @Pattern(regexp = "Not Started|In Progress|Completed")
    private String status;

    @NotEmpty
    @Size(min = 7) // length more than 6
    private String companyName;




}
