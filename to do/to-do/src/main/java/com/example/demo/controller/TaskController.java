package com.example.demo.controller;

import com.example.demo.model.Task;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.TaskService;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    // Inyectamos la dependencia
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    // Formulario para crear una task
    @GetMapping("/new")
    public String ShowCreationForm(Model model){
        model.addAttribute("task", new Task());
        return "create-task";
    }

    // Formulario para editar una task
    @GetMapping("/edit/{id}")
    public String ShowUpdateForm(@PathVariable Long id, Model model){
        Task taskToEdit = taskService.searchById(id).orElseThrow(() -> new IllegalArgumentException("ID task is not valid" + id));
        model.addAttribute("task", taskToEdit);
        return "edit-task";
    }

    // Buscar una tarea por ID y mostrarla en la vista
    @GetMapping("/search/result")
    public String searchTaskById(@RequestParam("id") Long id, Model model) {
        return taskService.searchById(id)
                .map(task -> {
                    model.addAttribute("task", task);
                    return "view-task-details";
                })
                .orElseGet(() -> {
                    return "redirect:/tasks?error=TaskNotFound";
                });
    }

    // Formulario para buscar
    @GetMapping("/search")
    public String showSearchForm() {
        return "search-task";
    }


    // Crear una nueva task
    @PostMapping
    public String createTask(@ModelAttribute("task") Task newTask){
         taskService.save(newTask);
         return "redirect:/tasks";
    }

    // Obtener todas las task
    @GetMapping
    public String tasks(Model model){
        List<Task> tasksList = taskService.findAll();
        model.addAttribute("tasks", tasksList);
        return "list-task";
    }

    // Obtener una task por su id
    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Task> findById(@PathVariable Long id){
        return taskService.searchById(id).map(ResponseEntity::ok).orElseGet(()-> ResponseEntity.notFound().build());
    }

    // Eliminar una task por id
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id){
        taskService.delete(id);
        return "redirect:/tasks";
    }


    // Actualizar una task
    @PostMapping("/edit/{id}")
    public String updateTask(@PathVariable Long id, @ModelAttribute("task") Task taskDetails) {
        taskDetails.setId(id);
        taskService.save(taskDetails);
        return "redirect:/tasks";
    }

}
