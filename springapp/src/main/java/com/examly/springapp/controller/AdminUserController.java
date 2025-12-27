package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;

@RestController
@RequestMapping("/admin")
public class AdminUserController {
    private final AdminUserService service;
    
    public AdminUserController(AdminUserService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<AdminUser> createAdminUser(@RequestBody AdminUser admin)
    {
        try{
            AdminUser a = service.createAdminUser(admin);
            return ResponseEntity.status(HttpStatus.OK).body(a);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminUser> getAdminUserById(@PathVariable int id){
        try {
            AdminUser a = service.getAdminUserById(id);
            return ResponseEntity.status(HttpStatus.OK).body(a);
        }catch(RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminUser> updateAdminUser(@PathVariable int id,@RequestBody AdminUser admin){
        try {
            AdminUser a = service.updateAdminUser(id, admin);
            return ResponseEntity.status(HttpStatus.OK).body(a);
        }catch(RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping()
    public ResponseEntity<List<AdminUser>> getAllAdminUser(){
        try {
            List<AdminUser> a = service.getAllAdminUser();
            return ResponseEntity.status(HttpStatus.OK).body(a);
        }catch(RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
