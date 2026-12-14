package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFCampania;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


@Component
public class CampaniaDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(CampaniaDAO.class);

    @Autowired
    public CampaniaDAO(Datasource datasource) {
        super(datasource);
    }

    public SPFCampania findByNombre(String pValor, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append("SELECT CAMPCODE, CAMPNOMB, CAMPDESC, CAMPTIPO, CAMPFDESDE, CAMPFHASTA, UACODE, CAMPPADRE, CAMPTIPDUR ");
            sbSelect.append("FROM PRM_CAMPANIA ");
            sbSelect.append("WHERE CAMPCODE = ?");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, pValor);
            rs = stmtSelect.executeQuery();

            List<SPFCampania> list = makeCondicionAccionObjectsFromResultSet(rs);
            if (!CollectionUtils.isEmpty(list))
                return list.get(0);

            return null;
        } catch (Exception ex) {
            logger.error("Select no ejecutado : " + sbSelect + " ,CAMPNOMB =" + pValor);
            throw new Exception(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public SPFCampania createCampania(SPFCampania spfCampania, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtInsert = null;
        StringBuffer sbInsert = new StringBuffer();

        try {
            Long campcode = getNextSequenceValue("seq_campania", seller);

            sbInsert.append("INSERT INTO PRM_CAMPANIA");
            sbInsert.append(" (CAMPCODE, CAMPNOMB, CAMPDESC, CAMPTIPO, CAMPFDESDE, CAMPFHASTA, UACODE, CAMPESTADO, CAMPPADRE, CAMPTIPDUR  ) ");
            sbInsert.append(" VALUES (?, ?, ?, ?, NULL, NULL, 'tienda', 'V', NULL, 'P') ");

            stmtInsert = conn.prepareStatement(sbInsert.toString());

            stmtInsert.setLong(1, campcode);
            stmtInsert.setString(2, spfCampania.getCampnomb());
            stmtInsert.setString(3, spfCampania.getCampdesc());
            stmtInsert.setString(4, spfCampania.getCamptipo());

            int rows = stmtInsert.executeUpdate();
            if (rows != 1) {
                logger.error("Insert no ejecutado : " + sbInsert +
                        " ,CAMPCODE =" + campcode +
                        " ,CAMPNOMB =" + spfCampania.getCampnomb() +
                        " ,CAMPDESC =" + spfCampania.getCampdesc() +
                        " ,CAMPTIPO =" + spfCampania.getCamptipo() +
                        ",Resultado = " + rows);
                throw new Exception();
            }

            spfCampania.setCampcode(String.valueOf(campcode));
            return spfCampania;
        } catch (Exception e) {
            logger.error("Insert no ejecutado : " + sbInsert +
                    " ,CAMPNOMB =" + spfCampania.getCampnomb() +
                    " ,CAMPDESC =" + spfCampania.getCampdesc() +
                    " ,CAMPTIPO =" + spfCampania.getCamptipo() +
                    ",Resultado = ", e);
            throw new Exception(e);
        } finally {
            DatasourceUtils.closeStatement(stmtInsert);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }


    public List<SPFCampania> makeCondicionAccionObjectsFromResultSet(final ResultSet rs) throws java.sql.SQLException {
        List<SPFCampania> result = new ArrayList();
        while (rs.next()) {
            String campcode = rs.getString("CAMPCODE");
            String campnomb = rs.getString("CAMPNOMB");
            String campdesc = rs.getString("CAMPDESC");
            String camptipo = rs.getString("CAMPTIPO");
            Date campfdesde = rs.getDate("CAMPFDESDE");
            Date campfhasta = rs.getDate("CAMPFHASTA");
            String uacode = rs.getString("UACODE");
            String camppadre = rs.getString("CAMPPADRE");
            String camptipdur = rs.getString("CAMPTIPDUR");
            SPFCampania spfCampania = new SPFCampania(campcode, campnomb, campdesc, camptipo, campfdesde, campfhasta, uacode, camppadre, camptipdur);
            result.add(spfCampania);
        }
        return result;
    }

}
