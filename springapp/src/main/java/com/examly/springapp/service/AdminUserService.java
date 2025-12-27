package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;

@Service
public class AdminUserService {
    private final AdminUserRepository repo;

    public AdminUserService(AdminUserRepository repo) {
        this.repo = repo;
    }

    public AdminUser createAdminUser(AdminUser a)
    {
        return repo.save(a);
    }

    public List<AdminUser> getAllAdminUser()
    {
        List<AdminUser> a = repo.findAll();
        if(a.isEmpty())
        {
            throw new RuntimeException("there is no details");
        }
        else{
            return a;
        }
    }

    public AdminUser getAdminUserById(int id)
    {
        Optional<AdminUser> a = repo.findById(id);
        if(a.isPresent())
        {
            return a.get();
        }
        else{
            throw new RuntimeException("there is no id");
        }
    }

    public AdminUser updateAdminUser(int id,AdminUser uAdminUser)
    {
        AdminUser eAdminUser = repo.findById(id).orElseThrow(()->new RuntimeException("there is no id"));
        eAdminUser.setUsername(uAdminUser.getUsername());
        eAdminUser.setPassword(uAdminUser.getPassword());
        return repo.save(eAdminUser);
    }
}
