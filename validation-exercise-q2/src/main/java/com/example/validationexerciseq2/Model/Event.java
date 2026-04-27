package com.example.validationexerciseq2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Data
@AllArgsConstructor
public class Event {

    @NotNull
    // min 100 to make sure there will be 3 digit at least as length must be over 2
    @Min(value = 100, message = "id length must be over 2 digits")
    private int id;

    @NotEmpty
    @Size(min = 15) // length more than 15
    private String description;

    @NotNull
    @Min(value = 25, message = "event capacity must be over 25")
    @PositiveOrZero
    private int capacity;

    //               --EXTRA variable from me
    // jsonIgnore to avoid getting a big list of users when the user only want events
    @JsonIgnore
    private ArrayList<User> users;

    @NotNull
    //JsonFormat to make the date look clean
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH-mm-ss")
    @FutureOrPresent(message = "Start date should be today or in the future")
    //LocalDateTime requires the time hours minutes seconds
    private LocalDateTime startDate;

    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH-mm-ss")
    @FutureOrPresent(message = "End date should be today or in the future")
    private LocalDateTime endDate;

    // to get the users list and to avoid null pointer exception
    public ArrayList<User> getUsers() {
        if (this.users == null){
            //if the user list is null create new array
            this.users = new ArrayList<>();
        }
        return this.users;
    }
}
