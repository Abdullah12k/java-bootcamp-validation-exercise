package com.example.validationexerciseq2.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//                     --EXTRA class from me
@Data
@AllArgsConstructor
public class User {
    @NotNull
    @Positive
    private int userId;

    @NotEmpty
    @Size(min = 4, max = 15, message = "name must be between 4 and 15 letters")
    private String name;
}
