package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFProrateo;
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
public class ProrrateoDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(ProrrateoDAO.class);

    @Autowired
    public ProrrateoDAO(Datasource datasource) {
        super(datasource);
    }

    public List<SPFProrateo> findyEstadoAndAcpcode(String pEstado, String acpcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append(" SELECT pt.PRMCODE PRMCODE,PRTVARIAB,PRTOPER,PRTVALOR,PRTVALDESC ,PRTPDESC,PRTCORR");
            sbSelect.append(" FROM PRM_PRORATEO pt, PRM_PROMOCION pm, PRM_ACCUNIDAD au ");
            sbSelect.append(" WHERE RTRIM(pm.UACODE)  = RTRIM(au.UACODE) ");
            sbSelect.append(" AND pt.PRMCODE = pm.PRMCODE ");
            sbSelect.append(" AND pm.PRMESTADO = ? ");
            sbSelect.append(" AND au.ACPCODE = ?  ");

            if (!StringUtils.hasLength(acpcode) || !acpcode.matches("-?\\d+(\\.\\d+)?"))
                acpcode = "1";
            if (!StringUtils.hasLength(pEstado))
                pEstado = "V";

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, pEstado);
            stmtSelect.setLong(2, Long.parseLong(acpcode));

            rs = stmtSelect.executeQuery();
            return makeProrrateoObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select" + sbSelect + ", ACPCODE = " + acpcode + " PRMESTADO = " + pEstado, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFProrateo> findByPrmcode(Long prmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (prmcode == null || prmcode <= 0)
                return new ArrayList<>();

            sbSelect.append(" SELECT PRMCODE,PRTVARIAB,PRTOPER,PRTVALOR,PRTVALDESC,PRTPDESC,PRTCORR ");
            sbSelect.append(" FROM PRM_PRORATEO ");
            sbSelect.append(" WHERE PRMCODE = ? ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, prmcode);

            rs = stmtSelect.executeQuery();
            return makeProrrateoObjectsFromResultSet(rs);
        } catch (SQLException ex) {
            logger.error("select: " + sbSelect + ", PRMCODE = " + prmcode, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFProrateo> makeProrrateoObjectsFromResultSet(final ResultSet rs) throws SQLException {
        List<SPFProrateo> result = new ArrayList();
        while (rs.next()) {
            String prmcode = rs.getString("PRMCODE");
            String prtvariab = rs.getString("PRTVARIAB");
            String prtoper = rs.getString("PRTOPER");
            String prtvalor = rs.getString("PRTVALOR");
            String prtvaldesc = rs.getString("PRTVALDESC");
            String prtcorr = rs.getString("PRTCORR");
            SPFProrateo prorrateo = new SPFProrateo(prmcode, prtvariab, prtoper, prtvalor, prtvaldesc, prtcorr);
            result.add(prorrateo);
        }
        return result;
    }
}
