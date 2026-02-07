package br.com.programmerhacker.blocklogin.service;

import br.com.programmerhacker.blocklogin.document.UserDocument;
import br.com.programmerhacker.blocklogin.repository.UserRepository;
import br.com.programmerhacker.blocklogin.request.LoginRequest;
import br.com.programmerhacker.blocklogin.response.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final RateLimitService rateLimitService;
    private final UserRepository userRepository;

    public LoginResponse login(LoginRequest loginRequest) {

        if (this.rateLimitService.isBlocked(loginRequest.email())) {
            long minutes = this.rateLimitService.getRemainingBlockTimeMinutes(loginRequest.email());
            return new LoginResponse(false,
                    "Acesso bloqueado temporariamente. Tente novamente em " + minutes + " minutos");
        }

        UserDocument userDocument = this.userRepository.findByEmail(loginRequest.email());

        if (userDocument != null && loginRequest.password().equals(userDocument.getPassword())) {
            this.rateLimitService.clearAttempts(loginRequest.email());
            String token = loginRequest.email() + "-" + System.currentTimeMillis();
            return new LoginResponse(true, token);
        }

        int attempts = this.rateLimitService.incrementAttempts(loginRequest.email());
        if (attempts >= this.rateLimitService.getMaxAttempts()) {
            this.rateLimitService.blockUser(loginRequest.email());
            this.rateLimitService.clearAttempts(loginRequest.email());
            return new LoginResponse(false, "Seu acesso acaba de ser bloqueado. Tente novamente em " +
                    this.rateLimitService.getBlockDurationMinutes() + " minutos");
        }

        return new LoginResponse(false, "Dados de login inválidos. Você tem mais " +
                (this.rateLimitService.getMaxAttempts() - attempts) + " tentativas");
    }
}