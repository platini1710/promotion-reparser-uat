package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFListaVal;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Component
public class ListaValDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(ListaValDAO.class);

    @Autowired
    public ListaValDAO(Datasource datasource) {
        super(datasource);
    }

    public List<SPFListaVal> findAllVigenteAndAcpcode(String acpcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        String strSelect = "";

        try {
            strSelect =
                    "SELECT LISCORR, LISNOMBRE, LISVARCODE, LISVARVALOR, LISVARRANGO, LISTIPO, LISVARVALUN, " +
                    "       LISESTADO, USUCODE, LISVARCODE2, LISCARGDESCR, LISFCREA, LISREDONDEAR " +
                    "FROM PRM_LISTA_VAL " +
                    "WHERE CAST(LISCORR AS VARCHAR(50)) IN (" +
                    "       SELECT DISTINCT TRIM(c.CONDVALOR) " +
                    "       FROM PRM_PROMOCION p " +
                    "           INNER JOIN PRM_CONDICION c ON p.PRMCODE = c.PRMCODE " +
                    "           INNER JOIN PRM_ACCUNIDAD u ON TRIM(p.UACODE) = TRIM(u.UACODE) " +
                    "       WHERE u.ACPCODE = ? " +
                    "       AND p.PRMESTADO = 'V' " +
                    "       AND TRIM(c.CONDVARIAB) IN ('lista_desc', 'lista_rango', 'lista_nx', 'lista_nx_desc', " +
                    "                                  'lista_combo', 'lista_2vars', 'lista_combo2Prods', 'lista_desc_vale', 'combo_mul') " +
                    ") " +
                    "ORDER BY LISCORR";

            if (!StringUtils.hasLength(acpcode) || !acpcode.matches("-?\\d+(\\.\\d+)?"))
                acpcode = "1";

            stmtSelect = conn.prepareStatement(strSelect);
            stmtSelect.setLong(1, Long.parseLong(acpcode.trim()));

            rs = stmtSelect.executeQuery();
            return makeObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select: " + strSelect, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFListaVal> findByLiscorr(Long liscorr, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (liscorr == null || liscorr <= 0)
                return new ArrayList<>();

            sbSelect.append(" SELECT LISCORR, LISNOMBRE, LISVARCODE, LISVARVALOR, LISVARRANGO, LISTIPO, LISVARVALUN, LISESTADO, USUCODE, LISVARCODE2, LISCARGDESCR, LISFCREA, LISREDONDEAR ");
            sbSelect.append(" FROM PRM_LISTA_VAL ");
            sbSelect.append(" WHERE LISCORR = ? ");
            sbSelect.append(" ORDER BY LISCORR ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, liscorr);

            rs = stmtSelect.executeQuery();
            return makeObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("seelct: " + sbSelect + ", LISCORR :" + liscorr, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFListaVal> makeObjectsFromResultSet(final ResultSet rs) throws java.sql.SQLException {
        List<SPFListaVal> result = new ArrayList();
        while (rs.next()) {
            String liscorr = rs.getString("LISCORR");
            String lisnombre = rs.getString("LISNOMBRE");
            String lisvarcode = rs.getString("LISVARCODE");
            String lisvarvalor = rs.getString("LISVARVALOR");
            String lisvarrango = rs.getString("LISVARRANGO");
            String listipo = rs.getString("LISTIPO");
            String lisvarvalun = rs.getString("LISVARVALUN");
            String lisestado = rs.getString("LISESTADO");
            String usucode = rs.getString("USUCODE");
            String lisvarcode2 = rs.getString("LISVARCODE2");
            String liscargdescr = rs.getString("LISCARGDESCR");
            String lisredondear = rs.getString("LISREDONDEAR");
            SPFListaVal spfListaVal = new SPFListaVal(liscorr, lisnombre, lisvarcode, lisvarvalor, lisvarrango, listipo,
                    lisvarvalun, lisestado, usucode, lisvarcode2, liscargdescr, lisredondear);
            result.add(spfListaVal);
        }
        return result;
    }
}
