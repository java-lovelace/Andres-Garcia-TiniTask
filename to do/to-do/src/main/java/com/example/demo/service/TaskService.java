package com.example.demo.service;

import com.example.demo.model.Task;
import org.springframework.stereotype.Service;
import com.example.demo.repository.TaskReposotory;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    // Declaracion de la dependencia
    private final TaskReposotory taskReposotory;

    // Inyeccion de la dependencia
    public TaskService(TaskReposotory taskReposotory){
        this.taskReposotory = taskReposotory;
    }

    // Crear/Actualizar tarea
    public Task save(Task task){
        return taskReposotory.save(task);
    }

    // Listar todas
    public List<Task> findAll(){
        return taskReposotory.findAll();
    }

    // Buscar por id
    public Optional<Task> searchById(Long id){
        return taskReposotory.findById(id);
    }

    // Eliminar por id
    public void delete(Long id){
        taskReposotory.deleteById(id);
    }

}
