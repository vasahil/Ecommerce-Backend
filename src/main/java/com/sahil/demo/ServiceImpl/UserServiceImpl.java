package com.sahil.demo.ServiceImpl;

import com.sahil.demo.config.jwtProvider;
import com.sahil.demo.model.User;
import com.sahil.demo.repository.UserRepository;
import com.sahil.demo.Exception.UserException;
import com.sahil.demo.service.UserService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private jwtProvider jwtProvider;

    public UserServiceImpl(UserRepository userRepository, jwtProvider jwtProvider){
        this.userRepository = userRepository;
        this.jwtProvider = jwtProvider;

    }


    @Override
    public User findUserById(Long userId) throws UserException {
        Optional<User> user = userRepository.findById(userId);
        if(user.isPresent()){
            return user.get();
        }

            throw new UserException("User not Found with id"+userId);


    }

    @Override
    public User findUserProfileByJwt(String jwt) throws UserException {
        String email = jwtProvider.getEmailFromToken(jwt);

        User user = userRepository.findByEmail(email);

        if(user == null){
            throw  new UserException("User not found with email: "+email);
        }

        return user;
    }
}
