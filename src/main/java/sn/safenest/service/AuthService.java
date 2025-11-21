package sn.safenest.service;

import sn.safenest.model.User;

public interface AuthService {

    User authenticate(String email, String password) throws AuthenticationException;
}
