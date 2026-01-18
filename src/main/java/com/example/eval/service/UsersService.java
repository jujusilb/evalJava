package com.example.eval.service;

import com.example.eval.model.Role;
import com.example.eval.model.Users;
import com.example.eval.repository.RoleRepository;
import com.example.eval.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsersService implements UserDetailsService {
    @Autowired
    private RoleRepository roleRepository;


    @Autowired
    private UserRepository userRepository;

    public Users save(Users users) {
        return this.userRepository.save(users);
    }

    public List<Users> findAll() {
        return userRepository.findAll();
    }

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users =       this.userRepository.findByEmailIgnoreCase(username);
        if (users == null) {
            throw new UsernameNotFoundException("Email not found");
        }
        return users;
    }


    public Users register(Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setEnabled(true);
        user.setCreatedAt(LocalDateTime.now());
        Role defaultRole = roleRepository.findByName("USER");
        user.setRoles(defaultRole);
        return userRepository.save(user);
    }

    public UserDetails findByToken(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }
    public List<Users> getAllUsers(){
        return userRepository.findAll();
    }
    public Users modifie(Long id, Users userDetails){
        return userRepository.save(userDetails);
    }
}