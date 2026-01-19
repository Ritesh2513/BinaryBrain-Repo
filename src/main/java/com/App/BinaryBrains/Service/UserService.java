package com.App.BinaryBrains.Service;

import com.App.BinaryBrains.Entity.Update;
import com.App.BinaryBrains.Entity.User;
import com.App.BinaryBrains.Repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Setter;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.stereotype.Service;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;
import java.util.Optional;
@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;

//    public UserService(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }

    //Resister new user
    public User resisteruser(User user){
        //check if email already exists
        boolean emailExist=userRepository.findByEmail(user.getEmail()).isPresent();
        if(emailExist){
            throw new RuntimeException("Email already registered");
        }
        //save new user
        return userRepository.save(user);
    }

    //find user by email(for login)
    public User getUserByEmail(String Email){
        return userRepository.findByEmail(Email)
                .orElseThrow(()->new RuntimeException("userNotFound "));
    }
    //get user by id for profile
    public User findUserById(Long id){
       return userRepository.findById(id)
               .orElseThrow(()->new RuntimeException("User Not Found "+ id));
    }

    // find all users
    public List<User> findAll(){
        return userRepository.findAll();
    }

    // validate user existance(reuseable logic)
    public boolean userExists(Long userId){
        return userRepository.existsById(userId);
    }


}
