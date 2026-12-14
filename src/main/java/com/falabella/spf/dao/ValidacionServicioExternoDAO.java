/*
 * Created on Jul 6, 2004
 *
 * To change the template for this generated file go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFValidacionServicioExterno;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
public class ValidacionServicioExternoDAO extends SpfDao {

    static final private Log log = LogFactory.getLog(ValidacionServicioExternoDAO.class);

    @Autowired
    public ValidacionServicioExternoDAO(Datasource datasource) {
        super(datasource);
    }

    public SPFValidacionServicioExterno findById(String pValcode, String pCodsrvcodg, String seller) throws Exception {
        Connection conn = getConnection(seller);
        SPFValidacionServicioExterno result;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();
        try {
            sbSelect.append(" SELECT VALCODE  ,CODSRVCODG ,CODSRVCODE ,CODFLDCODE, CODFLDDESC,CODFLDLIST,CODMAXROWS");
            sbSelect.append(" FROM SIS_VALIDSRV ");
            sbSelect.append(" WHERE VALCODE = ? ");
            sbSelect.append(" AND CODSRVCODG = ? ");
            stmtSelect = conn.prepareStatement(sbSelect.toString());
            DatasourceUtils.setLong(stmtSelect, 1, pValcode);
            stmtSelect.setString(2, pCodsrvcodg);
            rs = stmtSelect.executeQuery();
            Collection c = makeCondicionAccionObjectsFromResultSet(rs);
            if (c.size() != 1)
                throw new Exception("id = " + pValcode);
            Iterator iter = c.iterator();
            result = (SPFValidacionServicioExterno) iter.next();
            return result;
        } catch (Exception ex) {
            log.error("Select no ejecutado : " + sbSelect + ",VALCODE = " + pValcode + " Codsrvcodg = " + pCodsrvcodg, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public SPFValidacionServicioExterno findByValcode(String pValcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();
        try {
            sbSelect.append(" SELECT VALCODE  ,CODSRVCODG ,CODSRVCODE ,CODFLDCODE, CODFLDDESC,CODFLDLIST,CODMAXROWS");
            sbSelect.append(" FROM SIS_VALIDSRV ");
            sbSelect.append(" WHERE VALCODE = ? ");
            stmtSelect = conn.prepareStatement(sbSelect.toString());
            DatasourceUtils.setLong(stmtSelect, 1, pValcode);
            rs = stmtSelect.executeQuery();

            Collection c = makeCondicionAccionObjectsFromResultSet(rs);
            if (c.size() != 1)
                throw new Exception("id = " + pValcode);

            Iterator iter = c.iterator();
            return (SPFValidacionServicioExterno) iter.next();
        } catch (SQLException ex) {
            log.error("Select no ejecutado : " + sbSelect + ",VALCODE = " + pValcode, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public Collection makeCondicionAccionObjectsFromResultSet(final ResultSet rs) throws Exception {
        Collection result = new ArrayList();
        while (rs.next()) {
            String valcode = rs.getString("VALCODE");
            String codsrvcodg = rs.getString("CODSRVCODG");
            String codsrvcode = rs.getString("CODSRVCODE");
            String codfldcode = rs.getString("CODFLDCODE");
            String codflddesc = rs.getString("CODFLDDESC");
            String codfldlist = rs.getString("CODFLDLIST");
            String codmaxrows = rs.getString("CODMAXROWS");
            SPFValidacionServicioExterno m = new SPFValidacionServicioExterno(valcode, codsrvcodg, codsrvcode, codfldcode, codflddesc, codfldlist, codmaxrows);
            result.add(m);
        }
        return result;
    }
}
