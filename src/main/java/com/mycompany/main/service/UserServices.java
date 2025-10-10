package com.mycompany.main.service;

import com.mycompany.main.entity.User;

import jakarta.servlet.http.HttpSession;

public interface UserServices {

	String findUserByEmail(String email, String password, HttpSession session);

	String createUser(User user);
}
