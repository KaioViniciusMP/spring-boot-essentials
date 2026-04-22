package br.com.kaiodev.spring_boot_essentials.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/hello")
public class HelloWordController {

    @GetMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.OK)
    public String getWithId(@PathVariable String id) {
        return "Hello Word!! " + id;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK) //http://localhost:8080/v1/hello?name=teste
    public String get2(@RequestParam(value = "name", required = true) String name) {
        return "Hello Word with param required " + name;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String post(@RequestBody String name) {
        return "Hello Word with POST!! "  + name;
    }
}
