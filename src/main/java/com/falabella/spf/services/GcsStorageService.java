package com.falabella.spf.services;

import com.falabella.spf.logger.LoggerService;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.google.cloud.storage.StorageOptions;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Service
public class GcsStorageService {

    private final static LoggerService loggerService = new LoggerService();

    private final Storage storage;

    public GcsStorageService() {
        this.storage = StorageOptions.getDefaultInstance().getService();
    }

    /**
     * Sube un archivo a partir de un String con su contenido.
     */
    public void uploadFile(String bucketName, String content, String fileName) {
        BlobId blobId = BlobId.of(bucketName, fileName);
        BlobInfo blobInfo = BlobInfo.newBuilder(blobId)
                .setContentType("application/xml")
                .build();
        storage.create(blobInfo, content.getBytes(StandardCharsets.UTF_8));
        loggerService.logInfo("Uploading file " + fileName + " to gs://" + bucketName + "/" + fileName);
    }

    /**
     * Genera un nombre único: timestamp_uuid_nombreOriginal
     */
    private String buildFileName(String originalName) {
        String safeName = (originalName != null ? originalName : "file").replaceAll("\\s+", "_");
        return System.currentTimeMillis() + "_" + UUID.randomUUID() + "_" + safeName;
    }
}
