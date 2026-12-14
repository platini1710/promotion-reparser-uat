package com.falabella.spf.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFDiscountListMap;

@Component
public class DiscoutListMapDAO extends SpfDao {
    
    private final static Logger logger = LogManager.getLogger(DiscountListDAO.class);

    @Autowired
    public DiscoutListMapDAO(Datasource datasource) {
        super(datasource);
    }

    public void createDiscoutListMap(SPFDiscountListMap spfDiscoutListMap, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtInsert = null;
        StringBuffer sbInsert = new StringBuffer();
        
        try {
            sbInsert.append("INSERT INTO PRM_LISTA_DET");
            sbInsert.append("(LISCORR,DLISCODE,DLISVALOR)");
            sbInsert.append(" VALUES(?, ?, ?)");

            stmtInsert = conn.prepareStatement(sbInsert.toString());

            stmtInsert.setLong(1, Long.parseLong(spfDiscoutListMap.getListCorr()));
            stmtInsert.setString(2, spfDiscoutListMap.getDlistCod());
            stmtInsert.setString(3, spfDiscoutListMap.getDlistVal());

            int rows = stmtInsert.executeUpdate();
            if (rows != 1) {
                logger.error("Discount list map insertion failed, rows: " + rows);
                throw new Exception("Discount list map insertion failed, rows: " + rows);
            }

        } catch (Exception ex) {
            logger.error("Discount list map insertion failed");
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtInsert);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public void deleteDiscountListMap(String pListCorr, String dlistCod, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtDelete = null;
        StringBuffer sbDelete = new StringBuffer();
        try {
            sbDelete.append("DELETE FROM PRM_LISTA_DET  WHERE LISCORR = ? AND DLISCODE = ?");

            stmtDelete = conn.prepareStatement(sbDelete.toString());

            stmtDelete.setLong(1, Long.parseLong(pListCorr));
            stmtDelete.setString(2, dlistCod);
            stmtDelete.executeUpdate();
        } catch (Exception ex) {
            logger.error("Could not execute the discount list map delete" + sbDelete, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtDelete);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    
}
