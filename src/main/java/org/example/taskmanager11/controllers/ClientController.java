package org.example.taskmanager11.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.taskmanager11.services.ClientService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("register")
    public String register() {
        return "register";
    }

    @PostMapping("register")
    public RedirectView register(@RequestParam String login, @RequestParam String password) {
        clientService.addClient(login, password);
        return new RedirectView("/login");
    }

    @GetMapping("login")
    public String login() {
        return "login";
    }

    @PostMapping("login")
    public RedirectView login(@RequestParam String login, @RequestParam String password, HttpSession session) {
        if (clientService.checkClient(login, password)) {
            session.setAttribute("login", login);
            return new RedirectView("/");
        } else {
            return new RedirectView("/login");
        }
    }

    @GetMapping("change_password")
    public String changePassword() {
        return "change_password";
    }

    @PostMapping("change_password")
    public RedirectView changePassword(@RequestParam String password, HttpSession session) {
        String login = (String) session.getAttribute("login");
        if (login == null) {
            return new RedirectView("/login");
        }
        clientService.changePassword(login, password);
        return new RedirectView("/");
    }

    @GetMapping("logout")
    public RedirectView logout(HttpSession session) {
        session.removeAttribute("login");
        return new RedirectView("/");
    }

}
