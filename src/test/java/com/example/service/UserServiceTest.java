package com.example.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.dto.UserRequestDTO;
import com.example.entity.UserEntity;
import com.example.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    // ────────────────────────────────────────────────
    // 1. 정상 회원가입
    // ────────────────────────────────────────────────
    @Test
    @DisplayName("회원가입 성공 - 신규 아이디로 가입하면 저장된다")
    void register_success() {
        // given
        UserRequestDTO request = new UserRequestDTO();
        request.setUsername("testuser");
        request.setPassword("plain1234");

        given(userRepository.findByUsername("testuser")).willReturn(Optional.empty());
        given(passwordEncoder.encode("plain1234")).willReturn("encodedPw");

        // when
        userService.register(request);

        // then
        verify(userRepository, times(1)).save(argThat(user ->
                user.getUsername().equals("testuser") &&
                user.getPassword().equals("encodedPw")
        ));
    }

    // ────────────────────────────────────────────────
    // 2. 중복 아이디 예외
    // ────────────────────────────────────────────────
    @Test
    @DisplayName("회원가입 실패 - 이미 존재하는 아이디면 예외가 발생한다")
    void register_duplicateUsername_throwsException() {
        // given
        UserRequestDTO request = new UserRequestDTO();
        request.setUsername("existuser");
        request.setPassword("plain1234");

        UserEntity existing = new UserEntity();
        existing.setUsername("existuser");
        existing.setPassword("encodedPw");

        given(userRepository.findByUsername("existuser")).willReturn(Optional.of(existing));

        // when & then
        assertThatThrownBy(() -> userService.register(request))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("이미 존재하는 아이디입니다");

        verify(userRepository, never()).save(any());
    }

    // ────────────────────────────────────────────────
    // 3. 비밀번호 암호화 확인
    // ────────────────────────────────────────────────
    @Test
    @DisplayName("회원가입 시 비밀번호는 반드시 암호화되어 저장된다")
    void register_passwordIsEncoded() {
        // given
        UserRequestDTO request = new UserRequestDTO();
        request.setUsername("newuser");
        request.setPassword("myPassword");

        given(userRepository.findByUsername("newuser")).willReturn(Optional.empty());
        given(passwordEncoder.encode("myPassword")).willReturn("$2a$encoded");

        // when
        userService.register(request);

        // then
        verify(passwordEncoder, times(1)).encode("myPassword");
        verify(userRepository).save(argThat(user ->
                !user.getPassword().equals("myPassword") // 평문 그대로 저장되면 안 됨
        ));
    }
}
