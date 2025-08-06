package service;

import entity.User;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class UserService {

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        try {
            for (int i = 1; i <= 10; i++) {
                users.add(new User(
                        "User " + i,
                        20 + i,
                        sdf.parse("200" + i % 10 + "-01-0" + i),
                        "user" + i + "@example.com",
                        "012345678" + i
                ));
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

        return users;
    }
}
