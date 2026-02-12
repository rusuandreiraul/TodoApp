package com.example.ToDoApp.Todo;

import com.example.ToDoApp.Utilizator.Utilizator;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository //asta este un repository: asta lucreazz cu baza de date direct
public interface TodoRepository extends JpaRepository<Todo,Long> {
    List<Todo> findByUser(Utilizator u);
    List<Todo> findByUserAndCompleted(Utilizator user, boolean completed);


}
