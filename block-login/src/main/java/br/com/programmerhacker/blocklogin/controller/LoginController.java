package br.com.programmerhacker.blocklogin.controller;

import br.com.programmerhacker.blocklogin.request.LoginRequest;
import br.com.programmerhacker.blocklogin.response.LoginResponse;
import br.com.programmerhacker.blocklogin.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.HttpStatus.OK;
import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@RestController
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        LoginResponse loginResponse = loginService.login(loginRequest);

        return ResponseEntity.status(loginResponse.success() ? OK : UNAUTHORIZED).body(loginResponse);
    }

}
