package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFParametro;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

@Component
public class ParametroDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(ParametroDAO.class);

    @Autowired
    public ParametroDAO(Datasource datasource) {
        super(datasource);
    }

    public SPFParametro findById(String parcode, String seller) throws Exception {
        Connection conn = getConnection(seller);
        SPFParametro result;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();
        try {
            sbSelect.append(" SELECT PARCODE,PARNOMB,PARTIPO,PARDISTR,PARTIPDAT,PARVALCODE,PARDEFAULT,PARVALOR,PARHELP");
            sbSelect.append(" FROM PRM_PARAMETRO ");
            sbSelect.append(" WHERE PARCODE = ? ");
            sbSelect.append(" ORDER BY PARCODE ");
            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, parcode);
            rs = stmtSelect.executeQuery();
            Collection c = makeObjectsFromResultSet(rs);

            if (c.size() != 1) {
                logger.error("Select no encontro datos : " + sbSelect + " ,parcode =" + parcode + " ,Resultado = " + c.size());
                throw new Exception("id = " + parcode);
            }

            Iterator iter = c.iterator();
            result = (SPFParametro) iter.next();
            return result;
        } catch (Exception ex) {
            logger.error("Error ejecutando Select =" + sbSelect + ", PARCODE :" + parcode, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    public Collection findByTipo(String partipo, String seller) throws Exception {
        Connection conn = getConnection(seller);
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();
        try {
            sbSelect.append(" SELECT PARCODE,PARNOMB,PARTIPO,PARDISTR,PARTIPDAT,PARVALCODE,PARDEFAULT,PARVALOR,PARHELP");
            sbSelect.append(" FROM PRM_PARAMETRO ");
            sbSelect.append(" WHERE PARTIPO = ? ");
            sbSelect.append(" ORDER BY PARCODE ");


            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, partipo);
            rs = stmtSelect.executeQuery();
            Collection c = makeObjectsFromResultSet(rs);
            return c;
        } catch (Exception ex) {
            logger.error("Error ejecutando Select =" + sbSelect + ", partipo :" + partipo, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }
    public Collection makeObjectsFromResultSet(final ResultSet rs) throws Exception {
        Collection result = new ArrayList();
        while (rs.next()) {
            String parcode = rs.getString("PARCODE");
            String parnomb = rs.getString("PARNOMB");
            String partipo = rs.getString("PARTIPO");
            String pardistr = rs.getString("PARDISTR");
            String partipdat = rs.getString("PARTIPDAT");
            String parvalcode = rs.getString("PARVALCODE");
            String pardefault = rs.getString("PARDEFAULT") == null ? "" : rs.getString("PARDEFAULT").trim();
            String parvalor = rs.getString("PARVALOR") == null ? "" : rs.getString("PARVALOR").trim();
            String parhelp = rs.getString("PARHELP");
            SPFParametro par = new SPFParametro(parcode, parnomb, partipo, pardistr, partipdat, parvalcode, pardefault, parvalor, parhelp);
            result.add(par);
        }
        return result;
    }

    public static String retornaValorDesdeCollectionPorParamCode(Collection parametros, String paramCode) {
        String valor = "*NOHAYRETORNO*";
        if (!parametros.isEmpty()) {
            Iterator iteraParametros = parametros.iterator();
            while (iteraParametros.hasNext()) {
                SPFParametro param = (SPFParametro) iteraParametros.next();
                if (param.getParcode().equals(paramCode)) {
                    valor = param.getParvalor();
                    break;
                }
            }
        }
        return valor;
    }
}
