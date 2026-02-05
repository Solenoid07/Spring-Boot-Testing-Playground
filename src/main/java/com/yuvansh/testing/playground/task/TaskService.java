package com.yuvansh.testing.playground.task;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    public List<Task> getAllTasks(){
        return taskRepository.findAll();

    }

   public Task createTask(Task task){

        // simple logic..easy for my future tests..
       if(task.getDescription() == null || task.getDescription().isBlank()){
           throw new IllegalArgumentException("Task description cannot be empty") ;

       }
     return taskRepository.save(task);

    }
   public void deleteTask(Long id){
        taskRepository.deleteById(id);
   }

}
