package edu.t1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MyCommandLineRunner implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Override
    public void run (String... args) throws Exception {
        userService.createUser("Kurchatov");

        // Получение всех пользователей
        System.out.println("All users: " + userService.findAll());

        // Получение одного пользователя
        User user = userService.findByUsername("Kurchatov");
        if (user != null) {
            System.out.println("Found user: " + user.getUsername());
        }

        //Update
        assert user != null;
        User updateUser = userService.updateUser(user.getUsername(), "Kurchatov Andrey");
        System.out.println("Update user: " + user.getUsername() + " --> " + "Kurchatov Andrey");
        System.out.println("All users: " + userService.findAll());

        // Удаление пользователя
        userService.deleteUser(updateUser.getId());
        System.out.println("User with name " + updateUser.getUsername() + " deleted.");

        System.out.println("All users: " + userService.findAll());
    }
}
