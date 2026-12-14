package com.falabella.spf.dao;

import com.falabella.spf.JarvisToSpfProcessor;
import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFPromocion;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.sql.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import static com.falabella.spf.constants.Constants.FACL;
import static com.falabella.spf.constants.Constants.TOPE;
import static com.falabella.spf.constants.Constants.FACO;

@Component
public class PromocionDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(PromocionDAO.class);

    @Autowired
    private AuditoriaDAO auditoriaDAO;

    @Autowired
    public PromocionDAO(Datasource datasource) {
        super(datasource);
    }

    public void createPromocion(SPFPromocion spfPromocion) throws Exception {
        final String seller = spfPromocion.getSellerAlias();
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtInsert = null;
        StringBuffer sbInsert = new StringBuffer();
        Date cDate = new Date();
        DateFormat myDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        String fechaActual = myDateFormat.format(cDate);
        java.sql.Date cSqlDate = new java.sql.Date(cDate.getTime());
        Long pPrmcode = null;
        Long pPrmcodusr = null;
        //
        if ((spfPromocion.getJarvisPanguiCode() == null) && (spfPromocion.getJarvisPanguiUserCode() == null)) {
            pPrmcode = getNextSequenceValue("seq_promocion", seller);
            pPrmcodusr = getNextSequenceValue("seq_promocion_usr", seller);
        } else {
            pPrmcode = Long.parseLong(spfPromocion.getJarvisPanguiCode());
            pPrmcodusr = Long.parseLong(spfPromocion.getJarvisPanguiUserCode());
        }
        //
        try {
            sbInsert.append("INSERT INTO PRM_PROMOCION");
            sbInsert.append("(PRMCODE,CAMPCODE,CTLCODE,TPRMCODE,PRMNOMB,PRMFDESDE,PRMFHASTA,PRMTIPDESC,PRMTIPORIG,PRMACUM");
            sbInsert.append(",PRMPRIOR,PRMREPITE,PRMTIPEJEC,PRMEVALOBJ,PRMESTADO,PRMDESCRIP,PRMOBJETIVO,USUCODE,PRMFECHACREA");
            sbInsert.append(",PRMFECHAMOD,PRMCODUSR,PRMAREA,UACODE,PRMTIPDUR,PRMFECGEN,PRMREDOND,PRMOPCONBEN,PRMUSUMOD");
            sbInsert.append(",PRMPREAFEC,PRMSIMULA)");
            sbInsert.append(" VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");

            stmtInsert = conn.prepareStatement(sbInsert.toString());

            stmtInsert.setLong(1, pPrmcode);
            DatasourceUtils.setLong(stmtInsert, 2, spfPromocion.getCampcode());
            DatasourceUtils.setLong(stmtInsert, 3, spfPromocion.getCtlcode());    // catalogo
            stmtInsert.setString(4, spfPromocion.getTprmcode());
            stmtInsert.setString(5, spfPromocion.getPrmnomb());

            if (spfPromocion.getPrmfdesde() != null) {
                if (spfPromocion.getSellerAlias().equalsIgnoreCase(TOPE)
                        || spfPromocion.getSellerAlias().equalsIgnoreCase(FACL)
                        || spfPromocion.getSellerAlias().equalsIgnoreCase(FACO)) {
                    Date startDate = spfPromocion.getPrmfdesde();
                    Calendar startDateCalendar = Calendar.getInstance();
                    startDateCalendar.setTime(startDate);
                    startDateCalendar.add(Calendar.MINUTE, -300);
                    int startDateYear = startDateCalendar.getTime().getYear();
                    int startDateMonth = startDateCalendar.getTime().getMonth();
                    int startDateDay = startDateCalendar.getTime().getDate();
                    stmtInsert.setDate(6, new java.sql.Date(startDateYear, startDateMonth, startDateDay));
                } else {
                    stmtInsert.setDate(6, new java.sql.Date(spfPromocion.getPrmfdesde().getTime()));
                }

            } else {
                stmtInsert.setDate(6, null);
            }

            if (spfPromocion.getPrmfhasta() != null) {
                if (spfPromocion.getSellerAlias().equalsIgnoreCase(TOPE)
                    || spfPromocion.getSellerAlias().equalsIgnoreCase(FACL)) {
                    Date endDate = spfPromocion.getPrmfhasta();
                    Calendar endDateCalendar = Calendar.getInstance();
                    endDateCalendar.setTime(endDate);
                    endDateCalendar.add(Calendar.MINUTE, -300);
                    int endDateYear = endDateCalendar.getTime().getYear();
                    int endDateMonth = endDateCalendar.getTime().getMonth();
                    int endDateDay = endDateCalendar.getTime().getDate();
                    stmtInsert.setDate(7, new java.sql.Date(endDateYear, endDateMonth, endDateDay));
                } else {
                    stmtInsert.setDate(7, new java.sql.Date(spfPromocion.getPrmfhasta().getTime()));
                }
            } else {
                stmtInsert.setDate(7, null);
            }

            stmtInsert.setString(8, spfPromocion.getPrmtipdesc());
            stmtInsert.setString(9, spfPromocion.getPrmtiporig());          // origen
            stmtInsert.setString(10, spfPromocion.getPrmacum());
            stmtInsert.setLong(11, spfPromocion.getPrmprior());
            DatasourceUtils.setLong(stmtInsert, 12, spfPromocion.getPrmrepite());
            stmtInsert.setString(13, spfPromocion.getPrmtipejec());
            stmtInsert.setString(14, spfPromocion.getPrmevalobj());         // eval objeto
            stmtInsert.setString(15, spfPromocion.getPrmestado());
            stmtInsert.setString(16, spfPromocion.getPrmdescrip());
            stmtInsert.setString(17, spfPromocion.getPrmobjetivo());
            stmtInsert.setString(18, spfPromocion.getUsucode());
            stmtInsert.setDate(19, cSqlDate);
            stmtInsert.setDate(20, cSqlDate);
            stmtInsert.setLong(21, pPrmcodusr);
            stmtInsert.setString(22, spfPromocion.getPrmarea());            // area tematica
            stmtInsert.setString(23, spfPromocion.getUacode());
            stmtInsert.setString(24, spfPromocion.getPrmtipdur());
            stmtInsert.setDate(25, cSqlDate);
            DatasourceUtils.setLong(stmtInsert, 26, spfPromocion.getPrmredond());
            stmtInsert.setString(27, spfPromocion.getPrmopconben());
            stmtInsert.setString(28, spfPromocion.getPrmusumod());
            DatasourceUtils.setLong(stmtInsert, 29, spfPromocion.getPrmpreafec());   // precio afecto
            stmtInsert.setString(30, spfPromocion.getPrmsimula());

            int rows = stmtInsert.executeUpdate();
            if (rows != 1) {
                logger.error("Insert no ejecutado : " + sbInsert + " ,PRMCODE =" + pPrmcode + " ,CAMPCODE =" + spfPromocion.getCampcode()
                        + " ,CTLCODE =" + spfPromocion.getCtlcode() + " ,TPRMCODE =" + spfPromocion.getTprmcode() + " ,PRMNOMB =" + spfPromocion.getPrmnomb() + " ,PRMFDESDE ="
                        + spfPromocion.getPrmfdesde() + " ,PRMFHASTA =" + spfPromocion.getPrmfhasta() + " ,PRMTIPDESC =" + spfPromocion.getPrmtipdesc() + " ,PRMTIPORIG ="
                        + spfPromocion.getPrmtiporig() + " ,PRMACUM =" + spfPromocion.getPrmacum() + " ,PRMPRIOR =" + spfPromocion.getPrmprior() + " ,PRMREPITE =" + spfPromocion.getPrmrepite()
                        + " ,PRMTIPEJEC =" + spfPromocion.getPrmtipejec() + " ,PRMEVALOBJ =" + spfPromocion.getPrmevalobj() + " ,PRMESTADO =" + spfPromocion.getPrmestado()
                        + " ,PRMDESCRIP =" + spfPromocion.getPrmdescrip() + " ,PRMOBJETIVO =" + spfPromocion.getPrmobjetivo() + " ,UACODE =" + spfPromocion.getUacode()
                        + " ,PRMTIPDUR =" + spfPromocion.getPrmtipdur() + " ,PRMREDOND =" + spfPromocion.getPrmredond() + " ,PRMOPCONBEN =" + spfPromocion.getPrmopconben()
                        + " ,PRMUSUMOD =" + spfPromocion.getPrmusumod() + " ,PRMPREAFEC=" + spfPromocion.getPrmpreafec() + " ,PRMSIMULA=" + spfPromocion.getPrmsimula()
                        + ",Resultado = " + rows);
                if (JarvisToSpfProcessor.spfParametrosMap.get(seller).ACTIVA_AUDITORIA_PROM) {
                    auditoriaDAO.createAuditoria(spfPromocion.getUsucode(), fechaActual, "2", "1", "PRM_PROMOCION",
                            "Se modifico la promocion: " + pPrmcode, seller);
                }

                throw new Exception("executeUpdate return value: " + rows);
            }
            if (JarvisToSpfProcessor.spfParametrosMap.get(seller).ACTIVA_AUDITORIA_PROM) {
                auditoriaDAO.createAuditoria(spfPromocion.getUsucode(), fechaActual, "1", "0", "PRM_PROMOCION",
                        "Se modifico la promocion: " + pPrmcode, seller);
            }
            spfPromocion.setPrmcode(String.valueOf(pPrmcode));
            spfPromocion.setPrmcodusr(String.valueOf(pPrmcodusr));
            spfPromocion.setPrmfdesde(cDate);
            spfPromocion.setPrmfhasta(cDate);
        } catch (Exception ex) {
            logger.error("Insert no ejecutado : " + sbInsert + " ,PRMCODE =" + pPrmcode + " ,CAMPCODE =" + spfPromocion.getCampcode()
                    + " ,CTLCODE =" + spfPromocion.getCtlcode() + " ,TPRMCODE =" + spfPromocion.getTprmcode() + " ,PRMNOMB =" + spfPromocion.getPrmnomb() + " ,PRMFDESDE ="
                    + spfPromocion.getPrmfdesde() + " ,PRMFHASTA =" + spfPromocion.getPrmfhasta() + " ,PRMTIPDESC =" + spfPromocion.getPrmtipdesc() + " ,PRMTIPORIG ="
                    + spfPromocion.getPrmtiporig() + " ,PRMACUM =" + spfPromocion.getPrmacum() + " ,PRMPRIOR =" + spfPromocion.getPrmprior() + " ,PRMREPITE =" + spfPromocion.getPrmrepite()
                    + " ,PRMTIPEJEC =" + spfPromocion.getPrmtipejec() + " ,PRMEVALOBJ =" + spfPromocion.getPrmevalobj() + " ,PRMESTADO =" + spfPromocion.getPrmestado()
                    + " ,PRMDESCRIP =" + spfPromocion.getPrmdescrip() + " ,PRMOBJETIVO =" + spfPromocion.getPrmobjetivo() + " ,UACODE =" + spfPromocion.getUacode()
                    + " ,PRMTIPDUR =" + spfPromocion.getPrmtipdur() + " ,PRMREDOND =" + spfPromocion.getPrmredond() + " ,PRMOPCONBEN =" + spfPromocion.getPrmopconben()
                    + " ,PRMUSUMOD =" + spfPromocion.getPrmusumod() + " ,PRMPREAFEC=" + spfPromocion.getPrmpreafec() + " ,PRMSIMULA=" + spfPromocion.getPrmsimula());

            if (JarvisToSpfProcessor.spfParametrosMap.get(seller).ACTIVA_AUDITORIA_PROM) {
                auditoriaDAO.createAuditoria(spfPromocion.getUsucode(), fechaActual, "1", "1", "PRM_PROMOCION",
                        "Se modifico la promocion: " + pPrmcode, seller);
            }
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtInsert);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFPromocion> getListToSendStores(String acpcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        String select = "";

        try {
            select = "SELECT PRMCODE,CAMPCODE,CTLCODE,TPRMCODE,PRMNOMB,PRMFDESDE,PRMFHASTA,PRMTIPDESC,PRMTIPORIG,PRMACUM,PRMPRIOR,PRMREPITE,PRMTIPEJEC,PRMEVALOBJ,PRMESTADO,PRMDESCRIP,PRMOBJETIVO,USUCODE,PRMFECHACREA,PRMFECHAMOD,PRMCODUSR,PRMAREA,PRM_PROMOCION.UACODE,PRM_PROMOCION.PRMTIPDUR,PRMFECGEN,PRMREDOND,PRMOPCONBEN,PRMMOTIVHIS,PRMUSUMOD,PRMPREAFEC, PRMSIMULA " +
                    "FROM PRM_PROMOCION, PRM_ACCUNIDAD " +
                    "WHERE RTRIM(PRM_PROMOCION.UACODE) = RTRIM(PRM_ACCUNIDAD.UACODE) " +
                    "AND PRM_ACCUNIDAD.ACPCODE = ? " +
                    "AND PRM_PROMOCION.PRMESTADO = 'V' " +
                    "ORDER BY PRMACUM DESC,PRMPRIOR ASC,PRMCODE ASC";

            // TODO Obtener order by desde parámetros
//            sbSelect.append(Parametros.orderByPromociones);

            if (!StringUtils.hasLength(acpcode) || !acpcode.matches("-?\\d+(\\.\\d+)?"))
                acpcode = "1";

            stmtSelect = conn.prepareStatement(select);
            stmtSelect.setLong(1, Long.parseLong(acpcode.trim()));
            rs = stmtSelect.executeQuery();

            List<SPFPromocion> result = makePromocionObjectsFromResultSet(rs);
            return result;
        } catch (SQLException ex) {
            logger.error("select : " + select, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public SPFPromocion findByPrmcode(Long prmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (prmcode == null || prmcode <= 0)
                return null;

            sbSelect.append(" SELECT PRMCODE,CAMPCODE,CTLCODE,TPRMCODE,PRMNOMB,PRMFDESDE,PRMFHASTA,PRMTIPDESC,PRMTIPORIG, ");
            sbSelect.append("       PRMACUM,PRMPRIOR,PRMREPITE,PRMTIPEJEC,PRMEVALOBJ,PRMESTADO,PRMDESCRIP,PRMOBJETIVO,USUCODE, ");
            sbSelect.append("       PRMFECHACREA,PRMFECHAMOD,PRMCODUSR,PRMAREA,UACODE,PRMTIPDUR,PRMFECGEN,PRMREDOND, ");
            sbSelect.append("       PRMOPCONBEN,PRMMOTIVHIS,PRMUSUMOD,PRMPREAFEC,PRMSIMULA ");
            sbSelect.append(" FROM PRM_PROMOCION ");
            sbSelect.append(" WHERE PRMCODE = ? ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, prmcode);

            rs = stmtSelect.executeQuery();
            List<SPFPromocion> spfPromocions = makePromocionObjectsFromResultSet(rs);
            if (CollectionUtils.isEmpty(spfPromocions))
                return null;
            return spfPromocions.get(0);
        } catch (Exception ex) {
            logger.error("Sselect : " + sbSelect + " ,PRMCODE =" + prmcode, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public void deletePromocion(String pPrmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtDelete = null;
        StringBuffer sbDelete = new StringBuffer();
        try {
            sbDelete.append("DELETE FROM PRM_PROMOCION  WHERE PRMCODE = ?");

            stmtDelete = conn.prepareStatement(sbDelete.toString());

            stmtDelete.setLong(1, Long.parseLong(pPrmcode));
            stmtDelete.executeUpdate();
        } catch (Exception ex) {
            logger.error("No pudo ejecutar el delete de la promocion" + sbDelete, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtDelete);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<String> getAllPromoCodes(String PRMCODUSR, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        try {
            stmtSelect = conn.prepareStatement("SELECT PRMCODE FROM PRM_PROMOCION WHERE PRMCODUSR = ?");
            stmtSelect.setString(1, PRMCODUSR);
            rs = stmtSelect.executeQuery();
            List<String> result = new ArrayList<String>();
            while (rs.next()) {
                String prmcode = rs.getString("PRMCODE");
                result.add(prmcode);
            }
            return result;
        } catch (Exception ex) {
            logger.error(ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }
    public void disablePromotion(String panguiCode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtUpdate = null;
        try {
            stmtUpdate = conn.prepareStatement("UPDATE PRM_PROMOCION SET PRMESTADO = 'I' WHERE PRMCODUSR = ?");
            stmtUpdate.setString(1, panguiCode);
            int rs = stmtUpdate.executeUpdate();
            if (rs != 1) {
                logger.error("Promotion is not deactivated for pangui code = " + panguiCode);
            }
            logger.info("Promotion is deactivated for pangui code = " + panguiCode + " with result = " + rs);
        } catch (Exception ex) {
            logger.error(ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtUpdate);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFPromocion> makePromocionObjectsFromResultSet(final ResultSet rs) throws Exception {
        List<SPFPromocion> result = new java.util.ArrayList();
        while (rs.next()) {
            String prmcode = rs.getString("PRMCODE");
            String campcode = rs.getString("CAMPCODE");
            String tprmcode = rs.getString("TPRMCODE");
            String ctlcode = rs.getString("CTLCODE");
            String prmnomb = rs.getString("PRMNOMB");
            Date prmfdesde = rs.getDate("PRMFDESDE");
            Date prmfhasta = rs.getDate("PRMFHASTA");
            Date prmfecgen = rs.getDate("PRMFECGEN");
            String prmtipdesc = rs.getString("PRMTIPDESC");
            String prmtiporig = rs.getString("PRMTIPORIG");
            String prmacum = rs.getString("PRMACUM");
            Integer prmprior = Integer.valueOf(rs.getString("PRMPRIOR"));
            String prmrepite = rs.getString("PRMREPITE");
            String prmtipejec = rs.getString("PRMTIPEJEC");

            // Si el tipo de ejecucion es nula, se setea por defecto I=Inmediada.
            if ((prmtipejec == null) || ("".equals(prmtipejec))) {
                prmtipejec = "I";
            }

            String prmevalobj = rs.getString("PRMEVALOBJ");
            String prmestado = rs.getString("PRMESTADO");

            if ((prmestado == null) || ("".equals(prmestado))) {
                prmestado = "P";
            }

            String prmdescrip = rs.getString("PRMDESCRIP");
            String prmobjetivo = rs.getString("PRMOBJETIVO");
            String prmredond = rs.getString("PRMREDOND");
            String usucode = rs.getString("USUCODE");
            Date prmfechacrea = rs.getDate("PRMFECHACREA");

            Date prmfechamod = new Date();
            if (rs.getTimestamp("PRMFECHAMOD") != null && !rs.getTimestamp("PRMFECHAMOD").equals("")) {
                Timestamp ts = new Timestamp(rs.getTimestamp("PRMFECHAMOD").getTime());
                SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss a");
                String tsFormato = f.format(ts);
                prmfechamod = f.parse(tsFormato);
            }

            String prmcodusr = rs.getString("PRMCODUSR");
            String prmarea = rs.getString("PRMAREA");
            String uacode = rs.getString("UACODE");
            String prmtipdur = rs.getString("PRMTIPDUR");
            String prmopconben = rs.getString("PRMOPCONBEN");
            String prmmotivhis = rs.getString("PRMMOTIVHIS");
            String prmusumod = rs.getString("PRMUSUMOD");
            String prmpreafec = rs.getString("PRMPREAFEC");
            String prmsimula = rs.getString("PRMSIMULA");

            SPFPromocion p = new SPFPromocion(prmcode, campcode, tprmcode, ctlcode, prmnomb, prmfdesde, prmfhasta, prmtipdesc,
                    prmtiporig, prmacum, prmprior, prmrepite, prmtipejec, prmevalobj, prmestado, prmdescrip, prmobjetivo, usucode,
                    prmfechacrea, prmfechamod, prmcodusr, prmarea, uacode, prmtipdur, prmredond, prmfecgen, prmopconben,
                    prmmotivhis, prmusumod, prmpreafec, prmsimula);

            result.add(p);
        }

        return result;
    }

}
