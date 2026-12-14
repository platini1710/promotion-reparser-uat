package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFAtributo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

@Component
public class AtributoDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(AtributoDAO.class);

    private static final String selectFields = "SELECT PRM_ATRIBUTO.ATRCODE, PRM_ATRIBUTO.ATRDESC, PRM_ATRIBUTO.ATRDISPLAY , PRM_ATRIBUTO.ATRTIPO, PRM_ATRIBUTO.ATRTIPDAT, PRM_ATRIBUTO.VALCODE, PRM_ATRIBUTO.ENTNOMB, PRM_ATRIBUTO.ENTCODE, PRM_ATRIBUTO.ATRCOND, PRM_ATRIBUTO.ATRBENEF, PRM_ATRIBUTO.ATRPERM, PRM_ATRIBUTO.ATREVOBJ, PRM_ATRIBUTO.ATRINFOR, PRM_ATRIBUTO.ATRHAYDEFAULT, PRM_ATRIBUTO.ATRDEFAULT, PRM_ATRIBUTO.ATRSEPMIL, PRM_ATRIBUTO.ATRCODWS ";

    @Autowired
    public AtributoDAO(Datasource datasource) {
        super(datasource);
    }

    public SPFAtributo findById(String pAtrcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        SPFAtributo result;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();
        try {
            if (pAtrcode == null) {
                throw new Exception("Variable ATRCODE no puede ser nula");
            }

            sbSelect.append(selectFields);
            sbSelect.append(" FROM PRM_ATRIBUTO ");
            sbSelect.append(" WHERE rtrim(ATRCODE) = ? ");
            sbSelect.append(" ORDER BY UPPER(ATRDESC) ASC ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, pAtrcode.trim());
            rs = stmtSelect.executeQuery();
            Collection c = makeObjectsFromResultSet(rs);

            if (c.size() != 1) {
                logger.info("Select no tiene datos : " + sbSelect + " ,ATRCODE =" + pAtrcode + " ,Resultado = " + c.size());
                return new SPFAtributo();
            }

            Iterator iter = c.iterator();
            result = (SPFAtributo) iter.next();
            return result;
        } catch (Exception ex) {
            logger.error("Select no ejecutado : " + sbSelect + " ,ATRCODE =" + pAtrcode, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFAtributo> findAll(String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        String strSelect = "";
        try {
            strSelect = "SELECT ATRCODE,ATRTIPDAT,VALCODE FROM PRM_ATRIBUTO";
            stmtSelect = conn.prepareStatement(strSelect);
            rs = stmtSelect.executeQuery();
            List<SPFAtributo> spfAtributos = makeObjectsFromResultSet2(rs);
            return spfAtributos;
        } catch (Exception ex) {
            logger.error("Select no ejecutado : " + strSelect, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFAtributo> findByAll2(String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append(selectFields);
            sbSelect.append(" FROM PRM_ATRIBUTO ");
            sbSelect.append(" ORDER BY UPPER(ATRDESC) ASC ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            rs = stmtSelect.executeQuery();
            return makeObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select : " + sbSelect, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public static List<SPFAtributo> makeObjectsFromResultSet(final ResultSet rs) throws Exception {
        List<SPFAtributo> result = new ArrayList();
        while (rs.next()) {
            String atrcode = "";
            if (rs.getString("ATRCODE") != null)
                atrcode = rs.getString("ATRCODE").trim();

            String atrdesc = rs.getString("ATRDESC");
            String atrdisplay = rs.getString("ATRDISPLAY");
            String atrtipo = rs.getString("ATRTIPO");
            String atrtipdat = rs.getString("ATRTIPDAT");
            String valcode = rs.getString("VALCODE");

            String entnomb = "";
            if (rs.getString("ENTNOMB") != null)
                entnomb = rs.getString("ENTNOMB").trim();
            String entcode = "";
            if (rs.getString("ENTCODE") != null)
                entcode = rs.getString("ENTCODE").trim();

            String atrcond = rs.getString("ATRCOND");
            String atrbenef = rs.getString("ATRBENEF");
            String atrperm = rs.getString("ATRPERM");
            String atrevobj = rs.getString("ATREVOBJ");
            String atrinfor = rs.getString("ATRINFOR");
            String atrhaydefault = rs.getString("ATRHAYDEFAULT");
            String atrdefault = rs.getString("ATRDEFAULT");
            String atrsepmil = rs.getString("ATRSEPMIL") == null ? "N" : rs.getString("ATRSEPMIL");
            String atrcodws = rs.getString("ATRCODWS");

            SPFAtributo m = new SPFAtributo(atrcode, atrdesc, atrdisplay, atrtipo, atrtipdat, valcode, entnomb, entcode,
                    atrcond, atrbenef, atrperm, atrevobj, atrinfor, atrhaydefault, atrdefault, atrsepmil, atrcodws);

            result.add(m);
        }
        return result;
    }

    public List<SPFAtributo> makeObjectsFromResultSet2(final ResultSet rs) throws Exception {
        List<SPFAtributo> result = new ArrayList();
        while (rs.next()) {
            String atrcode = "";
            if (rs.getString("ATRCODE") != null)
                atrcode = rs.getString("ATRCODE").trim();
            String atrtipdat = rs.getString("ATRTIPDAT");
            String valcode = rs.getString("VALCODE");
            SPFAtributo spfAtributo = new SPFAtributo();
            spfAtributo.setAtrcode(atrcode);
            spfAtributo.setAtrtipdat(atrtipdat);
            spfAtributo.setValcode(valcode);
            result.add(spfAtributo);
        }
        return result;
    }
}
