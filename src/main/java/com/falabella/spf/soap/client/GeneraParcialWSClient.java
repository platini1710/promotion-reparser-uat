package com.falabella.spf.soap.client;

import com.falabella.spf.soap.gen.GeneraParcialWS;
import com.falabella.spf.soap.gen.GeneraParcialWSResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

public class GeneraParcialWSClient extends WebServiceGatewaySupport {

    private final static Logger logger = LogManager.getLogger(GeneraParcialWSClient.class);

    public void generaParcial(String prmCodUsr, String usuCode, String uri) {
        try {
            GeneraParcialWS request = new GeneraParcialWS();
            request.setPrmcodusr(prmCodUsr);
            request.setUsucode(usuCode);
            setDefaultUri(uri);

            logger.info("requesting partial xml file generation: [{}] panguiUserCode [{}], userCode [{}]", getDefaultUri(), prmCodUsr, usuCode);
            GeneraParcialWSResponse response = (GeneraParcialWSResponse) getWebServiceTemplate().marshalSendAndReceive(request);
            logger.info("response WS: [{}]", response.getGeneraParcialWSReturn());
        } catch (Exception ex) {
            logger.error(ex);
        }
    }
}