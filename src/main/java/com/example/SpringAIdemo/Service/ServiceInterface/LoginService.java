package com.example.SpringAIdemo.Service.ServiceInterface;

import org.springframework.stereotype.Service;

import com.example.SpringAIdemo.Model.Login;

@Service
public interface LoginService {
   public String LoginUsername(Login login) throws Exception;
}
