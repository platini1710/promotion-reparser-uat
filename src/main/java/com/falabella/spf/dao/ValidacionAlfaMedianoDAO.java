/*
 * Created on Jul 6, 2004
 *
 * To change the template for this generated file go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFValidacionAlfaMediano;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/**
 * @author Owner
 * <p>
 * To change the template for this generated type comment go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
@Component
public class ValidacionAlfaMedianoDAO extends SpfDao {

    static final private Log logger = LogFactory.getLog(ValidacionAlfaMedianoDAO.class);

//	@Autowired
//	private ValidacionDAO validacionDAO;

    @Autowired
    public ValidacionAlfaMedianoDAO(Datasource datasource) {
        super(datasource);
    }

    /**
     * Metodo que busca una validacion alfa mediano segun valcode y codacode
     *
     * @param pValcode
     * @param pCondcode
     * @return ValidacionAlfaMediano
     * @throws Exception
     */
    public SPFValidacionAlfaMediano findById(String pValcode, String pCondcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        SPFValidacionAlfaMediano result;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;

        try {
            StringBuffer sbSelect = new StringBuffer();
            sbSelect.append(" SELECT VALCODE  ,CODACODE ,CODANOMB ");
            sbSelect.append(" FROM SIS_VALIDALFA3 ");
            sbSelect.append(" WHERE VALCODE = ? ");
            sbSelect.append(" AND CODACODE = ? ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            DatasourceUtils.setLong(stmtSelect, 1, pValcode);
            stmtSelect.setString(2, pCondcode);
            rs = stmtSelect.executeQuery();
            Collection c = makeCondicionAccionObjectsFromResultSet(rs);

            if (c.size() != 1)
                throw new Exception("id = " + pValcode);

            Iterator iter = c.iterator();
            result = (SPFValidacionAlfaMediano) iter.next();
        } catch (Exception ex) {
            logger.error(ex);
            logger.error("Select no ejecutado : " + stmtSelect);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }

        return result;

    }

    /**
     * Metodo que crea un Collection de varios validacion alfa mediano
     *
     * @param rs
     * @return Collection
     * @throws Exception
     */
    public Collection makeCondicionAccionObjectsFromResultSet(final ResultSet rs) throws Exception {
        Collection result = new ArrayList();
        while (rs.next()) {
            String valcode = rs.getString("VALCODE");
            String codacode = rs.getString("CODACODE");
            String codanomb = rs.getString("CODANOMB");
            SPFValidacionAlfaMediano m = new SPFValidacionAlfaMediano(valcode, codacode, codanomb);
            result.add(m);
        }
        return result;
    }

}
