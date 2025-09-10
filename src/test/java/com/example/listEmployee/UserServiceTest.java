package com.example.listEmployee;

import com.example.listEmployee.model.User;
import com.example.listEmployee.repository.UserRepository;
import com.example.listEmployee.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.Mockito.*;

public class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(1L);
        user.setName("Deniz");
        user.setMail("deniz@example.com");
    }

    @Test
    void getUserById_ShouldReturnUser_WhenFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result = userService.getUserById(1L);

        assertNotNull(result);
        assertEquals("Deniz", result.getName());
        verify(userRepository).findById(1L);
    }
    @Test
    void getUserById_ShouldThrow_WhenNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> userService.getUserById(1L));
        assertEquals("Юзер не найден 1", exception.getMessage());
    }

    @Test
    void createUser_ShouldReturnSavedUser() {
        when(userRepository.save(user)).thenReturn(user);

        User result = userService.createUser(user);

        assertNotNull(result);
        assertEquals("Deniz", result.getName());
        verify(userRepository).save(user);
    }

    @Test
    void deleteUser_ShouldCallDelete_WhenExists() {
        when(userRepository.existsById(1L)).thenReturn(true);

        userService.deleteUser(1L);

        verify(userRepository).deleteById(1L);
    }

    @Test
    void deleteUser_ShouldThrow_WhenNotExists() {
        when(userRepository.existsById(1L)).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> userService.deleteUser(1L));
        assertEquals("Пользователь не найден", exception.getMessage());
    }

    @Test
    void updateUser_ShouldReturnUpdatedUser_WhenFound() {
        User updatedUser = new User();
        updatedUser.setName("Updated");
        updatedUser.setMail("updated@example.com");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenReturn(updatedUser);

        User result = userService.updateUser(1L, updatedUser);

        assertNotNull(result);
        assertEquals("Updated", result.getName());
        assertEquals("updated@example.com", result.getMail());
        verify(userRepository).save(user);
    }

    @Test
    void updateUser_ShouldThrow_WhenNotFound() {
        User updatedUser = new User();
        updatedUser.setName("Updated");
        updatedUser.setMail("updated@example.com");

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> userService.updateUser(1L, updatedUser));
        assertEquals("Пользователь с id1 не найден", exception.getMessage());
    }
}
