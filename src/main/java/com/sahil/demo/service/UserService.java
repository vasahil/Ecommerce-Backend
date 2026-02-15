package com.sahil.demo.service;

import com.sahil.demo.Exception.UserException;
import com.sahil.demo.model.User;

public interface UserService {

    public User findUserById(Long userId) throws UserException;

    public User findUserProfileByJwt(String jwt) throws UserException;
}
