package com.example.ToDoApp.Todo;

import com.example.ToDoApp.Utilizator.Utilizator;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.List;

@Service  //asta face ca clasa sa fie un service si ne permite sa lucram cu autoWired din Controller
public class TodoService {

    private final TodoRepository todoRepository;

    @Autowired
    public TodoService(TodoRepository todoRepository) { //aici folosim din nou dependency injection ca sa lucram cu repository
        this.todoRepository = todoRepository;
    }


    public List<Todo> getTodo(){
        return todoRepository.findAll(); //asta returneaza toate todourile

    }

    public List<Todo> findUncompletedByUser(Utilizator user){
        return todoRepository.findByUserAndCompleted(user, false);
    }


    public void addTask(Todo task) {
        todoRepository.save(task);
    }

    public Todo getTodoById(Long id) {
        return todoRepository.findById(id).orElse(null); //returneaza todo-ul pe baza id-ului
    }


    public List<Todo>allTaskUser(Utilizator u){
        return todoRepository.findByUser(u);
    }
}
