package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFProrateoDet;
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
public class ProrrateoDetDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(ProrrateoDetDAO.class);

    @Autowired
    public ProrrateoDetDAO(Datasource datasource) {
        super(datasource);
    }

    public List<SPFProrateoDet> findByPrmcodeAndPrtcorr(String prmcode, String prtcorr, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (!StringUtils.hasLength(prmcode) || !prmcode.matches("-?\\d+(\\.\\d+)?"))
                return new ArrayList<>();
            if (!StringUtils.hasLength(prtcorr) || !prtcorr.matches("-?\\d+(\\.\\d+)?"))
                return new ArrayList<>();

            sbSelect.append("SELECT PRMCODE,PRTCODVAR,PRTCORR FROM PRM_PRORATEO_DET ");
            sbSelect.append("WHERE PRMCODE = ? AND PRTCORR = ? ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, Long.parseLong(prmcode.trim()));
            stmtSelect.setLong(2, Long.parseLong(prmcode.trim()));

            rs = stmtSelect.executeQuery();
            return makeProrrateoDeTObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select: " + sbSelect + ", PRMCODE = " + prmcode, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFProrateoDet> findByPrmcode(Long prmcode, String seller) throws Exception{
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (prmcode == null || prmcode <= 0)
                return new ArrayList<>();

            sbSelect.append(" SELECT PRMCODE,PRTCODVAR,PRTCORR FROM PRM_PRORATEO_DET ");
            sbSelect.append(" WHERE PRMCODE = ? ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, prmcode);

            rs = stmtSelect.executeQuery();
            return makeProrrateoDeTObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select: " + sbSelect + ", PRMCODE = " + prmcode,ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFProrateoDet> makeProrrateoDeTObjectsFromResultSet(final ResultSet rs) throws SQLException {
        List<SPFProrateoDet> result = new ArrayList();
        while (rs.next()){
            String prmcode= rs.getString("PRMCODE");
            String prtcodvar= rs.getString("PRTCODVAR");
            String prtcorr= rs.getString("PRTCORR");
            SPFProrateoDet spfProrateoDet = new SPFProrateoDet(prmcode,prtcodvar,prtcorr);
            result.add(spfProrateoDet);
        }
        return result;
    }
}
