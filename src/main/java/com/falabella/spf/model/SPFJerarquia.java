/*
 * Created on Jan 1, 2006
 *
 * TODO To change the template for this generated file go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
package com.falabella.spf.model;

/**
 * @author Owner
 * <p>
 * TODO To change the template for this generated type comment go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
public class SPFJerarquia {

    private int nivel;
    private String nombre;
    private String texto;
    private String nombreLista;

    /**
     * @param nivel
     * @param nombre
     * @param nombreLista
     */
    public SPFJerarquia(int nivel, String nombre, String texto, String nombreLista) {
        super();
        this.nivel = nivel;
        this.nombre = nombre;
        this.texto = texto;
        this.nombreLista = nombreLista;
    }

    /**
     * @return Returns the nivel.
     */
    public int getNivel() {
        return nivel;
    }

    /**
     * @param nivel The nivel to set.
     */
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    /**
     * @return Returns the nombre.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre The nombre to set.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return Returns the nombre.
     */
    public String getTexto() {
        return texto;
    }

    /**
     * @param texto The texto to set.
     */
    public void setTexto(String texto) {
        this.texto = texto;
    }

    /**
     * @return Returns the nombreLista.
     */
    public String getNombreLista() {
        return nombreLista;
    }

    /**
     * @param nombreLista The nombreLista to set.
     */
    public void setNombreLista(String nombreLista) {
        this.nombreLista = nombreLista;
    }
}
