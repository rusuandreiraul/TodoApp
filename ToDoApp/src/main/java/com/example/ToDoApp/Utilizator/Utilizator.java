package com.example.ToDoApp.Utilizator;

import com.example.ToDoApp.Todo.Todo;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Utilizator {
    @Id
    @SequenceGenerator(  //este folosit pentru generarea unei secvente de id-uri
            name="user_sequence",
            sequenceName = "user_sequence",
            allocationSize = 1
    )
    @GeneratedValue(  //foloseste secventa generata de sequenceGenerator pentru a genera valori
            strategy = GenerationType.SEQUENCE,
            generator = "user_sequence"
    )
    private Long id;
    private String username;
    private String password;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true) //user este atributul din Todo care va fii FK
    private List<Todo> tasks;

    public Utilizator(String username, String password, List<Todo> tasks) {
        this.username = username;
        this.password = password;
        this.tasks = tasks;
    }

    public Utilizator(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Todo> getTasks() {
        return tasks;
    }

    public void setTasks(List<Todo> tasks) {
        this.tasks = tasks;
    }

    @Override
    public String toString() {
        return "Utilizator{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", tasks=" + tasks +
                '}';
    }

}
