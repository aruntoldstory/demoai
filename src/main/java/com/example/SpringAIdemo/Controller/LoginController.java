package com.example.SpringAIdemo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringAIdemo.Model.Login;
import com.example.SpringAIdemo.Service.ServiceInterface.LoginService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api")
public class LoginController {
      
    @Autowired
    private LoginService loginService;

    @PostMapping("/login keshi huss")
    public String LoginUsername(@RequestBody Login login)throws Exception{
        return loginService.LoginUsername(login);
    }
}
