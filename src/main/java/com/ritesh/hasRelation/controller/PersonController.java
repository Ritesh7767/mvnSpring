package com.ritesh.hasRelation.controller;

import com.ritesh.hasRelation.service.PersonService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@RequiredArgsConstructor
@Controller
@RestController
@RequestMapping("/api")
public class PersonController {

//    @GetMapping("sayHello")
//    public static String sayHello(@RequestParam(name = "name", defaultValue = "guest") String name){
//        return "Hello world " + name;
//    }
//
//    @GetMapping("sayHello/{name}")
//    public static String sayHelloParam(@PathVariable(name = "name") String name){
//        return "Username is " + name;
//    }

//    @GetMapping("/sayHello")
//    public static String sayHello(@PathVariable(name = "name", required = false) String name){
//        if (name == null) name = "guest";
//        return "hello " + name;
//    }

//    @PostMapping("register")

//    @GetMapping({"/sayHello", "/sayHello/{name}"})
//    public static String sayHello(
//            @PathVariable(name = "name", required = false) String pathVariable,
//            @RequestParam(name = "name", required = false) String queryVariable
//    ){
//
//        String name = queryVariable != null ? queryVariable : pathVariable;
//        if (name == null || name.isEmpty()) name = "guest";
//        return "Hello " + name;
//    }

//    @PostMapping("register")
//    public static Object register()

//    @GetMapping({"sayHello", "sayHello/{name}"})
//    public static String sayHello (
//            @RequestParam(user = "user", required = false) String username,
//            @PathVariable(required = false) String name
//    ){
//
//    }

//    @GetMapping({"sayHello", "sayHello/{name}"})
//    public

//    @GetMapping("sayHello/{name}")
//    public static String sayHello(@PathVariable String name){
//        return "Hello " + name;
//    }
//
//    @GetMapping("sayHello")
//    public static String sayHelloRequest(@RequestParam String user){
//        return "Hello " + user;
//    }

    @GetMapping({"sayHello", "sayHello/{name}"})
    public static String sayHello(@PathVariable(required = false) String name, @RequestParam(required = false) String user){
        String response = "";
        if (name != null && !name.isEmpty()) response = name;
        if (name != null && !user.isEmpty()) response += user;

        if (response.isEmpty()) response = "guest";
        return "Hello " + response;
    }

    public static class Person {

        private String username;
        private String email;
        private String password;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    @PostMapping("register")
    public static String register(@RequestBody Person person){

        return "User registered with the username " + person.getUsername() + " email " + person.getEmail() + " and password " + person.getPassword();
    }
}
