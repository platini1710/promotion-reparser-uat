/*
 * Created on Jul 6, 2004
 *
 * To change the template for this generated file go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFValidacionNumerico;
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
public class ValidacionNumericoDAO extends SpfDao {

    static final private Log logger = LogFactory.getLog(ValidacionNumericoDAO.class);

//	@Autowired
//	private ValidacionDAO validacionDAO;

    @Autowired
    public ValidacionNumericoDAO(Datasource datasource) {
        super(datasource);
    }

    /**
     * Metodo que busca un SPFValidacionNumerico segun su valcode y condcode
     *
     * @param pValcode
     * @param pCondcode
     * @return SPFValidacionNumerico
     * @throws Exception
     */
    public SPFValidacionNumerico findById(String pValcode, String pCondcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        SPFValidacionNumerico result;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        try {
            StringBuffer sbSelect = new StringBuffer();
            sbSelect.append(" SELECT VALCODE  ,CODNCODE ,CODNNOMB ");
            sbSelect.append(" FROM SIS_VALIDNUM ");
            sbSelect.append(" WHERE VALCODE = ? ");
            sbSelect.append(" AND CODNCODE = ? ");
            stmtSelect = conn.prepareStatement(sbSelect.toString());
            DatasourceUtils.setLong(stmtSelect, 1, pValcode);
            DatasourceUtils.setLong(stmtSelect, 2, pCondcode);
            rs = stmtSelect.executeQuery();

            Collection c = makeCondicionAccionObjectsFromResultSet(rs);
            if (c.size() != 1)
                throw new Exception("id = " + pValcode);

            Iterator iter = c.iterator();

            result = (SPFValidacionNumerico) iter.next();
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
     * Metodo que crea un Collection de varios SPFValidacionNumerico
     *
     * @param rs
     * @return Collection
     * @throws java.sql.SQLException
     */
    public static Collection makeCondicionAccionObjectsFromResultSet(final ResultSet rs) throws Exception {
        Collection result = new ArrayList();
        while (rs.next()) {
            String valcode = rs.getString("VALCODE");
            String codncode = rs.getString("CODNCODE");
            String codnnomb = rs.getString("CODNNOMB");
            SPFValidacionNumerico m = new SPFValidacionNumerico(valcode, codncode, codnnomb);
            result.add(m);
        }
        return result;
    }

}
