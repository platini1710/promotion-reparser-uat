package com.falabella.spf.beans;

import com.google.cloud.secretmanager.v1.AccessSecretVersionResponse;
import com.google.cloud.secretmanager.v1.SecretManagerServiceClient;
import com.google.cloud.secretmanager.v1.SecretVersionName;
import org.springframework.stereotype.Component;

@Component
public class SecretManagerClient {
    public SecretManagerClient() {
    }

    public String get(String projectId, String secretId, String secretVersion) throws IllegalAccessException {
        try (SecretManagerServiceClient client = SecretManagerServiceClient.create()) {
            SecretVersionName secretVersionName = SecretVersionName.of(projectId, secretId, secretVersion);
            AccessSecretVersionResponse response = client.accessSecretVersion(secretVersionName);
            return response.getPayload().getData().toStringUtf8();
        } catch (Exception e) {
            throw new IllegalAccessException("failed to access token secrets " + projectId + " " + secretId + " " + e.getMessage());
        }
    }
}
