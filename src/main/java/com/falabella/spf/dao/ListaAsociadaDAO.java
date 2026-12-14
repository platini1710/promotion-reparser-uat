package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFListCond;
import com.falabella.spf.model.SPFListaAsociada;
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
import java.util.Iterator;
import java.util.List;

@Component
public class ListaAsociadaDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(ListaAsociadaDAO.class);

    @Autowired
    public ListaAsociadaDAO(Datasource datasource) {
        super(datasource);
    }

    public void createValidacionListaAsociada(SPFListaAsociada spfListaAsociada, String seller) throws Exception {
        Connection conn = getConnection(seller);
        conn.setAutoCommit(false);
        try {
            Iterator itCod = spfListaAsociada.getCodigos().iterator();
            while (itCod.hasNext()) {
                String codigo = itCod.next().toString();
                String descripcion = "";
                createValidacionListaAsociadaBean(conn, spfListaAsociada.getPrmcode(), spfListaAsociada.getRegcorr(),
                        spfListaAsociada.getCondcorr(), codigo, descripcion);
            }
            conn.commit();
        } catch (Exception ex) {
            logger.error(ex.getMessage());
            conn.rollback();
            throw ex;
        } finally {
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public void createValidacionListaAsociadaBean(Connection conn, String pPrmcode, String pRegcorr, String pCondcorr, String pPliscode, String pPlisdesc) throws Exception {
        // Si PLISCODE es NULL, obtener uno de la secuencia
        if (pPliscode == null || pPliscode.trim().isEmpty()) {
            try {
                Long pListcorrSeq = getNextSequenceValue("SEQ_LISTA_VAL", "faco");  // ← Obtener automáticamente
                pPliscode = String.valueOf(pListcorrSeq);
                logger.info("Generated PLISCODE from sequence: {}", pPliscode);
            } catch (Exception ex) {
                logger.warn("Could not generate PLISCODE, skipping insert", ex);
                return;
            }
        }

        ResultSet rs = null;
        PreparedStatement stmtInsert = null;
        StringBuffer sbInsert = new StringBuffer();
        try {
            sbInsert.append("INSERT INTO PRM_LISTCOND");
            sbInsert.append(" (PRMCODE  ,REGCORR  ,CONDCORR ,PLISCODE ,PLISDESC )");
            sbInsert.append(" VALUES (?,?,?,?,?) ");

            stmtInsert = conn.prepareStatement(sbInsert.toString());

            stmtInsert.setLong(1, Long.parseLong(pPrmcode));
            stmtInsert.setLong(2, Long.parseLong(pRegcorr));
            stmtInsert.setLong(3, Long.parseLong(pCondcorr));
            stmtInsert.setString(4, pPliscode);
            stmtInsert.setString(5, pPlisdesc);

            stmtInsert.executeUpdate();
        } catch (Exception ex) {
            logger.error("No pudo ejecutar el insert de la regla" + sbInsert, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtInsert);
            DatasourceUtils.closeResultSet(rs);
        }
    }

    public void deleteValidacionListaAsociadaBean(String pPrmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtDelete = null;
        StringBuffer sbDelete = new StringBuffer();
        try {
            sbDelete.append("DELETE FROM PRM_LISTCOND  WHERE PRMCODE = ?");

            stmtDelete = conn.prepareStatement(sbDelete.toString());

            stmtDelete.setLong(1, Long.parseLong(pPrmcode));
            stmtDelete.executeUpdate();
        } catch (Exception ex) {
            logger.error("No pudo ejecutar el delete de la lista" + sbDelete, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtDelete);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFListCond> findByEstadoAndAcpcode(String pEstado, String acpcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append(" SELECT PRM_LISTCOND.PRMCODE PRMCODE ,REGCORR  ,CONDCORR ,PLISCODE ,PLISDESC ");
            sbSelect.append(" FROM PRM_LISTCOND, PRM_PROMOCION, PRM_ACCUNIDAD ");
            sbSelect.append(" WHERE PRM_LISTCOND.PRMCODE = PRM_PROMOCION.PRMCODE ");
            sbSelect.append(" AND RTRIM(PRM_PROMOCION.UACODE)  = RTRIM(PRM_ACCUNIDAD.UACODE) ");
            sbSelect.append(" AND PRM_PROMOCION.PRMESTADO = ? ");
            sbSelect.append(" AND PRM_ACCUNIDAD.ACPCODE = ? ");
            sbSelect.append(" ORDER BY PRMCODE ASC,REGCORR ASC,CONDCORR ASC, PLISCODE ASC ");

            if (!StringUtils.hasLength(acpcode) || !acpcode.matches("-?\\d+(\\.\\d+)?"))
                acpcode = "1";
            if (!StringUtils.hasLength(pEstado))
                pEstado = "V";

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, pEstado);
            stmtSelect.setLong(2, Long.parseLong(acpcode));

            rs = stmtSelect.executeQuery();
            List<SPFListCond> result = makeListCondObjectsFromResultSet(rs);
            return result;
        } catch (Exception ex) {
            logger.error("select : " + sbSelect, ex.getMessage());
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFListCond> findByPrmcode(Long prmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (prmcode == null || prmcode <= 0)
                return new ArrayList<>();

            sbSelect.append(" SELECT PRMCODE  ,REGCORR  ,CONDCORR ,PLISCODE ,PLISDESC ");
            sbSelect.append(" FROM PRM_LISTCOND ");
            sbSelect.append(" WHERE PRMCODE = ? ");
            sbSelect.append(" ORDER BY REGCORR ASC, CONDCORR ASC");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, prmcode);
            rs = stmtSelect.executeQuery();
            return makeListCondObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select: " + stmtSelect);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFListCond> makeListCondObjectsFromResultSet(final ResultSet rs) throws java.sql.SQLException {
        List<SPFListCond> result = new java.util.ArrayList();

        while (rs.next()) {
            String prmcode = rs.getString("PRMCODE");
            String regcorr = rs.getString("REGCORR");
            String condcorr = rs.getString("CONDCORR");
            String pliscode = rs.getString("PLISCODE");
            String plisdesc = rs.getString("PLISDESC");

            SPFListCond spfListCond = new SPFListCond(prmcode, regcorr, condcorr, pliscode, plisdesc);
            result.add(spfListCond);
        }

        return result;
    }
}
