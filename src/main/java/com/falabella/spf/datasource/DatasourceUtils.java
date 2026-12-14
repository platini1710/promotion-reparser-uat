package com.falabella.spf.datasource;

import java.sql.*;

public class DatasourceUtils {

    public static void closeJDBCConnection(final Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void closeStatement(final Statement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void closeResultSet(final ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    /**
     * Indica si la conexión corresponde a una base Oracle. Cualquier otro motor se trata como PostgreSQL.
     * Permite soportar ambos motores según el seller (ej. faco: Oracle, facl: PostgreSQL/Cloud SQL).
     */
    public static boolean isOracle(final Connection conn) throws SQLException {
        String product = conn.getMetaData().getDatabaseProductName();
        System.out.println("DATABASE_PRODUCT_NAME: " + product);  // ← DEBUG
        return product != null && product.toLowerCase().contains("oracle");
    }

    /**
     * Retorna el SQL para obtener el siguiente valor de una secuencia según el motor de la conexión.
     * Oracle: SELECT seq.NEXTVAL FROM DUAL, PostgreSQL: SELECT nextval('seq').
     *
     * @throws IllegalArgumentException si el nombre de la secuencia no es un identificador válido.
     */
    public static String nextValSql(final Connection conn, final String seqName) throws SQLException {
        if (seqName == null || !seqName.matches("[A-Za-z0-9_.]+")) {
            throw new IllegalArgumentException("Nombre de secuencia inválido: [" + seqName + "]");
        }
        return isOracle(conn)
                ? String.format("SELECT %s.NEXTVAL FROM DUAL", seqName)
                : String.format("SELECT nextval('%s')", seqName);
    }

    /**
     * Metodo que setea un String como long en las sentencias prepareStatement
     *
     * @param st
     * @param indice
     * @param valor
     */
    public static void setLong(PreparedStatement st, int indice, String valor) {
        try {
            if (valor == null || "".equals(valor))
                st.setNull(indice, Types.NUMERIC);
            else
                st.setLong(indice, Long.parseLong(valor));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}