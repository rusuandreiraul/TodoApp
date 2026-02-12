package com.example.ToDoApp.Todo;


import com.example.ToDoApp.Utilizator.Utilizator;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.text.AttributedString;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/")
public class TodoController {
    private final TodoService todoService;

    @Autowired //asta face ca Todoservice de sus sa fie instantiat sa nu mai fac eu
    public TodoController(TodoService todoService){
        this.todoService=todoService;
    }

    @GetMapping("/adaugaTask") // e nevoie de acest getmapping pentru ca el primeste info atunci cand client face un request
    public String showAddTaskForm(Model model) {
        model.addAttribute("todo", new Todo()); // creează un obiect nou de Todo
        return "adaugaTask"; // returnează pagina HTML pentru a adăuga un task
    }
    @GetMapping("/seeAllTask")
    public String getTodo(Model model, HttpSession session){
        Utilizator u=(Utilizator)session.getAttribute("user");
        if(u==null){
            return "redirect:/login";
        }
        List<Todo>todos= todoService.allTaskUser(u); //preia todo din baza de date
        model.addAttribute("todos", todos);
        return "seeAllTasks";
    }

    @GetMapping("/seeTasks")
    public String getTodoUncompleted(HttpSession session, Model model){
        Utilizator u=(Utilizator) session.getAttribute("user"); //luam userul din sesiune
        if(u==null){
            return "redirect:/login";
        }
        List<Todo>todosUncompleted=todoService.findUncompletedByUser(u); //va cauta doar taskurile uncompleted
        model.addAttribute("todosUncompleted", todosUncompleted);
        return "seeTasks";
    }

    @PostMapping("/adaugaTask")
    public String registerNewTask(@ModelAttribute Todo todo, HttpSession session){
        Utilizator u=(Utilizator) session.getAttribute("user"); //luam user din sesiune
        if(u!=null) {
            todo.setUser(u);
            todoService.addTask(todo);
        }
        return "redirect:/seeTasks";
    }
    @PostMapping("/updateCompleted")
    public String updateCompleted(@RequestParam Long id, @RequestParam Boolean completed){ //daca returneaza true valoarea va fi true altfel va ramane implicit false
        Todo todo=todoService.getTodoById(id);
        if(todo!=null){
            if(completed==null) completed=false;
            todo.setCompleted(completed);
            todoService.addTask(todo); //daca taskul exista va face un UPDATE SQL pe baza id;
        }
        return "redirect:/seeTasks"; //redirectionam catre seeTasks
    }

    @PostMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }
}
