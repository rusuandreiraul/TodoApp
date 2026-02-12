package com.example.ToDoApp.Todo;

import com.example.ToDoApp.Utilizator.Utilizator;
import jakarta.persistence.*;
import jdk.jshell.execution.Util;

import java.time.LocalDate;

@Entity
@Table
public class Todo {
    @Id
    @SequenceGenerator(
            name="todo_sequence",
            sequenceName = "todo_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "todo_sequence"
    )
    private Long id;
    private String task;
    private LocalDate due;
    private boolean completed;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Utilizator user;

    // Constructori

    public Todo(Long id, String task, LocalDate due, Utilizator user) {
        this.id = id;
        this.task = task;
        this.due = due;
        this.completed = false;
        this.user = user;
    }

    public Todo(String task, LocalDate due, Utilizator user) {
        this.task = task;
        this.due = due;
        this.completed = false;
        this.user = user;
    }

    public Todo() {
    }

    // Getteri și setteri

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public LocalDate getDue() {
        return due;
    }

    public void setDue(LocalDate due) {
        this.due = due;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Utilizator getUser() {
        return user;
    }

    public void setUser(Utilizator user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Todo{" +
                "id=" + id +
                ", task='" + task + '\'' +
                ", due=" + due +
                ", completed=" + completed +
                ", user=" + (user != null ? user.getUsername() : "null") +
                '}';
    }
}
