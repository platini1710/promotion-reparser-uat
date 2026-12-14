package com.falabella.spf.model;

/**
 * Jerarquia que posee código y descripción
 *
 * @author vvasquez
 */
public class SPFJerarquiaBasica {

    /**
     * Codigo de Jeraquía usado internamente
     */
    private String codigo;
    /**
     * Descripción de Jerarquía usada para visualización
     */
    private String descripcion;

    /**
     * Obtiene el valor del código
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Establece el valor del código
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * Obtiene el valor de la descripción
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece el valor de la descripción
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Constructor con parámetros.
     *
     * @param codigo      Código interno de la jerarquía.
     * @param descripcion Descripción de la Jerarquía.
     */
    public SPFJerarquiaBasica(String codigo, String descripcion) {
        super();
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    /**
     * Constructor con parámetros.
     */
    public SPFJerarquiaBasica() {
        super();
    }
}
