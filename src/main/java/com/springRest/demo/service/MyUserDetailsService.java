package com.springRest.demo.service;

import com.springRest.demo.dao.MyUserDetails;
import com.springRest.demo.entity.User;
import com.springRest.demo.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;

@Service
public class MyUserDetailsService implements UserDetailsService {


   private UserRepo userRepo;


    private final JwtService jwtService;

    public MyUserDetailsService(UserRepo userRepo, JwtService jwtService) {
        this.userRepo = userRepo;
        this.jwtService = jwtService;
    }

    @Autowired
    @Lazy
   private AuthenticationManager authenticationManager;

   private BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder( 10);

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepo.findByUserName(username);
        System.out.println(user.getPassword());

        if(null == user){
            throw new UsernameNotFoundException("user not found for userName : " +username);
        }

        return new MyUserDetails(user);
    }

    public User  saveUser(User user){
        if(null != user.getPassword()){
            user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        }
        return userRepo.save(user);
    }


    public ResponseEntity<Object> userLogin(User user){
        // helps to athenticate with userName and password
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUserName(),user.getPassword()));
        if (authentication.isAuthenticated()) {
            String token = jwtService.generateToken(user.getUserName());
            return ResponseEntity.ok(Map.of("authtoken", token));
        } else {
            return ResponseEntity.status(401).body("Authentication Failed");
        }
    }


}
