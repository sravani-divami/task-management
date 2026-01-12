package org.divami.taskmanagement.tag;

import jakarta.persistence.*;
import java.util.Set;
import java.util.UUID;
import org.divami.taskmanagement.task.Task;

@Entity
@Table(name = "tags")
public class Tag {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @ManyToMany(mappedBy = "tags")
    private Set<Task> tasks;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Task> getTasks() {
        return tasks;
    }
}
