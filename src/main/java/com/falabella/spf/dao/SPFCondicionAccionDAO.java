package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFCondicionAccion;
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
public class SPFCondicionAccionDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(SPFCondicionAccionDAO.class);

    @Autowired
    private AtributoDAO atributoDAO;
    @Autowired
    private ValidacionDAO validacionDAO;
    @Autowired
    private ValidacionSqlDAO validacionSqlDAO;

    @Autowired
    public SPFCondicionAccionDAO(Datasource datasource) {
        super(datasource);
    }

    public SPFCondicionAccion createCondicionAccion(SPFCondicionAccion spfCondicion, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtInsert = null;
        conn.setAutoCommit(false);
        try {
            long condcorr = getUniqueIdClausula(spfCondicion.getPrmcode(), spfCondicion.getRegcorr(), seller);
            if (spfCondicion.getCondvaldesc() != null && spfCondicion.getCondvaldesc().length() > 100)
                spfCondicion.setCondvaldesc(spfCondicion.getCondvaldesc().substring(0, 97) + "...");

            StringBuffer sbInsert = new StringBuffer();
            sbInsert.append("INSERT INTO PRM_CONDICION");
            sbInsert.append(" (PRMCODE,REGCORR,CONDCORR,CONDLOGIC,CONDPAREINI,CONDTIPVAR,CONDVARIAB,CONDOPER,CONDTIPVAL,CONDVALOR,CONDVALDESC,CONDPAREFIN) ");
            sbInsert.append(" VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ");

            stmtInsert = conn.prepareStatement(sbInsert.toString());

            DatasourceUtils.setLong(stmtInsert, 1, spfCondicion.getPrmcode());
            DatasourceUtils.setLong(stmtInsert, 2, spfCondicion.getRegcorr());
            stmtInsert.setLong(3, condcorr);
            stmtInsert.setString(4, spfCondicion.getCondlogic());
            DatasourceUtils.setLong(stmtInsert, 5, spfCondicion.getCondpareini());
            stmtInsert.setString(6, spfCondicion.getCondtipvar());
            stmtInsert.setString(7, spfCondicion.getCondvariab());
            stmtInsert.setString(8, spfCondicion.getCondoper());
            stmtInsert.setString(9, spfCondicion.getCondtipval());
            stmtInsert.setString(10, spfCondicion.getCondvalor());
            stmtInsert.setString(11, spfCondicion.getCondvaldesc());
            DatasourceUtils.setLong(stmtInsert, 12, spfCondicion.getCondparefin());

            int rows = stmtInsert.executeUpdate();
            if (rows != 1) {
                logger.error("Insert no ejecutado : " + sbInsert + " ,PRMCODE =" + spfCondicion.getPrmcode() + " ,REGCORR =" + spfCondicion.getRegcorr()
                        + " ,CONDCORR =" + condcorr + " ,CONDLOGIC =" + spfCondicion.getCondlogic() + " ,CONDPAREINI =" + spfCondicion.getCondpareini()
                        + " ,CONDTIPVAR =" + spfCondicion.getCondtipvar() + " ,CONDVARIAB =" + spfCondicion.getCondvariab() + " ,CONDOPER =" + spfCondicion.getCondoper()
                        + " ,CONDTIPVAL =" + spfCondicion.getCondtipval() + " ,CONDVALOR =" + spfCondicion.getCondvalor() + " ,CONDVALDESC =" + spfCondicion.getCondvaldesc()
                        + " ,CONDPAREFIN =" + spfCondicion.getCondparefin() + ",Resultado = " + rows);
                throw new Exception("");
            }
            spfCondicion.setCondcorr(String.valueOf(condcorr));
            conn.commit();
        } catch (Exception ex) {
            logger.error(ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtInsert);
            DatasourceUtils.closeJDBCConnection(conn);
        }
        return spfCondicion;
    }

    /**
     * Gets the unique id clausula.
     *
     * @param pPrmcode the prmcode
     * @param pRegcorr the regcorr
     * @return the unique id clausula
     * @throws Exception the exception
     */
    public long getUniqueIdClausula(String pPrmcode, String pRegcorr, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        StringBuffer sbSelect = new StringBuffer();
        sbSelect.append(" SELECT COALESCE(max(CONDCORR),0)+1 FROM PRM_CONDICION WHERE PRMCODE = ? AND REGCORR = ?");
        try {
            stmtSelect = conn.prepareStatement(sbSelect.toString());
            DatasourceUtils.setLong(stmtSelect, 1, pPrmcode);
            DatasourceUtils.setLong(stmtSelect, 2, pRegcorr);

            rs = stmtSelect.executeQuery();
            rs.next();
            return rs.getLong(1);
        } catch (Exception e) {
            return 1;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public void deleteClausula(String pPrmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtDelete = null;
        StringBuffer sbDelete = new StringBuffer();
        try {
            sbDelete.append("DELETE FROM PRM_CONDICION  WHERE PRMCODE = ?");

            stmtDelete = conn.prepareStatement(sbDelete.toString());

            stmtDelete.setLong(1, Long.parseLong(pPrmcode));
            stmtDelete.executeUpdate();
        } catch (Exception ex) {
            logger.error("No pudo ejecutar el delete de la clausula" + sbDelete, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtDelete);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFCondicionAccion> findByEstadoAndAcpcode(String pEstado, String acpcode,String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append(" SELECT PRM_CONDICION.PRMCODE PRMCODE,PRM_CONDICION.REGCORR,CONDCORR,CONDLOGIC,CONDPAREINI,CONDTIPVAR,CONDVARIAB,ATRDISPLAY,CONDOPER,CONDTIPVAL,CONDVALOR,CONDVALDESC,CONDPAREFIN");
            sbSelect.append(" FROM PRM_PROMOCION, PRM_CONDICION , PRM_ATRIBUTO, PRM_ACCUNIDAD ");
            sbSelect.append(" WHERE rtrim(PRM_CONDICION.CONDVARIAB) = rtrim(PRM_ATRIBUTO.ATRCODE)");
            sbSelect.append(" AND PRM_CONDICION.PRMCODE = PRM_PROMOCION.PRMCODE ");
            sbSelect.append(" AND RTRIM(PRM_PROMOCION.UACODE)  = RTRIM(PRM_ACCUNIDAD.UACODE) ");
            sbSelect.append(" AND PRM_PROMOCION.PRMESTADO = ? ");
            sbSelect.append(" AND PRM_ACCUNIDAD.ACPCODE = ? ");
            sbSelect.append(" ORDER BY PRMCODE ASC,REGCORR ASC,CONDCORR ASC");

            if (!StringUtils.hasLength(acpcode) || !acpcode.matches("-?\\d+(\\.\\d+)?"))
                acpcode = "1";
            if (!StringUtils.hasLength(pEstado))
                pEstado = "V";

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, pEstado);
            stmtSelect.setLong(2, Long.parseLong(acpcode));

            rs = stmtSelect.executeQuery();
            List<SPFCondicionAccion> result = makeCondicionAccionObjectsFromResultSet(rs);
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

    public List<SPFCondicionAccion> findByPrmcode(Long prmcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        PreparedStatement stmtSelect = null;
        ResultSet rs = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            if (prmcode == null || prmcode <= 0)
                return new ArrayList<>();

            sbSelect.append(" SELECT pc.PRMCODE PRMCODE,pc.REGCORR REGCORR,CONDCORR,CONDLOGIC,CONDPAREINI,CONDTIPVAR, ");
            sbSelect.append("       CONDVARIAB,ATRDISPLAY,CONDOPER,CONDTIPVAL,CONDVALOR,CONDVALDESC,CONDPAREFIN");
            sbSelect.append(" FROM PRM_CONDICION pc,PRM_REGLA pr,PRM_ATRIBUTO pa ");
            sbSelect.append(" WHERE pc.REGCORR = pr.REGCORR ");
            sbSelect.append(" AND pc.PRMCODE = pr.PRMCODE ");
            sbSelect.append(" AND rtrim(pc.CONDVARIAB) = rtrim(pa.ATRCODE) ");
            sbSelect.append(" AND pc.PRMCODE = ? ");
            sbSelect.append(" ORDER BY PRMCODE ASC,REGCORR ASC,CONDCORR ASC");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setLong(1, prmcode);

            rs = stmtSelect.executeQuery();
            return makeCondicionAccionObjectsFromResultSet(rs);
        } catch (Exception ex) {
            logger.error("select: " + sbSelect + " ,PRMCODE =" + prmcode, ex);
            throw new RuntimeException(ex);
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public List<SPFCondicionAccion> makeCondicionAccionObjectsFromResultSet(final ResultSet rs) throws java.sql.SQLException {
        List<SPFCondicionAccion> result = new ArrayList();

        while (rs.next()) {
            String prmcode = rs.getString("PRMCODE");
            String regcorr = rs.getString("REGCORR");
            String condcorr = rs.getString("CONDCORR");
            String condlogic = rs.getString("CONDLOGIC");
            String condpareini = rs.getString("CONDPAREINI");
            String condtipvar = rs.getString("CONDTIPVAR");
            String condvariab = rs.getString("CONDVARIAB");
            String atrdisplay = rs.getString("atrdisplay");
            String condoper = rs.getString("CONDOPER");
            String condtipval = rs.getString("CONDTIPVAL");
            String condvalor = rs.getString("CONDVALOR");
            String condvaldesc = rs.getString("CONDVALDESC");
            String condparefin = rs.getString("CONDPAREFIN");

            if (StringUtils.hasLength(condlogic))
                condlogic = condlogic.trim();
            if (StringUtils.hasLength(condoper))
                condoper = condoper.trim();
            if (StringUtils.hasLength(condvariab))
                condvariab = condvariab.trim();

            SPFCondicionAccion spfCondicionAccion = new SPFCondicionAccion(prmcode, regcorr, condcorr, condlogic, condpareini, condtipvar, condvariab,
                    atrdisplay, condoper, condtipval, condvalor, condvaldesc, condparefin);

            result.add(spfCondicionAccion);
        }

        return result;
    }

}
