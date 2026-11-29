package org.collections;

public class User {

    private final String username;
    private final String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public void sayHiToUser(User user) {
        System.out.println("Hello "+user.username);
    }

    public static void main(String[] args) {
        User user1 = new User("Varun", "123");
        User user2 = new User("Ash", "456");

        user1.sayHiToUser(user2);
    }
}
