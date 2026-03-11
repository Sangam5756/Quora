package org.sangam.quora.service;

import org.sangam.quora.dto.AuthRequest;
import org.sangam.quora.dto.AuthResponse;
import org.sangam.quora.model.User;

import java.util.List;

public interface UserService {
  List<AuthResponse> findAll();
    AuthResponse findByUserId(Long userId);
    AuthResponse register(AuthRequest user);
    boolean updateUser(Long id, AuthRequest user);

}
