package com.pedro.task_manager_api.service;

import com.pedro.task_manager_api.model.Task;
import com.pedro.task_manager_api.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> listarTodas() {
        return taskRepository.findAll();
    }

    public List<Task> listarPorStatus(Task.StatusTarefa status) {
        return taskRepository.findByStatus(status);
    }

    public Task buscarPorId(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com ID: " + id));
    }

    public Task criar(Task task) {
        if (task.getStatus() == null) {
            task.setStatus(Task.StatusTarefa.PENDENTE);
        }
        return taskRepository.save(task);
    }

    public Task atualizar(Long id, Task taskAtualizada) {
        Task taskExistente = buscarPorId(id);
        taskExistente.setTitulo(taskAtualizada.getTitulo());
        taskExistente.setDescricao(taskAtualizada.getDescricao());
        taskExistente.setStatus(taskAtualizada.getStatus());
        return taskRepository.save(taskExistente);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        taskRepository.deleteById(id);
    }
}