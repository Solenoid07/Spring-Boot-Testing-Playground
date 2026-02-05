package com.yuvansh.testing.playground.task;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("api/tasks")
@RequiredArgsConstructor
public class TaskController  {
  private final TaskService taskService;

  @GetMapping
    public List<Task> getAllTasks(){
      return taskService.getAllTasks();
  }

  @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task){
      Task createdTask = taskService.createTask(task);
      return new ResponseEntity<>(createdTask, HttpStatus.CREATED);
  }
  @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){
      taskService.deleteTask(id);
      return ResponseEntity.noContent().build();
  }

}
