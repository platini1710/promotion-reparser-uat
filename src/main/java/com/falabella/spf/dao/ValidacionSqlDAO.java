/*
 * Created on Jul 6, 2004
 *
 * To change the template for this generated file go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFValidacion;
import com.falabella.spf.model.SPFValidacionSql;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Collection;
import java.util.Iterator;

/**
 * @author Owner
 * <p>
 * To change the template for this generated type comment go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
@Component
public class ValidacionSqlDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(ValidacionSqlDAO.class);

    @Autowired
    public ValidacionSqlDAO(Datasource datasource) {
        super(datasource);
    }

    /**
     * Metodo que busca una validacionSQL segun su valcode y codscode
     *
     * @param pValcode
     * @param pCondcode
     * @return
     * @throws Exception
     */
    public SPFValidacionSql findById(String pValcode, String pCondcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        SPFValidacionSql result = null;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append(" SELECT VALCODE  ,CODSCODE ,CODSDESC ,CODSQL, CODFILTER,CODIDCONECTION,CODCHKCODE,CODVALUPA   ");
            sbSelect.append(" FROM SIS_VALIDSQL ");
            sbSelect.append(" WHERE VALCODE = ? ");
            sbSelect.append(" AND CODSCODE = ? ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            DatasourceUtils.setLong(stmtSelect, 1, pValcode);
            stmtSelect.setString(2, pCondcode);
            rs = stmtSelect.executeQuery();
            Collection c = makeCondicionAccionObjectsFromResultSet(rs);

            if (c.size() != 1) {
                throw new RuntimeException("id = " + pValcode);
            }

            Iterator iter = c.iterator();
            result = (SPFValidacionSql) iter.next();
            return result;
        } catch (Exception ex) {
            logger.error("Select no ejecutado : " + sbSelect + ",VALCODE = " + pValcode + " CODSCODE = " + pCondcode, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }

    }

    /**
     * Metodo que busca una validacionSQL segun su valcode
     *
     * @param pValcode
     * @return
     * @throws Exception
     */
    public SPFValidacionSql findByValcode(String pValcode, SPFValidacion val, String seller) throws Exception {
        Connection conn = getConnection(seller);
        SPFValidacionSql result;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

//		validacionDAO.setDatasourceAlias(getDatasourceAlias());
//		SPFValidacion val = validacionDAO.findById(pValcode);
        try {
            sbSelect.append(" SELECT VALCODE  ,CODSCODE ,CODSDESC ,CODSQL, CODFILTER,CODIDCONECTION,CODCHKCODE,CODVALUPA ");
            sbSelect.append(" FROM SIS_VALIDSQL ");
            sbSelect.append(" WHERE VALCODE = ? ");
            if (val.getValorden() != null) {
                if (val.getValorden().trim().equals("C")) {
                    sbSelect.append(" ORDER BY CODSCODE ");
                }
                if (val.getValorden().trim().equals("D")) {
                    sbSelect.append(" ORDER BY CODSDESC ");
                }
            }

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            DatasourceUtils.setLong(stmtSelect, 1, pValcode);
            rs = stmtSelect.executeQuery();
            Collection c = makeCondicionAccionObjectsFromResultSet(rs);
            if (c.size() != 1) {
                logger.error("Select con tamano = " + c.size() + " ," + sbSelect + " ,VALCODE =" + pValcode);
                throw new Exception();
            }

            Iterator iter = c.iterator();
            result = (SPFValidacionSql) iter.next();
            return result;
        } catch (Exception ex) {
            logger.error("Select no ejecutado : " + sbSelect + " ,VALCODE =" + pValcode, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    /**
     * Metodo que crea un Collection de varias ValidacionSql
     *
     * @param rs
     * @return
     * @throws java.sql.SQLException
     */
    public static Collection makeCondicionAccionObjectsFromResultSet(final ResultSet rs) throws Exception {
        Collection result = new java.util.ArrayList();
        while (rs.next()) {
            String valcode = rs.getString("VALCODE");
            String codscode = rs.getString("CODSCODE");
            String codsdesc = rs.getString("CODSDESC");
            String codsql = rs.getString("CODSQL");
            String codfilter = rs.getString("CODFILTER");
            String codidconection = rs.getString("CODIDCONECTION");
            String codchkcode = rs.getString("CODCHKCODE");
            String codvalupa = rs.getString("CODVALUPA");

            SPFValidacionSql m = new SPFValidacionSql(valcode, codscode, codsdesc, codsql, codfilter, codidconection, codchkcode, codvalupa);
            result.add(m);
        }
        return result;
    }
}
