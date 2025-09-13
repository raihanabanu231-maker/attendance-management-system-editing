package com.janaeswar.AMS.Service;

import com.janaeswar.AMS.Model.User;
import com.janaeswar.AMS.Repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null) {
            return "USER_NOT_FOUND";
        }

        if (!user.getPassword().equals(password)) {
            return "INVALID_PASSWORD";
        }

        if (!user.isApproved()) {
            return "ADMIN_APPROVAL_PENDING";
        }

        return "LOGIN_SUCCESS";
    }
}
