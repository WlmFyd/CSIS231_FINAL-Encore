package com.example.midterm_cinema.service;
import com.example.midterm_cinema.model.User;
import com.example.midterm_cinema.model.enums.UserRole;
import java.util.Map;

/** Login and account creation through the Spring API. */
public class AuthService {
    public User signIn(String username,String password){
        var n=ApiClient.request("POST","/auth/login",
                Map.of("username",username==null ?
                        "" : username,
                        "password",password==null ?
                        "" : password));
        User u=ApiClient.read(n,User.class);
        ApiClient.credentials(username.trim(),password);
        return u;
    }

    public User register(String username,String password) {
        var n=ApiClient.request("POST","/auth/signup",
                Map.of("username",username==null ?
                        "":username,"password",password==null?"" : password));
        User u=ApiClient.read(n,User.class);
        ApiClient.credentials(username.trim(),password);
        return u;
    }

    public User createUser(User administrator,String username,String password,UserRole role) {
        var n=ApiClient.request("POST","/admin/users",
                Map.of("username",username,"password",password,"role",role.name()));
        return ApiClient.read(n,User.class);
    }
}
