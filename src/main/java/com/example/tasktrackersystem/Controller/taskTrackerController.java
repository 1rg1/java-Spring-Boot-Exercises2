package com.example.tasktrackersystem.Controller;

import com.example.tasktrackersystem.Api.ApiResponse;
import com.example.tasktrackersystem.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task-tracker")
public class taskTrackerController {
    ArrayList <Task> tasks = new ArrayList<>();
    int nextId = 1;
    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task){
        task.setId(nextId++);
        tasks.add(task);
        return new ApiResponse("Task added successfully.");
    }

    @GetMapping("/get")
    public ArrayList <Task> getTasks(){
        return tasks;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateTask(@PathVariable int index, @RequestBody Task task){
        task.setId(tasks.get(index).getId());
        tasks.set(index,task);
        return new ApiResponse("Task updated successfully.");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteTask(@PathVariable int index){
        tasks.remove(index);
        return new ApiResponse("Task deleted successfully.");
    }

    @PutMapping("/update-status/{index}")
    public ApiResponse updateStatus(@PathVariable int index,@RequestBody boolean status) {
        tasks.get(index).setStatus(status);
        return new ApiResponse("Status updated successfully.");
    }

    @GetMapping("/get-task/{title}")
    public Task getTask(@PathVariable String title){
        for(Task task : tasks)
            if(task.getTitle().equalsIgnoreCase(title))
                return task;
        return null;
    }



}
