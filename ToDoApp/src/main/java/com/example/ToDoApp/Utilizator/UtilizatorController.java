package com.example.ToDoApp.Utilizator;


import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class UtilizatorController {

    private final UtilizatorService userService;

    @Autowired
    public UtilizatorController(UtilizatorService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    private String showLoginForm(Model model){
        model.addAttribute("user", new Utilizator());
        return "login";
    }

    @GetMapping("/registerUser")
    private String showRegistrationForm(Model model){
        model.addAttribute("user", new Utilizator());
        return "registerUser";
    }


    @PostMapping("/login")
    private String loginUser(@RequestParam String username, @RequestParam String password, HttpSession session, Model model){
        Utilizator u=userService.getUser(username, password);
        if(u==null) {
            return "redirect:/registerUser";
        }
        else{
            session.setAttribute("user", u); //trimitem userul in sesiune pentru al folosi si pentru a afisa taskruile
            return "redirect:/seeTasks";
        }
    }

    @PostMapping("/registerUser")
    private String registerNewUser(@ModelAttribute Utilizator user){ //acest model va fi trimis din form catre aceasta functie
        userService.addUser(user);
        return "redirect:/login";
    }







}
