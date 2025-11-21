package sn.safenest.service;

import sn.safenest.model.User;
import sn.safenest.repo.UserRepository;

public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User authenticate(String email, String password) throws AuthenticationException {
        if (email == null || email.isBlank() || password == null || password.isBlank()) {
            throw new AuthenticationException("Email and password are required.");
        }

        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new AuthenticationException("No user found with this email.");
        }

        // For now simple equality; later we'll use hashes
        if (!user.getPassword().equals(password)) {
            throw new AuthenticationException("Invalid password.");
        }

        // Later you can also check account state (ACTIVE/INACTIVE) here.

        return user;
    }
}
