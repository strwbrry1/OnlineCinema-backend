package ru.ulstu.backend.api.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class SpaController {
    @GetMapping(value = "/{path:^(?!api|assets|images|swagger-ui|.*\\.[a-zA-Z0-9]{2,10}).*}/**")
    public String forward(@PathVariable(required = false) String path) {
        // Forward to index.html so that route is handled by client
        return "forward:/index.html";
    }
}
