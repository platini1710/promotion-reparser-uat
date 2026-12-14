package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFListaDet;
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
public class ListaDetDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(ListaDetDAO.class);

    @Autowired
    public ListaDetDAO(Datasource datasource) {
        super(datasource);
    }

    public List<SPFListaDet> findAllVigenteAndAcpcode(String acpcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append(" SELECT LISCORR, DLISCODE, DLISNOMB, LISVARVALOR, DLISVALOR ");
            sbSelect.append(" FROM PRM_LISTA_DET ");
            sbSelect.append(" WHERE CAST(LISCORR AS VARCHAR(50)) IN (SELECT DISTINCT RTRIM(CONDVALOR) ");
            sbSelect.append("       FROM PRM_PROMOCION p, PRM_CONDICION c, PRM_ACCUNIDAD u ");
            sbSelect.append("       WHERE RTRIM(p.UACODE) = RTRIM(u.UACODE) ");
            sbSelect.append("       AND p.PRMCODE = c.PRMCODE ");
            sbSelect.append("       AND p.PRMESTADO = 'V' ");
            sbSelect.append("       AND RTRIM(c.CONDVARIAB) = 'lista_desc' ");
            sbSelect.append("       AND u.ACPCODE = ? ) ");
            sbSelect.append(" ORDER BY LISCORR,DLISCODE ");

            if (!StringUtils.hasLength(acpcode) || !acpcode.matches("-?\\d+(\\.\\d+)?"))
                acpcode = "1";

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, Long.parseLong(acpcode.trim()));

            rs = stmtSelect.executeQuery();
            return makeObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select: " + sbSelect, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFListaDet> findByLiscorr(Long liscorr, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (liscorr == null || liscorr <= 0)
                return new ArrayList<>();

            sbSelect.append(" SELECT LISCORR, DLISCODE, DLISNOMB, DLISVALOR, LISVARVALOR ");
            sbSelect.append(" FROM PRM_LISTA_DET ");
            sbSelect.append(" WHERE LISCORR = ? ");
            sbSelect.append(" ORDER BY LISCORR ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, liscorr);

            rs = stmtSelect.executeQuery();
            return makeObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select: " + sbSelect + ", LISCORR :" + liscorr, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFListaDet> makeObjectsFromResultSet(final ResultSet rs) throws SQLException {
        List<SPFListaDet> result = new ArrayList();
        while (rs.next()) {
            String liscorr = rs.getString("LISCORR");
            String dliscode = rs.getString("DLISCODE");
            String dlisnomb = rs.getString("DLISNOMB");
            String lisvarvalor = rs.getString("LISVARVALOR");
            String dlisvalor = rs.getString("DLISVALOR");
            SPFListaDet spfListaDet = new SPFListaDet(liscorr, dliscode, dlisnomb, lisvarvalor, dlisvalor);
            result.add(spfListaDet);
        }
        return result;
    }

}
