package utils;

import api.mapper.ObjectMapperFactory;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.common.hash.Hashing;
import configurations.ConfigurationProvider;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class SignatureGenerator {

    public static String generateSignature(Object requestBody) {
        String publicKey = ConfigurationProvider.SECRETS.publicKey();
        String secretKey = ConfigurationProvider.SECRETS.secretKey();

        String json = toJson(requestBody);
        String data = publicKey + json + publicKey;

        return generate(data, secretKey);
    }

    public static String generateSignature() {
        String publicKey = ConfigurationProvider.SECRETS.publicKey();
        String secretKey = ConfigurationProvider.SECRETS.secretKey();

        String data = publicKey + publicKey;

        return generate(data, secretKey);
    }

    private static String generate(String data, String secretKey) {
        String hexHash = Hashing.hmacSha512(
                secretKey.getBytes(StandardCharsets.UTF_8))
            .hashString(data, StandardCharsets.UTF_8)
            .toString();

        return Base64.getEncoder().encodeToString(
            hexHash.getBytes(StandardCharsets.UTF_8)
        );
    }

    private static String toJson(Object object) {
        try {
            return ObjectMapperFactory.getInstance().writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException(
                "Failed to serialize request body for signature generation.",
                e
            );
        }
    }
}