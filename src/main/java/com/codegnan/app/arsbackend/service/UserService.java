package com.codegnan.app.arsbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.app.arsbackend.dao.UserDao;
import com.codegnan.app.arsbackend.entity.User;


@Service
public class UserService {


    @Autowired
    private UserDao userDao;


    // SIGN UP
    public String registerUser(User user) {


        User existingUser =
                userDao.findByEmail(user.getEmail());


        if(existingUser != null) {

            return "Email already exists";

        }


        userDao.save(user);


        return "Registration Successful";

    }


    // SIGN IN
//    public String loginUser(
//            String email,
//            String password) {
//
//
//        User user =
//        userDao.findByEmailAndPassword(
//                email,
//                password);
//
//
//        if(user != null) {
//
//
//            return "Login Successful. Welcome "
//                    + user.getFullName();
//
//        }
//
//
//        return "Invalid Email or Password";
//
//    }

}