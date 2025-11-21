package sn.safenest.repo;

import sn.safenest.model.User;

public interface UserRepository {

    User findByEmail(String email);

    void save(User user);
}
