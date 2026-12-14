/*
 * Created on Jul 6, 2004
 *
 * To change the template for this generated file go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFValidacionAlfaLargo;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

/**
 * @author Owner
 * <p>
 * To change the template for this generated type comment go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
@Component
public class ValidacionAlfaLargoDAO extends SpfDao {

    static final private Log logger = LogFactory.getLog(ValidacionAlfaLargoDAO.class);

//	@Autowired
//	private ValidacionDAO validacionDAO;

    @Autowired
    public ValidacionAlfaLargoDAO(Datasource datasource) {
        super(datasource);
    }

    /**
     * Metodo que busca validacion alfa largo por valcode y colcode
     *
     * @param pValcode
     * @param pConlcode
     * @return ValidacionAlfaLargo
     * @throws Exception
     */
    public SPFValidacionAlfaLargo findById(String pValcode, String pConlcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        SPFValidacionAlfaLargo result;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        try {
            StringBuffer sbSelect = new StringBuffer();
            sbSelect.append(" SELECT VALCODE  ,CODLCODE ,CODLNOMB ");
            sbSelect.append(" FROM SIS_VALIDALFALG ");
            sbSelect.append(" WHERE VALCODE = ? ");
            sbSelect.append(" AND rtrim(CODLCODE) = ? ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            DatasourceUtils.setLong(stmtSelect, 1, pValcode);
            stmtSelect.setString(2, pConlcode.trim());
            rs = stmtSelect.executeQuery();
            Collection c = makeCondicionAccionObjectsFromResultSet(rs);

            if (c.size() != 1)
                throw new Exception("no encontado id = " + pValcode + " o mas de uno");

            Iterator iter = c.iterator();
            result = (SPFValidacionAlfaLargo) iter.next();
            return result;
        } catch (SQLException ex) {
            logger.error(ex);
            logger.error("Select no ejecutado : " + stmtSelect);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }

    }

    /**
     * Metodo que crea un Collection de varios ValidacionAlfaLargo
     *
     * @param rs
     * @return
     * @throws java.sql.SQLException
     */
    public Collection makeCondicionAccionObjectsFromResultSet(final ResultSet rs) throws Exception {
        Collection result = new java.util.ArrayList();
        while (rs.next()) {
            String valcode = rs.getString("VALCODE");
            String codacode = rs.getString("CODLCODE");
            String codanomb = rs.getString("CODLNOMB");
            SPFValidacionAlfaLargo m = new SPFValidacionAlfaLargo(valcode, codacode, codanomb);
            result.add(m);
        }
        return result;
    }

}
