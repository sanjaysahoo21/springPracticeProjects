package org.sanju.springsecuritypractice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mentor")
public class MentorController {

    @GetMapping("/home")
    public String mentorHome() {
        return "Welcome Mentor";
    }

}
