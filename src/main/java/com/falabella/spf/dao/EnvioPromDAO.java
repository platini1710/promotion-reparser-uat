package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EnvioPromDAO extends SpfDao {

    @Autowired
    public EnvioPromDAO(Datasource datasource) {
        super(datasource);
    }

    public String getSecParciales(String seller) throws Exception {
        Long secuencia = getNextSequenceValue("SEQ_FILE_PROM", seller);
        return String.valueOf(secuencia);
    }

    public String getUniqueIdEnvioProm(String seller) throws Exception {
        Long secuencia = getNextSequenceValue("SEQ_ENVIO_PROM", seller);
        return String.valueOf(secuencia);
    }
}
