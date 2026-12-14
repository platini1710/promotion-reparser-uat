package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFDiscoutList;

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
public class DiscountListDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(DiscountListDAO.class);

    @Autowired
    public DiscountListDAO(Datasource datasource) {
        super(datasource);
    }

    public void createDiscoutList(SPFDiscoutList spfDiscoutList, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtInsert = null;
        StringBuffer sbInsert = new StringBuffer();

        Long pListCorr = null;

        if (spfDiscoutList.getListCorr() == null) {
          pListCorr = getNextSequenceValue("SEQ_LISTA_VAL", seller);
        } else {
            pListCorr = Long.parseLong(spfDiscoutList.getListCorr());
        }

        try {
            sbInsert.append("INSERT INTO PRM_LISTA_VAL");
            sbInsert.append("(LISCORR,LISESTADO,LISTIPO,LISVARCODE,LISVARVALOR,LISVARVALUN,LISNOMBRE)");
            sbInsert.append(" VALUES(?, ?, ?, ?, ?, ?, ?)");

            stmtInsert = conn.prepareStatement(sbInsert.toString());

            stmtInsert.setLong(1, pListCorr);
            stmtInsert.setString(2, spfDiscoutList.getListEstado());
            stmtInsert.setString(3, spfDiscoutList.getListTipo());
            stmtInsert.setString(4, spfDiscoutList.getListVarCod());
            stmtInsert.setString(5, spfDiscoutList.getListVarValOr());
            stmtInsert.setString(6, spfDiscoutList.getListVarValun());
            stmtInsert.setString(7, spfDiscoutList.getJarvisId());


            int rows = stmtInsert.executeUpdate();
            if (rows != 1) {
                logger.error("Discount list insertion failed, rows: " + rows);
                throw new Exception("Discount list insertion failed, rows: " + rows);
            }
            spfDiscoutList.setListCorr(String.valueOf(pListCorr));
        } catch (Exception ex) {
            logger.error("Discount list insertion failed");
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtInsert);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public void deleteDiscountList(String pListCorr, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtDelete = null;
        StringBuffer sbDelete = new StringBuffer();
        try {
            sbDelete.append("DELETE FROM PRM_LISTA_VAL  WHERE LISCORR = ?");

            stmtDelete = conn.prepareStatement(sbDelete.toString());

            stmtDelete.setLong(1, Long.parseLong(pListCorr));
            stmtDelete.executeUpdate();
        } catch (Exception ex) {
            logger.error("Could not execute the discount list delete" + sbDelete, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtDelete);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public Boolean hasDlCode(String listCorr, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        try {
            stmtSelect = conn.prepareStatement("SELECT LISCORR FROM PRM_LISTA_VAL WHERE LISCORR = ?");
            stmtSelect.setLong(1, Long.parseLong(listCorr));
            rs = stmtSelect.executeQuery();
            List<String> result = new ArrayList<String>();
            while (rs.next()) {
                String prmcode = rs.getString("LISCORR");
                result.add(prmcode);
            }
            return result.size() > 0;
        } catch (Exception ex) {
            logger.error(ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }
}
