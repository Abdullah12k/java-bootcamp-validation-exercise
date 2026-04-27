package com.example.validationexerciseq2.Controller;

import com.example.validationexerciseq2.ApiResponse.ApiResponse;
import com.example.validationexerciseq2.Model.Event;
import com.example.validationexerciseq2.Model.User;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getEvents(){
        return ResponseEntity.status(200).body(events);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEvents(@RequestBody @Valid Event event, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (event.getEndDate().isBefore(event.getStartDate())){
            return ResponseEntity.status(400).body(new ApiResponse("End date can not be before start date"));
        }
        for (Event e: events){
            if (e.getId() == event.getId()){
                return ResponseEntity.status(400).body(new ApiResponse("event id is used"));
            }
        }
        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("event added"));
    }

    @PutMapping("/update-event/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable int id, @RequestBody @Valid Event event, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId() == id){
                events.set(i, event);
                return ResponseEntity.status(200).body(new ApiResponse("event updated"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("event not found"));
    }

    @DeleteMapping("/delete-event/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable int id){
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId() == id){
                events.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("event deleted"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("event not found"));
    }
    @PutMapping("/change-capacity/{id}")
    public ResponseEntity<?> changeCapacity(@PathVariable int id, @RequestBody @Valid Event event, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId() == id){
                events.get(i).setCapacity(event.getCapacity());
                return ResponseEntity.status(200).body(new ApiResponse("Capacity Changed"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("there is no event with the given id"));
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<?> searchByEventId(@PathVariable int id){
        for (Event e : events){
            if (e.getId() == id){
                return ResponseEntity.status(200).body(e);
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("There is no event with the given id"));
    }

    //                --EXTRA endpoints from me

    @PostMapping("/add-user/{id}")
    public ResponseEntity<?> addUser(@PathVariable int id, @RequestBody @Valid User user,Errors errors) {
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId() == id) {
                for (int j = 0; j < events.get(i).getUsers().size(); j++) {
                    if (events.get(i).getUsers().get(j).getUserId() == user.getUserId()){
                        return ResponseEntity.status(400).body(new ApiResponse("user id used"));
                    }
                }
                if (events.get(i).getUsers().size() >= events.get(i).getCapacity()) {
                    return ResponseEntity.status(400).body(new ApiResponse("Event is full"));
                }
                events.get(i).getUsers().add(user);
                events.get(i).setCapacity(events.get(i).getCapacity() -1);
                return ResponseEntity.status(200).body(new ApiResponse("User added"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }

    @DeleteMapping("/delete-user/{id}/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable int id, @PathVariable int userId){
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId() == id){
            for (int j = 0; j < events.get(i).getUsers().size(); j++) {
                if (events.get(i).getUsers().get(j).getUserId() == userId) {
                    events.get(i).getUsers().remove(j);
                    events.get(i).setCapacity(events.get(i).getCapacity() + 1);
                    return ResponseEntity.status(200).body(new ApiResponse("user removed"));
                }
            }
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("user not found"));
    }


    @GetMapping("/get-user/{id}")
    public ResponseEntity<?> getUser(@PathVariable int id){
        for (Event e: events){
            if (e.getId() == id){
                return ResponseEntity.status(200).body(e.getUsers());
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("no event found with the given id"));
    }


}
