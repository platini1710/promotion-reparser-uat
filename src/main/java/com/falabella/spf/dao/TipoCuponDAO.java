package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFTipoCupon;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Component
public class TipoCuponDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(TipoCuponDAO.class);

    @Autowired
    public TipoCuponDAO(Datasource datasource) {
        super(datasource);
    }

    public List<SPFTipoCupon> findActivesByDate(Date date, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (date == null)
                return null;
            java.sql.Date sqlDate = new java.sql.Date(date.getTime());

            sbSelect.append("SELECT TCSCODE,TCSNOMBRE,TCSTIPORT,TCSTIPFIS,TCSORIG,PRMCODUSR,TCSDESDE,TCSHASTA,TCSTEXT,TCSNDIASVIG ");
            sbSelect.append("FROM FUT_TIPO_CUPON ");
            sbSelect.append("WHERE TCSDESDE <= ? AND TCSHASTA >= ?");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setDate(1, sqlDate);
            stmtSelect.setDate(2, sqlDate);

            rs = stmtSelect.executeQuery();
            return makeTipoCuponFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select : " + sbSelect, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }

    }

    public SPFTipoCupon findByTcscode(Long pTcscode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (pTcscode == null || pTcscode <= 0)
                return null;

            sbSelect.append(" SELECT TCSCODE,TCSNOMBRE,TCSTIPORT,TCSTIPFIS,TCSORIG,PRMCODUSR,TCSDESDE,TCSHASTA,TCSTEXT,TCSMAXTRANS, ");
            sbSelect.append("       TCSMAXVECESTR,TCSMAXVECES,TCSNDIASVIG,TCSFUNCION,TCSUNIDNEG,TCSTIPCLIENTE,TCSMONTO,TCSCONVENIO, ");
            sbSelect.append("       TCSTEXTHTML,TCSMAXVECTIPCUP,TCSVECESTIPCUP,TCSVECESCLIENTE ");
            sbSelect.append(" FROM FUT_TIPO_CUPON ");
            sbSelect.append(" WHERE TCSCODE = ? ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, pTcscode);

            rs = stmtSelect.executeQuery();
            List<SPFTipoCupon> result = makeTipoCuponFromResultSet(rs);
            if (CollectionUtils.isEmpty(result))
                return null;
            return result.get(0);
        } catch (SQLException ex) {
            logger.error("select : " + sbSelect + ",  TCSCODE =" + pTcscode, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFTipoCupon> makeTipoCuponFromResultSet(final ResultSet rs) throws SQLException {
        List<SPFTipoCupon> result = new ArrayList();

        while (rs.next()) {
            String tcscode = rs.getString("TCSCODE");
            String tcstiport = rs.getString("TCSTIPORT");
            String tcstipfis = rs.getString("TCSTIPFIS");
            String tcsorig = rs.getString("TCSORIG");
            String prmcodusr = rs.getString("PRMCODUSR");
            String tcstext = rs.getString("TCSTEXT");

            Date tcsdesde = rs.getDate("TCSDESDE");
            Date tcshasta = rs.getDate("TCSHASTA");

            String tcsndiasvig = rs.getString("TCSNDIASVIG");
            if ((tcsndiasvig == null) || (tcsndiasvig.equals("")))
                tcsndiasvig = "0";

            SPFTipoCupon spfTipoCupon = new SPFTipoCupon(tcscode, tcstiport, tcstipfis, tcsorig, prmcodusr,
                    tcsdesde, tcshasta, tcstext,  tcsndiasvig);

            result.add(spfTipoCupon);
        }
        return result;
    }
}
