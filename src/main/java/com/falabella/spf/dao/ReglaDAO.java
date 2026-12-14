package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFListCond;
import com.falabella.spf.model.SPFRegla;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Component
public class ReglaDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(ReglaDAO.class);

    @Autowired
    public ReglaDAO(Datasource datasource) {
        super(datasource);
    }

    public void createRegla(SPFRegla spfRegla, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtInsert = null;
        conn.setAutoCommit(false);
        try {
            long regcorr = getUniqueIdRegla(conn, Long.parseLong(spfRegla.getPrmcode()));
            StringBuffer sbInsert = new StringBuffer();
            sbInsert.append("INSERT INTO PRM_REGLA");
            sbInsert.append(" (PRMCODE,REGCORR,REGTIPO,REGOPCION,REGLOGIC,REGPAREINI,ACCCODE,REGPAREFIN) ");
            sbInsert.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?) ");

            stmtInsert = conn.prepareStatement(sbInsert.toString());

            stmtInsert.setLong(1, Long.parseLong(spfRegla.getPrmcode()));
            stmtInsert.setLong(2, regcorr);
            stmtInsert.setString(3, spfRegla.getRegtipo());
            stmtInsert.setLong(4, Long.parseLong(spfRegla.getRegopcion()));
            stmtInsert.setString(5, spfRegla.getReglogic());
            stmtInsert.setLong(6, Long.parseLong(spfRegla.getRegpareini()));
            stmtInsert.setString(7, spfRegla.getAcccode());
            stmtInsert.setLong(8, Long.parseLong(spfRegla.getRegparefin()));

            int rows = stmtInsert.executeUpdate();
            if (rows != 1) {
                logger.error("Insert no ejecutado : " + sbInsert + " ,PRMCODE =" + Long.parseLong(spfRegla.getPrmcode()) + " ,REGCORR =" + regcorr
                        + " ,REGTIPO =" + spfRegla.getRegtipo() + " ,REGOPCION =" + spfRegla.getRegopcion() + " ,REGLOGIC =" + spfRegla.getReglogic() + " ,REGPAREINI ="
                        + spfRegla.getRegpareini() + " ,ACCCODE =" + spfRegla.getAcccode() + " ,REGPAREFIN =" + spfRegla.getRegparefin() + ",Resultado = " + rows);
                throw new Exception();
            }
            conn.commit();
            String accdisplay = getAccdisplay(conn, spfRegla.getAcccode());
            spfRegla.setAccdisplay(accdisplay);
            spfRegla.setRegcorr(String.valueOf(regcorr));
        } catch (Exception ex) {
            logger.error(ex.getMessage());
            logger.error("Insert no ejecutado : " + stmtInsert);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtInsert);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public long getUniqueIdRegla(Connection conn, long prmcode) throws Exception {
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;

        StringBuffer sbSelect = new StringBuffer();
        sbSelect.append("SELECT COALESCE(max(REGCORR),0)+1 FROM PRM_REGLA WHERE PRMCODE = ?");
        try {
            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, prmcode);
            rs = stmtSelect.executeQuery();
            rs.next();
            return rs.getLong(1);
        } catch (Exception e) {
            return 1;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
        }
    }

    public String getAccdisplay(Connection conn, String pAcccode) throws Exception {
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();
        sbSelect.append(" SELECT ACCDISPLAY");
        sbSelect.append(" FROM MOD_ACCION");
        sbSelect.append(" where rtrim(ACCCODE) = ?");
        try {
            if (pAcccode == null) {
                throw new Exception("Variable ACCCODE no puede ser nula");
            }

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, pAcccode.trim());
            rs = stmtSelect.executeQuery();

            String accdisplay = null;
            if (rs.next())
                accdisplay = rs.getString("ACCDISPLAY");
            return accdisplay;
        } catch (Exception ex) {
            logger.error("No pudo ejecutar getAccdisplay, sbSelect = " + sbSelect + " ,ACCCODE=" + pAcccode, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
        }
    }

    public void deleteRegla(String pPrmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtDelete = null;
        StringBuffer sbDelete = new StringBuffer();
        try {
            sbDelete.append("DELETE FROM PRM_REGLA  WHERE PRMCODE = ?");

            stmtDelete = conn.prepareStatement(sbDelete.toString());

            stmtDelete.setLong(1, Long.parseLong(pPrmcode));
            stmtDelete.executeUpdate();
        } catch (Exception ex) {
            logger.error("No pudo ejecutar el delete de la regla" + sbDelete, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtDelete);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFRegla> findByEstadoAndAcpcode(String pEstado, String acpcode,String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append("	SELECT PRM_REGLA.PRMCODE PRMCODE,REGCORR,REGOPCION,REGTIPO,ACCCODE,REGLOGIC,REGPAREINI,REGPAREFIN ");
            sbSelect.append("	FROM PRM_REGLA, PRM_PROMOCION, PRM_ACCUNIDAD ");
            sbSelect.append("	WHERE PRM_REGLA.PRMCODE = PRM_PROMOCION.PRMCODE ");
            sbSelect.append("	AND RTRIM(PRM_PROMOCION.UACODE)  = RTRIM(PRM_ACCUNIDAD.UACODE) ");
            sbSelect.append("	AND PRM_PROMOCION.PRMESTADO = ? ");
            sbSelect.append("   AND PRM_ACCUNIDAD.ACPCODE = ? ");
            sbSelect.append("	ORDER BY PRMCODE ASC,REGCORR ASC ");

            if (!StringUtils.hasLength(acpcode) || !acpcode.matches("-?\\d+(\\.\\d+)?"))
                acpcode = "1";
            if (!StringUtils.hasLength(pEstado))
                pEstado = "V";

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, pEstado);
            stmtSelect.setLong(2, Long.parseLong(acpcode));

            rs = stmtSelect.executeQuery();
            List<SPFRegla> result = makeReglaObjectsFromResultSet(rs);
            return result;
        } catch (SQLException ex) {
            logger.error("select : " + sbSelect, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFRegla> findByPrmcode(Long prmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (prmcode == null || prmcode <= 0)
                return new ArrayList<>();

            sbSelect.append("SELECT PRMCODE, REGCORR, MOD_ACCION.ACCORDEN, REGTIPO, REGOPCION, REGLOGIC, REGPAREINI, PRM_REGLA.ACCCODE, ACCDISPLAY, REGPAREFIN ");
            sbSelect.append("FROM PRM_REGLA, MOD_ACCION ");
            sbSelect.append("WHERE rtrim(PRM_REGLA.ACCCODE) = rtrim(MOD_ACCION.ACCCODE) ");
            sbSelect.append("AND PRMCODE = ? ");
            sbSelect.append("ORDER BY REGTIPO DESC,REGCORR ASC");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, prmcode);

            rs = stmtSelect.executeQuery();
            return makeReglaObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select : " + sbSelect, ex.getMessage());
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFRegla> makeReglaObjectsFromResultSet(final ResultSet rs) throws java.sql.SQLException {
        List<SPFRegla> result = new ArrayList();
        while (rs.next()) {
            String acccode = rs.getString("ACCCODE");
            if (!StringUtils.hasLength(acccode) || !StringUtils.hasLength(acccode.trim()))
                continue;

            acccode =  acccode.trim();
            String prmcode = rs.getString("PRMCODE");
            String regcorr = rs.getString("REGCORR");
            String regtipo = rs.getString("REGTIPO");
            String regopcion = rs.getString("REGOPCION");
            String reglogic = rs.getString("REGLOGIC");
            String regpareini = rs.getString("REGPAREINI");
            String regparefin = rs.getString("REGPAREFIN");

            if (StringUtils.hasLength(reglogic))
                reglogic = reglogic.trim();

            SPFRegla spfRegla = new SPFRegla(prmcode, regcorr, regtipo, regopcion, reglogic, regpareini, acccode, regparefin);
            result.add(spfRegla);
        }

        return result;
    }

}
