package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFModAccion;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Component
public class ModAccionDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(ModAccionDAO.class);

    @Autowired
    public ModAccionDAO(Datasource datasource) {
        super(datasource);
    }

    public List<SPFModAccion> findList(String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append(" SELECT ACCCODE, ACCDISPLAY ");
            sbSelect.append(" FROM MOD_ACCION ");
            sbSelect.append(" ORDER BY UPPER(ACCDISPLAY) ASC");

            stmtSelect = conn.prepareStatement(sbSelect.toString());

            rs = stmtSelect.executeQuery();
            return makeModAccionObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select: " + sbSelect, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFModAccion> makeModAccionObjectsFromResultSet(final ResultSet rs) throws java.sql.SQLException {
        List<SPFModAccion> result = new ArrayList();
        while (rs.next()) {
            String acccode = rs.getString("ACCCODE").trim();
            String accdisplay = rs.getString("ACCDISPLAY");

            SPFModAccion spfModAccion = new SPFModAccion(acccode, accdisplay);
            result.add(spfModAccion);
        }
        return result;
    }

}
