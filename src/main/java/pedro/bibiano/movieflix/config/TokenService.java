package pedro.bibiano.movieflix.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import pedro.bibiano.movieflix.entity.User;

import java.time.Instant;
import java.util.Optional;
import java.util.stream.DoubleStream;

@Component
public class TokenService {

    public Object verifyToken;
    @Value("${movieflix.security.secret}")
    private String secret;

    public String generateToken(User user) {
        Algorithm algorithm = Algorithm.HMAC256(secret);

        return JWT.create()
                .withSubject(user.getEmail())
                .withClaim("userId", user.getId())
                .withClaim("name", user.getName())
                .withExpiresAt(Instant.now().plusSeconds(86400))
                .withIssuedAt(Instant.now())
                .withIssuer("Api Moviflix")
                .sign(algorithm);
    }

   public Optional<JWTUserData> verifyToken(String token) {
       try {
         Algorithm algorithm = Algorithm.HMAC256(secret);

       DecodedJWT jwt = JWT.require(algorithm)
               .build()
               .verify(token);

       return Optional.of(JWTUserData.builder()
               .id(jwt.getClaim("userId").asLong())
               .name(jwt.getClaim("name").asString())
               .email(jwt.getSubject())
               .build());


       }catch (JWTVerificationException ex){
           return Optional.empty();}
    }

}
