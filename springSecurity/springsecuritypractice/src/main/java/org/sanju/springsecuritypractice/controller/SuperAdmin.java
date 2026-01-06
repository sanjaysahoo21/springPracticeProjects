package org.sanju.springsecuritypractice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/superadmin")
public class SuperAdmin {

    @RequestMapping("/home")
    public String superAdminHome() {
        return "Welcome Super Admin";
    }

}
