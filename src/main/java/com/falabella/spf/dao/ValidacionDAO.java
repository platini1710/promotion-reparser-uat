package com.falabella.spf.dao;

import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.DatasourceUtils;
import com.falabella.spf.model.SPFValidacion;
import com.falabella.spf.utils.UtilsString;
import org.apache.commons.beanutils.RowSetDynaClass;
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
import java.util.regex.Pattern;

@Component
public class ValidacionDAO extends SpfDao {

    private final static Logger logger = LogManager.getLogger(ValidacionDAO.class);

    @Autowired
    private ValidacionSqlDAO validacionSqlDAO;
    @Autowired
    private ValidacionAlfaLargoDAO validacionAlfaLargoDAO;
    @Autowired
    private ValidacionAlfaMedianoDAO validacionAlfaMedianoDAO;
    @Autowired
    private ValidacionAlfaCortoDAO validacionAlfaCortoDAO;
    @Autowired
    private ValidacionNumericoDAO validacionNumericoDAO;
    @Autowired
    private AtributoDAO atributoDAO;

    @Autowired
    public ValidacionDAO(Datasource datasource) {
        super(datasource);
    }

    /**
     * Metodo que busca una validacion por id
     *
     * @param pValcode
     * @return Validacion
     * @throws Exception
     */
    public SPFValidacion findById(String pValcode, String seller) throws Exception {
        if (pValcode == null) {
            throw new NullPointerException(" no tiene validacion ");
        }
        Connection conn = getConnection(seller);

        SPFValidacion result = null;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append(" SELECT VALCODE   ,VALNOMB   ,VALTIPO   ,VALMODUSU ,VALORDEN  ");
            sbSelect.append(" FROM SIS_VALIDACION ");
            sbSelect.append(" WHERE VALCODE = ? ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            DatasourceUtils.setLong(stmtSelect, 1, pValcode);
            rs = stmtSelect.executeQuery();
            Collection c = makeCondicionAccionObjectsFromResultSet(rs);
            if (c.size() != 1) {
                logger.warn("No tiene listado de contenido : " + sbSelect + ",  VALCODE =" + pValcode);
                throw new Exception("No tiene listado de contenido");
            }

            Iterator iter = c.iterator();
            result = (SPFValidacion) iter.next();
            return result;
        } catch (Exception ex) {
            logger.error("Select no ejecutado : " + sbSelect + ",  VALCODE =" + pValcode, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }

    }

    /**
     * Metodo que devuelve todas las validaciones
     *
     * @return java.util.Collection
     * @throws Exception
     */
    public java.util.Collection findAll(String seller) throws Exception {
        Connection conn = getConnection(seller);
        Collection result;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();

        try {
            sbSelect.append("SELECT VALNOMB,VALCODE,VALTIPO,VALMODUSU,VALORDEN");
            sbSelect.append(" FROM SIS_VALIDACION");
            sbSelect.append(" ORDER BY VALNOMB");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            rs = stmtSelect.executeQuery();
            result = makeCondicionAccionObjectsFromResultSet(rs);
            return result;
        } catch (Exception ex) {
            logger.error(ex);
            logger.error("Select no ejecutado : " + sbSelect);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    /**
     * Metodo que busca la validacion por nombre
     *
     * @param pValnomb
     * @return Validacion
     * @throws Exception
     */
    public SPFValidacion findByNomb(String pValnomb, String seller) throws Exception {
        Connection conn = getConnection(seller);
        SPFValidacion result;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        StringBuffer sbSelect = new StringBuffer();
        try {
            sbSelect.append(" SELECT VALCODE   ,VALNOMB   ,VALTIPO   ,VALMODUSU ,VALORDEN  ");
            sbSelect.append(" FROM SIS_VALIDACION ");
            sbSelect.append(" WHERE RTRIM(VALNOMB) = ? ");

            stmtSelect = conn.prepareStatement(sbSelect.toString());
            stmtSelect.setString(1, pValnomb.trim());
            rs = stmtSelect.executeQuery();
            Collection c = makeCondicionAccionObjectsFromResultSet(rs);
            if (c.size() != 1) {
                logger.error("No tiene listado de contenido : " + sbSelect + ",  VALNOMB =" + pValnomb);
                throw new Exception("No tiene listado de contenido");
            }
            Iterator iter = c.iterator();
            result = (SPFValidacion) iter.next();
            return result;
        } catch (Exception ex) {
            logger.error("Select no ejecutado : " + sbSelect, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
            DatasourceUtils.closeJDBCConnection(conn);
        }

    }

    /**
     * Metodo que ejecuta un select
     *
     * @param pSql
     * @param pFiltro
     * @return java.util.Collection
     * @throws Exception
     */
    public Collection ejecutaSelectBD(String pSql, String pFiltro, String seller) throws Exception {
        Connection conn = null;
        try {
            conn = getConnection(seller);
            return ejecutaSelect(conn, pSql, pFiltro);
        } catch (Exception ex) {
            logger.error("No se pudo ejecuta select " + pSql + " ,con filtro " + pFiltro, ex);
            throw ex;
        } finally {
            if (conn != null)
                DatasourceUtils.closeJDBCConnection(conn);
        }
    }

//	/**
//	 * Metodo que ejecuta un select
//	 *
//	 * @param pSql
//	 * @return java.util.Collection
//	 * @throws Exception
//	 * @throws Exception
//	 */
//	public static Collection ejecutaSelectBD(String pSql, Properties parametros, String baseDatos) throws Exception {
//		Connection conn = null;
//		try {
//			conn = Datasource.getConnection(baseDatos);
//			Collection result;
//			ResultSet rs = null;
//			PreparedStatement stmtSelect = null;
//			try {
//				stmtSelect = conn.prepareStatement(pSql);
//				for (int i = 1; i <= parametros.size(); ++i) {
//					String indice = Integer.toString(i);
//					String valorQuery = parametros.getProperty(indice);
//					stmtSelect.setString(i, valorQuery);
//				}
//				rs = stmtSelect.executeQuery();
//
//				RowSetDynaClass rsdc = new RowSetDynaClass(rs);
//				result = rsdc.getRows();
//				return result;
//			} catch (Exception ex) {
//				logger.error("No se pudo ejecuta select " + pSql, ex);
//				throw ex;
//			} finally {
//				Util.closeStatement(stmtSelect);
//				Util.closeResultSet(rs);
//			}
//		} catch (Exception ex) {
//			logger.error("No se pudo ejecuta select " + pSql, ex);
//			throw ex;
//		} finally {
//			Util.closeJDBCConnection(conn);
//		}
//	}

//	/**
//	 * Metodo que ejecuta un select
//	 *
//	 * @param pSql
//	 * @param pFiltro
//	 * @return java.util.Collection
//	 * @throws CondicionAccionNotFoundException
//	 * @throws Exception
//	 */
//	public java.util.Collection ejecutaSelect(String pSql) throws Exception {
//		Connection conn = null;
//		try {
//			conn = Datasource.getConnection();
//			return ejecutaSelect(conn, pSql);
//		} catch (Exception ex) {
//			logger.error("No se pudo ejecuta select " + pSql, ex);
//			throw ex;
//		} finally {
//			Util.closeJDBCConnection(conn);
//		}
//	}

    /**
     * Metodo que ejecuta un select
     *
     * @param pSql
     * @return java.util.Collection
     * @throws Exception
     */
    public Collection ejecutaSelectBD(String pSql, String baseDatos) throws Exception {
        Connection conn = null;
        try {
            conn = getConnection(baseDatos);
            return ejecutaSelect(conn, pSql);
        } catch (Exception ex) {
            logger.error("No se pudo ejecuta select " + pSql, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeJDBCConnection(conn);
        }
    }

    // ?S - String (default)
    // ?I - integer/long
    // ?F - Float

    /**
     * Metodo que ejecuta un select
     *
     * @param pSql
     * @param pFiltro
     * @return Collection
     * @throws Exception
     */
    public Collection ejecutaSelect(Connection conn, String pSql, String pFiltro) throws Exception {
        Collection result;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        char tipoVariable;
        long valorNum = 0;
        try {
            // String valorStr = "";
            // queda solo x compatibilidad
            pSql = Pattern.compile("@FILTRO@").matcher(pSql).replaceAll(pFiltro);
            pSql = Pattern.compile("@FILTRO_INT@").matcher(pSql).replaceAll(pFiltro);
            pSql = Pattern.compile("@FILTRO_STRING@").matcher(pSql).replaceAll("'" + pFiltro + "'");

            // tipo int/long
            int totalStrVariables = UtilsString.countOccurrencesOf(pSql, "?S");
            int totalIntVariables = UtilsString.countOccurrencesOf(pSql, "?I");
            int totalFltVariables = UtilsString.countOccurrencesOf(pSql, "?F");

            if (totalStrVariables > 0) {
                tipoVariable = 'S';
                pSql.replaceAll("\\?S", "?");
                // valorStr = pFiltro;
            } else if (totalIntVariables > 0) {
                tipoVariable = 'I';
                pSql.replaceAll("\\?I", "?");
//				valorNum = (new Long(pFiltro)).longValue();
                valorNum = Long.parseLong(pFiltro);
            } else if (totalFltVariables > 0) {
                tipoVariable = 'F';
                pSql.replaceAll("\\?F", "?");
//				valorNum = (new Long(pFiltro)).longValue();
                valorNum = Long.parseLong(pFiltro);
            } else {
                tipoVariable = 'S';
            }

            // reemplazar
            int totalVariablesPreparedStatatement = UtilsString.countOccurrencesOf(pSql, "?");

            stmtSelect = conn.prepareStatement(pSql);

            for (int i = 1; i <= totalVariablesPreparedStatatement; ++i) {
                if (tipoVariable == 'I')
                    stmtSelect.setLong(i, valorNum);
                else if (tipoVariable == 'F')
                    stmtSelect.setDouble(i, valorNum);
                else
                    stmtSelect.setString(i, pFiltro);
            }
            rs = stmtSelect.executeQuery();
            RowSetDynaClass rsdc = new RowSetDynaClass(rs);
            result = rsdc.getRows();
            return result;
        } catch (Exception ex) {
            logger.error("No se pudo ejecuta select " + pSql + " ,con filtro " + pFiltro, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
        }
    }

    /**
     * Metodo que ejecuta un select
     *
     * @param pSql
     * @return java.util.Collection
     * @throws Exception
     */
    public Collection ejecutaSelect(Connection conn, String pSql) throws Exception {
        Collection result;
        ResultSet rs = null;
        PreparedStatement stmtSelect = null;
        try {
            StringBuffer sbSelect = new StringBuffer();
            sbSelect.append(pSql);
            stmtSelect = conn.prepareStatement(sbSelect.toString());
            rs = stmtSelect.executeQuery();
            RowSetDynaClass rsdc = new RowSetDynaClass(rs);
            result = rsdc.getRows();
            if (result.size() == 0)
                throw new Exception("Select sin datos : " + pSql);
            return result;
        } catch (Exception ex) {
            logger.error("No se pudo ejecuta select " + pSql, ex);
            throw ex;
        } finally {
            DatasourceUtils.closeStatement(stmtSelect);
            DatasourceUtils.closeResultSet(rs);
        }
    }

    /**
     * Metodo que devuelve un Collection de varias Validacion
     *
     * @param rs
     * @return
     * @throws Exception
     */
    public Collection makeCondicionAccionObjectsFromResultSet(final ResultSet rs) throws Exception {
        Collection result = new ArrayList();
        while (rs.next()) {
            String valcode = rs.getString("VALCODE");
            String valnomb = rs.getString("VALNOMB");
            String valtipo = rs.getString("VALTIPO");
            String valmodusu = rs.getString("VALMODUSU");
            String valorden = rs.getString("VALORDEN");
            SPFValidacion m = new SPFValidacion(valcode, valnomb, valtipo, valmodusu, valorden);
            result.add(m);
        }
        return result;
    }
}
