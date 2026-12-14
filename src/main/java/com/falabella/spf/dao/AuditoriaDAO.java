package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;

@Component
public class AuditoriaDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(AuditoriaDAO.class);

    @Autowired
    public AuditoriaDAO(Datasource datasource) {
        super(datasource);
    }

    public void createAuditoria(String usucode, String audfecha, String audoper, String audresult,
                                String audtabla, String audvalor, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtInsert = null;
        long corr = nextId(seller);
        try {
            StringBuffer sbInsert = new StringBuffer();

            sbInsert.append("INSERT INTO PRM_AUDIT");
            sbInsert.append("(AUDCORR, USUCODE, AUDFECHA, AUDOPER, AUDRESULT, AUDTABLA, AUDVALOR )");
            sbInsert.append(" VALUES(? ,? ,? ,? ,? ,?, ?)");

            stmtInsert = conn.prepareStatement(sbInsert.toString());

            stmtInsert.setLong(1, corr);
            stmtInsert.setString(2, usucode);
            stmtInsert.setTimestamp(3, toTimestamp(audfecha));
            DatasourceUtils.setLong(stmtInsert, 4, audoper);
            DatasourceUtils.setLong(stmtInsert, 5, audresult);
            stmtInsert.setString(6, audtabla);
            stmtInsert.setString(7, audvalor);
            stmtInsert.executeUpdate();
        } catch (Exception ex) {
            logger.error("No pudo ejecutar el insert de PRM_AUDIT" + ex.getMessage());
            logger.error("Insert no ejecutado : " + stmtInsert);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtInsert);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    /**
     * Convierte la fecha recibida (dd/MM/yyyy [HH:mm:ss]) a Timestamp, evitando TO_TIMESTAMP que difiere entre motores.
     * Si no se puede interpretar, usa la fecha/hora actual.
     */
    private Timestamp toTimestamp(String audfecha) {
        if (audfecha != null) {
            String[] formats = {"dd/MM/yyyy HH:mm:ss", "dd/MM/yyyy"};
            for (String format : formats) {
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat(format);
                    sdf.setLenient(false);
                    return new Timestamp(sdf.parse(audfecha.trim()).getTime());
                } catch (java.text.ParseException ignored) {
                    // prueba el siguiente formato
                }
            }
        }
        return new Timestamp(System.currentTimeMillis());
    }

    /**
     * Metodo que retorna el siguiente id de la secuencia usada para esta tabla
     *
     * @return
     * @throws Exception
     */
    public long nextId(String seller) throws Exception {
        try {
            return getNextSequenceValue("seq_auditoria", seller);
        } catch (Exception ex) {
            logger.error("Error en el select ejecutado no se pudo obtener el siguiente valor de la secuencia SEQ_AUDITORIA", ex);
            throw new RuntimeException(ex);
        }
    }
}
