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
import java.util.HashMap;
import java.util.Map;

@Component
public class FapeBrandDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(FapeBrandDAO.class);

    @Autowired
    public FapeBrandDAO(Datasource datasource) {
        super(datasource);
    }

    public Map<String, String> loadAllBrands(String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        Map<String, String> result = new HashMap<>();
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append("SELECT CMARCA, XDESC_MARCA FROM PRDMRCEF ORDER BY CMARCA");
            stmtSelect = conn.prepareStatement(sbSelect.toString());
            rs = stmtSelect.executeQuery();

            while (rs.next()) {
                String cmarca = rs.getString("CMARCA");
                String xdescMarca = rs.getString("XDESC_MARCA");
                // Mapeo invertido: clave = XDESC_MARCA (descripción), valor = CMARCA (código)
                if (xdescMarca != null && !xdescMarca.trim().isEmpty()) {
                    result.put(xdescMarca.trim(), cmarca != null ? cmarca.trim() : "");
                }
            }
            return result;
        } catch (Exception ex) {
            logger.error("Error ejecutando Select = " + sbSelect, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    /**
     * Consulta la descripción de una marca específica en BD.
     *
     * @param cmarca - Código de marca
     * @return Descripción de marca o null si no existe
     * @throws Exception en caso de error
     */
    public String getBrandDescription(String cmarca, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append("SELECT XDESC_MARCA FROM PRDMRCEF WHERE CMARCA = ?");
            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, cmarca != null ? cmarca.trim() : "");
            rs = stmtSelect.executeQuery();

            if (rs.next()) {
                return rs.getString("XDESC_MARCA");
            }
            return null;
        } catch (Exception ex) {
            logger.error("Error ejecutando Select = " + sbSelect + ", CMARCA :" + cmarca, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    /**
     * Consulta el código de marca (CMARCA) a partir de su descripción (XDESC_MARCA).
     *
     * @param xdescMarca - Descripción de marca
     * @return Código de marca (CMARCA) o null si no existe
     * @throws Exception en caso de error
     */
    public String getCmarcaByXdesc(String xdescMarca, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append("SELECT CMARCA FROM PRDMRCEF WHERE XDESC_MARCA = ?");
            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, xdescMarca != null ? xdescMarca.trim() : "");
            rs = stmtSelect.executeQuery();

            if (rs.next()) {
                return rs.getString("CMARCA");
            }
            return null;
        } catch (Exception ex) {
            logger.error("Error ejecutando Select = " + sbSelect + ", XDESC_MARCA :" + xdescMarca, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }
}