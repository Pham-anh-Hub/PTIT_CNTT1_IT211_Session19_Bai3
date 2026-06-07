package session19_bai3.ptit_cntt1_it211_session19_bai3;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.Instant;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    long deleteByUserId(Long userId);

    long deleteByUserIdAndDeviceId(Long userId, String deviceId);

    long deleteByExpiryDateBefore(Instant now);
}