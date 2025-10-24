package com.swg.controller;

import com.swg.model.Dashboard;
import com.swg.model.LoginRequest;
import com.swg.model.LoginResponse;
import com.swg.service.AuthService;
import com.swg.service.DashboardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private final AuthService authService;
    private final DashboardService dashboardService;

    public LoginController(AuthService authService, DashboardService dashboardService) {
        this.authService = authService;
        this.dashboardService = dashboardService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req) {
        String token = authService.login(req.userId(), req.password());
        Dashboard dashboard = dashboardService.getDashboard(req.userId());
        LoginResponse resp = new LoginResponse(token, dashboard);
        return ResponseEntity.ok(resp);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntime(RuntimeException ex) {
        String msg = ex.getMessage();
        if (msg != null && msg.contains("invalid credentials")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("unauthorized");
        }
        if (msg != null && msg.contains("failed to build dashboard")) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body("failed to build dashboard");
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("internal error");
    }
}
