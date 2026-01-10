package pedrocatarino.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import pedrocatarino.acme.domain.Users;
import pedrocatarino.acme.exceptions.UserNotFoundException;
import pedrocatarino.acme.exceptions.UserResponseExceptionMapper;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserService {


    public Users creatUser(Users users){
        Users.persist(users);
        return users;
    }

    public List<Users> findAllUsers(Integer page, Integer pagesSize){
       return Users.findAll()
                .page(page,pagesSize)
                .list();
    }

    public Users findUserById(UUID userId) {
        return (Users) Users.findByIdOptional(userId)
                .orElseThrow(UserNotFoundException::new);
    }

    public Users updateUsers(UUID id, Users users){

    var user = findUserById(id);
        user.name = users.name;
        user.email = users.email;

         Users.persist(user);
         return user;

    }

    public void deleteUser(UUID userId) {
        var user = findUserById(userId);
        Users.deleteById(userId);

    }
}
