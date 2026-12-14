package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SpfDao {

    private final static Logger logger = LogManager.getLogger(SpfDao.class);

    /**
     * DAO sin estado: cada método recibe el seller (alias de la unidad de negocio) con el que se resuelve el datasource.
     */
    private final Datasource datasource;

    public SpfDao(Datasource datasource) {
        this.datasource = datasource;
    }

    public Connection getConnection(String alias) throws Exception {
        if (alias.endsWith("spf"))
            return datasource.getConnection(alias);
        else
            return datasource.getConnection(alias + "spf");
    }


    /**
     * Siguiente valor de secuencia en la base del seller indicado.
     * La sintaxis se resuelve según el motor (Oracle / PostgreSQL).
     */
    public Long getNextSequenceValue(String seqName, String seller) throws Exception {
        return getNextSequenceValue(getConnection(seller), seqName);
    }

    private Long getNextSequenceValue(Connection conn, String seqName) throws Exception {
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        try {
            stmtSelect = conn.prepareStatement(DatasourceUtils.nextValSql(conn, seqName));
            rs = stmtSelect.executeQuery();
            if (rs.next()) {
                return rs.getLong(1);
            }
            throw new Exception("Error obteniendo NEXTVAL de [" + seqName + "]");
        } catch (Exception ex) {
            logger.error(ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }
}
