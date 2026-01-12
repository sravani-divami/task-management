package org.divami.taskmanagement.task;

import org.divami.taskmanagement.project.Project;
import org.divami.taskmanagement.project.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskStatusRepository statusRepository;
    private final TaskPriorityRepository priorityRepository;
    private final ProjectRepository projectRepository;

    public TaskService(
            TaskRepository taskRepository,
            TaskStatusRepository statusRepository,
            TaskPriorityRepository priorityRepository,
            ProjectRepository projectRepository
    ) {
        this.taskRepository = taskRepository;
        this.statusRepository = statusRepository;
        this.priorityRepository = priorityRepository;
        this.projectRepository = projectRepository;
    }

    public Task createTask(TaskRequest request) {

        TaskStatus status = statusRepository
                .findByCode(request.getStatusCode())
                .orElseThrow(() -> new RuntimeException("Invalid status"));

        TaskPriority priority = priorityRepository
                .findByCode(request.getPriorityCode())
                .orElseThrow(() -> new RuntimeException("Invalid priority"));

        Project project = projectRepository
                .findById(request.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        Task task = new Task();
        task.setId(UUID.randomUUID());
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(status);
        task.setPriority(priority);
        task.setProject(project);

        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

	public Task getTaskById(UUID id) {
		return taskRepository.findById(id)
		        .orElseThrow(() -> new RuntimeException("Task not found"));
	}
}
