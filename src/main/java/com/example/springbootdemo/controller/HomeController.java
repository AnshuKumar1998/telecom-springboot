//package controller;
package com.example.springbootdemo.controller;
import com.example.springbootdemo.model.Subscriber;
import com.example.springbootdemo.repository.SubscriberRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index"; // index.html
    }

    @GetMapping("/portfolio-details")
    public String portfolio() {
        return "portfolio-details";
    }

    @Autowired
    private SubscriberRepository repo;

    @PostMapping("/subscribe")
    @ResponseBody
    public String subscribe(@RequestParam String email) {

        Optional<Subscriber> existing = repo.findByEmail(email);

        if (existing.isPresent()) {
            Subscriber sub = existing.get();

            if ("Y".equals(sub.getActive())) {
                return "ALREADY"; // already active
            } else {
                sub.setActive("Y");
                repo.save(sub);
                return "UPDATED"; // was inactive, now active
            }
        } else {
            Subscriber sub = new Subscriber();
            sub.setEmail(email);
            sub.setValidEmail("Y");
            sub.setActive("Y");
            sub.setCreatedDatetime(LocalDateTime.now());

            repo.save(sub);
            return "CREATED"; // new entry
        }
    }


}

