package com.example.validationexercise.Controller;

import com.example.validationexercise.Api.ApiResponse;
import com.example.validationexercise.Model.Project;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    ArrayList<Project> projects = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getProjects(){
        return ResponseEntity.status(200).body(projects);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProject(@RequestBody @Valid Project project, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        for( Project p: projects){
            if (project.getCompanyName().equalsIgnoreCase(p.getCompanyName())){
                if (project.getId() == p.getId()){
                    return ResponseEntity.status(400).body(new ApiResponse("id cant be the same as another project id in same company"));
                }
            }
        }
        projects.add(project);
        return ResponseEntity.status(200).body(new ApiResponse("Project added"));
    }

    @PutMapping("/update-project/{id}")
    public ResponseEntity<?> updateProject(@PathVariable int id, @RequestBody @Valid Project project, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        for (int i = 0; i < projects.size(); i++) {

            if (projects.get(i).getId() == id){
                String current = projects.get(i).getStatus().toLowerCase();
                String next = project.getStatus().toLowerCase();

                if (current.equals("not started") && !next.equals("in progress")) {
                    return ResponseEntity.status(400).body(new ApiResponse("Must move from Not Started to In Progress"));
                }

                if (current.equals("in progress") && !next.equals("completed")) {
                    return ResponseEntity.status(400).body(new ApiResponse("Must move from In Progress to Completed"));
                }

                if (current.equals("completed") && !next.equals("completed")) {
                    return ResponseEntity.status(400).body(new ApiResponse("Project is already completed"));
                }

                projects.get(i).setTitle(project.getTitle());
                projects.get(i).setDescription(project.getDescription());
                projects.get(i).setStatus(project.getStatus());
                projects.get(i).setCompanyName(project.getCompanyName());
                return ResponseEntity.status(200).body(new ApiResponse("Project updated"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Project not found"));
    }

    @DeleteMapping("/delete-project/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable int id){
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId() == id){
                projects.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("Project deleted"));
            }
        }
       return ResponseEntity.status(400).body(new ApiResponse("Project not found"));
    }

    @PutMapping("/change-status/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable int id, @RequestBody @Valid Project project, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId() == id){
                String current = projects.get(i).getStatus().toLowerCase();
                String next = project.getStatus().toLowerCase();

                if (current.equals("not started") && !next.equals("in progress")) {
                    return ResponseEntity.status(400).body(new ApiResponse("Must move from Not Started to In Progress"));
                }

                if (current.equals("in progress") && !next.equals("completed")) {
                    return ResponseEntity.status(400).body(new ApiResponse("Must move from In Progress to Completed"));
                }

                if (current.equals("completed") && !next.equals("completed")) {
                    return ResponseEntity.status(400).body(new ApiResponse("Project is already completed"));
                }

                projects.get(i).setStatus(project.getStatus());
                return ResponseEntity.status(200).body(new ApiResponse("Status Changed"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Project not found"));
    }
    @GetMapping("/get-by-title/{title}")
    public ResponseEntity<?> getByTitle(@PathVariable String title){
        for (Project project : projects) {
            if (project.getTitle().equalsIgnoreCase(title)) {
                return ResponseEntity.status(200).body(project);
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("There is no project with this title"));
    }

    @GetMapping("/get-by-companyname/{companyName}")
    public ResponseEntity<?> getByCompanyName(@PathVariable String companyName){
        ArrayList<Project> sameCompanyProjects = new ArrayList<>();
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getCompanyName().equalsIgnoreCase(companyName)){
                sameCompanyProjects.add(projects.get(i));
            }
        }
        if (sameCompanyProjects.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("The company have no Projects"));
        }
        return ResponseEntity.status(200).body(sameCompanyProjects);
    }
}
