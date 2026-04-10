package com.example.SpringAIdemo.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.stringtemplate.v4.compiler.CodeGenerator.primary_return;
import org.stringtemplate.v4.compiler.CodeGenerator.region_return;

import com.example.SpringAIdemo.Model.Login;
import com.example.SpringAIdemo.Repository.LoginRepository;
import com.example.SpringAIdemo.Service.ServiceInterface.LoginService;

@Service
public class LoginserviceImple implements LoginService {

    @Autowired
    private LoginRepository loginRepository;

    @Override
    public String LoginUsername(Login login) throws Exception {
        Optional<Login> log = loginRepository.findByUsernameAndPassword(login.getUsername(), login.getPassword());
        if (log == null) {
            throw new Exception("username not found");
        }
        return "success";
    }

}
