package br.com.user.service;

import br.com.user.domain.Users;
import br.com.user.exception.UserNotFoundException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserService {

    public Users createUser(Users user) {
        Users.persist(user);
        return user;
    }


    public List<Users> findAll(Integer page, Integer size) {
        return Users.findAll().page(page, size).list();
    }

    public Users findById(UUID id) {
        return (Users) Users.findByIdOptional(id).orElseThrow(UserNotFoundException::new);
    }

    public Users updateUser(UUID id, Users users) {

        var user = this.findById(id);

        user.email = users.email;
        user.username = users.username;

        Users.persist(user);

        return user;

    }

    public void deleteUser(UUID id) {
        if (this.findById(id) != null) {
            Users.deleteById(id);
        }
    }
}
