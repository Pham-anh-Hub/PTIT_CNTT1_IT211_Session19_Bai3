package session19_bai3.ptit_cntt1_it211_session19_bai3;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final RefreshTokenService refreshTokenService;

    @PostMapping("/logout")
    public ResponseEntity<?> logout(
            @RequestParam Long userId,
            @RequestHeader(value = "X-Device-Id") String deviceId
    ) {
        refreshTokenService.logoutCurrentDevice(userId, deviceId);
        return ResponseEntity.ok("Logged out current device successfully");
    }

    @PostMapping("/logoutAllDevices")
    public ResponseEntity<?> logoutAllDevices(@RequestParam Long userId) {
        refreshTokenService.logoutAllDevices(userId);
        return ResponseEntity.ok("Logged out all devices successfully");
    }
}