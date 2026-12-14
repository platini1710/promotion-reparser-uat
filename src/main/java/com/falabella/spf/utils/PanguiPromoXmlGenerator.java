package com.falabella.spf.utils;

import com.falabella.spf.dao.EnvioPromDAO;
import com.falabella.spf.logger.LoggerService;
import com.falabella.spf.services.GcsStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.concurrent.ThreadLocalRandom;

@Component
public class PanguiPromoXmlGenerator {

    private final static LoggerService loggerService = new LoggerService();

    private PanguiPromoXmlBuilder panguiPromoXmlBuilder;
    private GcsStorageService gcsStorageService;
    private EnvioPromDAO envioPromDAO;

    @Value("${import.generation-xml-file-bucket-name.facl}")
    private String faclBucketName;

    @Value("${import.generation-xml-file-bucket-name.fape}")
    private String fapeBucketName;

    @Value("${import.generation-xml-file-bucket-name.socl}")
    private String soclBucketName;

    @Value("${import.generation-xml-file-bucket-name.sope}")
    private String sopeBucketName;

    @Value("${import.generation-xml-file-bucket-name.tocl}")
    private String toclBucketName;

    @Value("${import.generation-xml-file-bucket-name.tope}")
    private String topeBucketName;

    @Value("${:promociones.xml}")
    private String promoXmlFullFilename;

    @Value("${:parcial-%s.xml}")
    private String promoXmlPartialTemplateFilename;

    public void generarParcial(String seller, Long prmcode, String operationType) {
        try {
            String promoXmlPartialContent = panguiPromoXmlBuilder.buildParcial(prmcode, operationType, seller);
            if (StringUtils.hasLength(promoXmlPartialContent)) {
                String secuencia = null;
                try {
                     secuencia = envioPromDAO.getSecParciales(seller);
                } catch (Exception e) {
                    loggerService.logError("generarParcial: error en sleep - " + e.getMessage());
                }
                if (!StringUtils.hasLength(secuencia)) {
                    secuencia = String.valueOf(ThreadLocalRandom.current().nextInt(100000, 999999));
                    loggerService.logInfo("generarParcial: usando secuencia aleatoria " + secuencia + " para seller " + seller);
                }
                String bucketName = getBucketName(seller);
                String partialFilename = String.format(promoXmlPartialTemplateFilename, secuencia);
                
                loggerService.logInfo("generarParcial: iniciando upload - bucket=[" + bucketName + "], filename=[" + partialFilename + "], seller=[" + seller + "], prmcode=[" + prmcode + "]");
                
                try {
                    if (false) {
                        // Guardar en raíz del proyecto en vez de GCS
                        String filePath = "./" + partialFilename;
                        Files.write(Paths.get(filePath), promoXmlPartialContent.getBytes());
                        loggerService.logInfo("XML generado localmente en: " + filePath);
                    } else {
                        // Upload a GCS normal
                        gcsStorageService.uploadFile(bucketName, promoXmlPartialContent, partialFilename);
                    }
                } catch (Exception uploadEx) {
                    loggerService.logError("generarParcial: FALLO en uploadFile - bucket=[" + bucketName + "], filename=[" + partialFilename + "], error=[" + uploadEx.getMessage() + "], causa=[" + uploadEx.getCause() + "]");
                    throw uploadEx;
                }
            } else {
                loggerService.logError("generarParcial: filename empty");
            }
        } catch (Exception ex) {
            loggerService.logError("generarParcial: excepción general - " + ex.getMessage() + ", causa=[" + ex.getCause() + "]");
        }
    }

    public void generarFull(String seller) {
        try {
            String promoXmlFullContent = panguiPromoXmlBuilder.buildFull(seller);
            if (StringUtils.hasLength(promoXmlFullContent)) {
                String bucketName = getBucketName(seller);
                if (false) {
                    // Guardar en raíz del proyecto en vez de GCS
                    String filePath = "./promociones.xml"  ;
                    Files.write(Paths.get(filePath), promoXmlFullContent.getBytes());
                    loggerService.logInfo("XML generado localmente en: " + filePath);
                } else {
                    // Upload a GCS normal
                    gcsStorageService.uploadFile(bucketName, promoXmlFullContent, promoXmlFullFilename);
                }

            } else {
                loggerService.logError("generarFull: filename empty");
            }
        } catch (Exception ex) {
            loggerService.logError("generarFull: "+ ex.getMessage());
        }
    }

    public String getBucketName(String seller) {
        String bucketName = null;
        if ("facl".equals(seller)) {
            bucketName = faclBucketName;
        } else if ("fape".equals(seller)) {
            bucketName = fapeBucketName;
        } else if ("socl".equals(seller)) {
            bucketName = soclBucketName;
        } else if ("sope".equals(seller)) {
            bucketName = sopeBucketName;
        } else if ("tocl".equals(seller)) {
            bucketName = toclBucketName;
        } else if ("tope".equals(seller)) {
            bucketName = topeBucketName;
        }
        else {
            bucketName = faclBucketName;
        }
        loggerService.logInfo("getBucketName: seller=[" + seller + "], bucketName=[" + bucketName + "]");
        return bucketName;
    }

    @Autowired
    public void setPanguiPromoXmlBuilder(PanguiPromoXmlBuilder panguiPromoXmlBuilder) {
        this.panguiPromoXmlBuilder = panguiPromoXmlBuilder;
    }

    @Autowired
    public void setGcsStorageService(GcsStorageService gcsStorageService) {
        this.gcsStorageService = gcsStorageService;
    }

    @Autowired
    public void setEnvioPromDAO(EnvioPromDAO envioPromDAO) {
        this.envioPromDAO = envioPromDAO;
    }
}
