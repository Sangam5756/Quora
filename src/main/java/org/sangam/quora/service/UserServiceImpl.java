package org.sangam.quora.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.sangam.quora.custom_exception.ResourceNotFoundException;
import org.sangam.quora.dto.AuthRequest;
import org.sangam.quora.dto.AuthResponse;
import org.sangam.quora.model.User;
import org.sangam.quora.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<AuthResponse> findAll() {
        return userRepository.findAll().stream().map(p -> modelMapper.map(p, AuthResponse.class)).toList();
    }

    @Override
    public AuthResponse findByUserId(Long userId) {

//        search the user and then return
//        find the user in the db
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User doesn't exist"));
//        map the user to the authResponse Entity

        return modelMapper.map(user, AuthResponse.class);
    }

    @Override
    public AuthResponse register(AuthRequest user) {
//        here create the userENtity and saved in the database
//        first check the email and username exist
        User isExist = userRepository.findByEmail(user.getEmail());
        if (isExist != null) {
            throw new ResourceNotFoundException("user already exists please login");
        }

//        or create the new user
        User newUser = modelMapper.map(user, User.class);
//      now save this user to the db;

        User savedUser = userRepository.save(newUser);
//        return the response
        return modelMapper.map(savedUser, AuthResponse.class);

    }

    @Override
    public boolean updateUser(Long id, AuthRequest user) {
//        update the user using the  id
//        here instread of isexist we should use the findById
//        we dont need to queries
        User isExist = userRepository.findById(id).orElseThrow(()->  new ResourceNotFoundException("user doesnt exist"));

//        set the field is exist
        isExist.setEmail(user.getEmail());
        isExist.setUsername(user.getUsername());
        isExist.setPassword(user.getPassword());
//

        return true;
    }
}
