package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFHorario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class HorarioDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(HorarioDAO.class);

    @Autowired
    public HorarioDAO(Datasource datasource) {
        super(datasource);
    }

    public SPFHorario createHorario(SPFHorario spfHorario, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtInsert = null;
        try {
            StringBuffer sbInsert = new StringBuffer();
            String pDhorcorr = getUniqueIdHorario(spfHorario.getPrmcode(), seller);

            Timestamp dateDhordesde1 = new Timestamp(spfHorario.getDhordesde().getTime());
            Timestamp dateDhorhasta1 = new Timestamp(spfHorario.getDhorhasta().getTime());

            sbInsert.append("INSERT INTO PRM_HORARIO ");
            sbInsert.append("(PRMCODE, DHORCORR, DHORTIPO, DHORPER, DHORDIA, DHORDESDE, DHORHASTA) ");
            sbInsert.append("VALUES (?,?,?,?,?,?,?)");

            stmtInsert = conn.prepareStatement(sbInsert.toString());

            DatasourceUtils.setLong(stmtInsert, 1, spfHorario.getPrmcode());
            DatasourceUtils.setLong(stmtInsert, 2, pDhorcorr);
            stmtInsert.setString(3, spfHorario.getDhortipo());
            stmtInsert.setString(4, spfHorario.getDhorper());
            DatasourceUtils.setLong(stmtInsert, 5, spfHorario.getDhordia());
            stmtInsert.setTimestamp(6, dateDhordesde1);
            stmtInsert.setTimestamp(7, dateDhorhasta1);

            stmtInsert.executeUpdate();
            return spfHorario;
        } catch (Exception ex) {
            logger.error("No pudo ejecutar el insert de la regla" + ex.getMessage());
            logger.error("Insert no ejecutado : " + stmtInsert);
            throw new Exception(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtInsert);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    private String getUniqueIdHorario(String pPrmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        StringBuffer sbSelect = new StringBuffer();
        sbSelect.append("SELECT max(DHORCORR)+1 FROM PRM_HORARIO WHERE PRMCODE = ?");
        try {
            stmtSelect = conn.prepareStatement(sbSelect.toString());
            DatasourceUtils.setLong(stmtSelect, 1, pPrmcode);
            rs = stmtSelect.executeQuery();
            rs.next();
            return rs.getString(1) == null ? "1" : rs.getString(1);
        } catch (Exception ex) {
            logger.error("Error ejecutando Select =" + sbSelect + ", PRMCODE :" + pPrmcode, ex);
            return "1";
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public void deleteHorario(String pPrmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtDelete = null;
        StringBuffer sbDelete = new StringBuffer("DELETE FROM PRM_HORARIO WHERE PRMCODE = ?");
        try {
            stmtDelete = conn.prepareStatement(sbDelete.toString());
            stmtDelete.setLong(1, Long.parseLong(pPrmcode));
            stmtDelete.executeUpdate();
        } catch (Exception ex) {
            logger.error("No pudo ejecutar el delete del horario" + sbDelete, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtDelete);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFHorario> findByPrmcodeList(List<String> pPrmcodeList,String seller) throws Exception {
        if (pPrmcodeList == null || pPrmcodeList.isEmpty())
            return new ArrayList<>();

        // Validar y filtrar solo los que son numéricos
        List<String> codesValidos = pPrmcodeList.stream()
                .filter(StringUtils::hasLength)
                .filter(c -> c.matches("-?\\d+(\\.\\d+)?"))
                .collect(Collectors.toList());

        if (codesValidos.isEmpty())
            return new ArrayList<>();

        // Partir la lista en lotes de 100
        List<SPFHorario> resultado = new ArrayList<>();
        int tamanioLote = 100;

        for (int i = 0; i < codesValidos.size(); i += tamanioLote) {
            List<String> lote = codesValidos.subList(i, Math.min(i + tamanioLote, codesValidos.size()));
            resultado.addAll(findByPrmcodeLote(lote,seller));
        }

        return resultado;
    }

    private List<SPFHorario> findByPrmcodeLote(List<String> lote,String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();
        try {
            // Genera los placeholders: (?, ?, ?, ...)
            String placeholders = lote.stream()
                    .map(c -> "?")
                    .collect(Collectors.joining(", "));

            sbSelect.append(" SELECT PRMCODE, DHORCORR, DHORTIPO, DHORPER, DHORDIA, DHORDESDE, DHORHASTA ");
            sbSelect.append(" FROM PRM_HORARIO ");
            sbSelect.append(" WHERE PRMCODE IN (").append(placeholders).append(") ");
            sbSelect.append(" ORDER BY DHORDIA ASC, DHORDESDE DESC, DHORHASTA DESC, DHORCORR DESC");

            stmtSelect = conn.prepareStatement(sbSelect.toString());

            // Setear cada valor en su placeholder
            for (int i = 0; i < lote.size(); i++) {
                stmtSelect.setLong(i + 1, Long.parseLong(lote.get(i)));
            }

            rs = stmtSelect.executeQuery();
            return makeCondicionAccionObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select =" + sbSelect + ", lote: " + lote, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFHorario> findByPrmcode(Long prmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (prmcode == null || prmcode <= 0)
                return new ArrayList<>();

            sbSelect.append(" SELECT PRMCODE, DHORCORR, DHORTIPO, DHORPER, DHORDIA, DHORDESDE, DHORHASTA ");
            sbSelect.append(" FROM PRM_HORARIO ");
            sbSelect.append(" WHERE PRMCODE = ? ");
            sbSelect.append(" ORDER BY DHORDIA ASC,DHORDESDE DESC,DHORHASTA DESC,DHORCORR DESC");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, prmcode);

            rs = stmtSelect.executeQuery();
            List<SPFHorario> result = makeCondicionAccionObjectsFromResultSet(rs);
            return result;
        } catch (Exception ex) {
            logger.error("select =" + sbSelect + ", PRMCODE :" + prmcode, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public static List<SPFHorario> makeCondicionAccionObjectsFromResultSet(final ResultSet rs) throws Exception {
        List<SPFHorario> result = new ArrayList();
        while (rs.next()) {
            String prmcode = rs.getString("PRMCODE");
            String dhorcorr = rs.getString("DHORCORR");
            String dhortipo = rs.getString("DHORTIPO");
            String dhorper = rs.getString("DHORPER");
            String dhordia = rs.getString("DHORDIA");
            Time dhordesde = rs.getTime("DHORDESDE");
            Time dhorhasta = rs.getTime("DHORHASTA");

            SPFHorario spfHorario = new SPFHorario(prmcode, dhorcorr, dhortipo, dhorper, dhordia, dhordesde, dhorhasta);
            result.add(spfHorario);
        }
        return result;
    }
}
