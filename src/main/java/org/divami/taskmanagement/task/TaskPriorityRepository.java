package org.divami.taskmanagement.task;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface TaskPriorityRepository extends JpaRepository<TaskPriority, UUID> {
    Optional<TaskPriority> findByCode(String code);
}
