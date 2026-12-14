package com.falabella.spf.model;

public class SPFRecarga {

    private String empresa;
    private String fecha;
    private String instancia;
    private String ip;
    private String operacion;
    private String promociones;
    private String secuencia;
    private String usuario;

    public SPFRecarga(String empresa, String fecha, String instancia, String ip, String operacion, String promociones, String secuencia, String usuario) {
        this.empresa = empresa;
        this.fecha = fecha;
        this.instancia = instancia;
        this.ip = ip;
        this.operacion = operacion;
        this.promociones = promociones;
        this.secuencia = secuencia;
        this.usuario = usuario;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getInstancia() {
        return instancia;
    }

    public void setInstancia(String instancia) {
        this.instancia = instancia;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getOperacion() {
        return operacion;
    }

    public void setOperacion(String operacion) {
        this.operacion = operacion;
    }

    public String getPromociones() {
        return promociones;
    }

    public void setPromociones(String promociones) {
        this.promociones = promociones;
    }

    public String getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(String secuencia) {
        this.secuencia = secuencia;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
