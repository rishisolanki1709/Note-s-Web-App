package com.mycompany.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.mycompany.main.entity.User;
import com.mycompany.main.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class UserServicesImpl implements UserServices {


	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public String findUserByEmail(String email, String rawPassword, HttpSession session) {
		try {
			User user = userRepository.findByEmail(email);

			if (user == null)
				return null;

			if (passwordEncoder.matches(rawPassword, user.getPassword())) {
				session.setAttribute("userName", user.getName());
				session.setAttribute("userId", user.getId());
				return String.valueOf(user.getId());
			}
			else
				return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			return "failure";
		}
	}

	@Override
	public String createUser(User user) {
		try {
			user.setPassword(passwordEncoder.encode(user.getPassword()));
			userRepository.save(user);
			return "success";
		} catch (Exception e) {
			e.printStackTrace();
			return "failure";
		}
	}

}
