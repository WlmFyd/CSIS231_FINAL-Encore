package com.example.final_cinema.session;

import com.example.final_cinema.model.User;
import com.example.final_cinema.service.ApiClient;

public final class UserSession {
    private static User currentUser;

    private UserSession() {}

    public static User getUser() {
        return currentUser;
    }

    public static void signIn(User user) {
        currentUser = user;
    }

    public static void signOut() {
        currentUser = null;
        ApiClient.clearCredentials();
    }
}
