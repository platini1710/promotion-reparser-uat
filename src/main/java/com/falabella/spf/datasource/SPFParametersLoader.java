package com.falabella.spf.datasource;

import com.falabella.spf.dao.ParametroDAO;
import com.falabella.spf.model.SPFParametros;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Component
public class SPFParametersLoader {

    @Autowired
    private ParametroDAO parametroDAO;

    public SPFParametersLoader() {

    }

    public SPFParametros recargaParametros(String bu) {
        try {
            SPFParametros spfParametros = new SPFParametros();
            Collection listaParametros = parametroDAO.findByTipo("W", bu);
            String valor = "";

//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.promo.dirGeneracion");
//            if (spfParametros.validaValorParametro(valor)) {
//                spfParametros.DIRECTORIO_ARCHIVOS_GENERADOS = valor;
//            }
//cl
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que activa ventana que contiene las 6 nuevas jerarquias de Cencosud Peru
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,"adm.promo.activaVentanaNuevasJerarquiasCencosudPeruSm");
//            if (spfParametros.validaValorParametro(valor)) {
//                spfParametros.ACTIVA_VENTANA_NUEVAS_JERARQUIAS_CENCOSUD_PERU_SM = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.cliente.dirGeneracion");
//            if (spfParametros.validaValorParametro(valor)) {
//                spfParametros.DIRECTORIO_ARCHIVOS_GENERADOS_CLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.general.rolAdministracion");
//            if (spfParametros.validaValorParametro(valor)) {
//                spfParametros.ROL_DE_ADMINISTRACION = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.reportes.dir");
//            if (spfParametros.validaValorParametro(valor)) {
//                spfParametros.DIRECTORIO_REPORTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.reportes.dirCompilacion");
//            if (spfParametros.validaValorParametro(valor)) {
//                spfParametros.DIRECTORIO_REPORTES_COMPILACION = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.reportes.mantenerArchivos");
//            if (spfParametros.validaValorParametro(valor)) {
//                spfParametros.MANTIENE_ARCHIVO_REPORTE = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.reportes.usarArchivoCompilado");
//            if (spfParametros.validaValorParametro(valor)) {
//                spfParametros.USA_ARCHIVO_COMPILADO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.smtpHostName");
//            if (spfParametros.validaValorParametro(valor)) {
//                spfParametros.SMTP_HOST_NAME = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.smtpAuth.active");
//            if (spfParametros.validaValorParametro(valor)) {
//                spfParametros.MAIL_SMTP_AUTH = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.smtpAuth.user");
//            if (spfParametros.validaValorParametro(valor)) {
//                SMTP_AUTH_USER = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.smtpAuth.password");
//            if (spfParametros.validaValorParametro(valor)) {
//                SMTP_AUTH_PWD = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.smtp.port");
//            if (spfParametros.validaValorParametro(valor)) {
//                SMTP_PORT = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.smtp.starttls");
//            if (spfParametros.validaValorParametro(valor)) {
//                SMTP_STARTTLS = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.smtp.sslenable");
//            if (spfParametros.validaValorParametro(valor)) {
//                SMTP_SSL_ENABLE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.usarVentanas");
//            if (spfParametros.validaValorParametro(valor)) {
//                USO_VENTANA_JERARQUIA = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.numNiveles");
//            if (spfParametros.validaValorParametro(valor)) {
//                CANTIDAD_NIVELES_JERARQUIA = (Integer.valueOf(valor)).intValue();
//                SPFJerarquiaGenerica.NUMERO_NIVEL = CANTIDAD_NIVELES_JERARQUIA;
//                listaJerSistema = new SPFJerarquiaGenerica();
//
//            }
//            // GF 01-05-2017 Nuevas jerarquias cencosud peru
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.new.jerarquia.numNiveles");
//            if (spfParametros.validaValorParametro(valor)) {
//                CANTIDAD_NIVELES_NEW_JERARQUIA = (Integer.valueOf(valor)).intValue();
//                if (ACTIVA_VENTANA_NUEVAS_JERARQUIAS_CENCOSUD_PERU_SM) {
//                    SPFJerarquiaGenerica.NUMERO_NIVEL_NEW_JERARQUIAS = CANTIDAD_NIVELES_NEW_JERARQUIA;
//                    listaNewJerSistema = new SPFJerarquiaGenerica(true);
//                }
//            }
//
//            // JVG 20/10/2010 Se agrega nueva JERARQUIA, esto para Pago Tipo
//            // Pago
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquiaTpago.numNiveles");
//            if (spfParametros.validaValorParametro(valor)) {
//                CANTIDAD_NIVELES_JERARQUIA_TPAGO = (Integer.valueOf(valor)).intValue();
//            }
//
//            // JVG 04/11/2010 Se agrega SPFJerarquia de TipoVariedad
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquiaVariedad.numNiveles");
//            if (spfParametros.validaValorParametro(valor)) {
//                CANTIDAD_NIVELES_JERARQUIA_VARIEDADWS = (Integer.valueOf(valor)).intValue();
//            }
//
//            // bloque1
//            if (CANTIDAD_NIVELES_JERARQUIA >= 1) {
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.SPFJerarquia.nivel1.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_jerarquiaNivel1 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.SPFJerarquia.nivel1.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_jerarquiaNivel1 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.SPFJerarquia.nivel1.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_jerarquiaNivel1 = valor;
//                }
//
//                SPFJerarquia SPFJerarquia = new SPFJerarquia(1, NOMBRE_jerarquiaNivel1, TEXTO_jerarquiaNivel1, LISTA_jerarquiaNivel1);
//
//                listaJerarquia.put(NOMBRE_jerarquiaNivel1, SPFJerarquia);
////				listaOrdenJerarquia.put(new Integer(1), SPFJerarquia);
//                listaOrdenJerarquia.put(Integer.valueOf(1), SPFJerarquia);
//
//                listaJerSistema.setCodigoDescripcion(0, NOMBRE_jerarquiaNivel1, TEXTO_jerarquiaNivel1);
//
//            }
//
//            if (CANTIDAD_NIVELES_JERARQUIA >= 2) {
//                // bloque2
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel2.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_jerarquiaNivel2 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel2.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_jerarquiaNivel2 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel2.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_jerarquiaNivel2 = valor;
//                }
//
//                SPFJerarquia SPFJerarquia2 = new SPFJerarquia(2, NOMBRE_jerarquiaNivel2, TEXTO_jerarquiaNivel2, LISTA_jerarquiaNivel2);
//
//                listaJerarquia.put(NOMBRE_jerarquiaNivel2, SPFJerarquia2);
////				listaOrdenJerarquia.put(new Integer(2), SPFJerarquia2);
//                listaOrdenJerarquia.put(Integer.valueOf(2), SPFJerarquia2);
//
//                listaJerSistema.setCodigoDescripcion(1, NOMBRE_jerarquiaNivel2, TEXTO_jerarquiaNivel2);
//            }
//
//            if (CANTIDAD_NIVELES_JERARQUIA >= 3) {
//                // bloque3
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel3.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_jerarquiaNivel3 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel3.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_jerarquiaNivel3 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel3.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_jerarquiaNivel3 = valor;
//                }
//
//                SPFJerarquia SPFJerarquia3 = new SPFJerarquia(3, NOMBRE_jerarquiaNivel3, TEXTO_jerarquiaNivel3, LISTA_jerarquiaNivel3);
//
//                listaJerarquia.put(NOMBRE_jerarquiaNivel3, SPFJerarquia3);
////				listaOrdenJerarquia.put(new Integer(3), SPFJerarquia3);
//                listaOrdenJerarquia.put(Integer.valueOf(3), SPFJerarquia3);
//                listaJerSistema.setCodigoDescripcion(2, NOMBRE_jerarquiaNivel3, TEXTO_jerarquiaNivel3);
//            }
//
//            if (CANTIDAD_NIVELES_JERARQUIA >= 4) {
//                // bloque4
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel4.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_jerarquiaNivel4 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel4.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_jerarquiaNivel4 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel4.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_jerarquiaNivel4 = valor;
//                }
//
//                SPFJerarquia SPFJerarquia4 = new SPFJerarquia(4, NOMBRE_jerarquiaNivel4, TEXTO_jerarquiaNivel4, LISTA_jerarquiaNivel4);
//
//                listaJerarquia.put(NOMBRE_jerarquiaNivel4, SPFJerarquia4);
////				listaOrdenJerarquia.put(new Integer(4), SPFJerarquia4);
//                listaOrdenJerarquia.put(Integer.valueOf(4), SPFJerarquia4);
//                listaJerSistema.setCodigoDescripcion(3, NOMBRE_jerarquiaNivel4, TEXTO_jerarquiaNivel4);
//            }
//
//            if (CANTIDAD_NIVELES_JERARQUIA >= 5) {
//                // bloque5
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel5.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_jerarquiaNivel5 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel5.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_jerarquiaNivel5 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.nivel5.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_jerarquiaNivel5 = valor;
//                }
//
//                SPFJerarquia SPFJerarquia5 = new SPFJerarquia(5, NOMBRE_jerarquiaNivel5, TEXTO_jerarquiaNivel5, LISTA_jerarquiaNivel5);
//
//                listaJerarquia.put(NOMBRE_jerarquiaNivel5, SPFJerarquia5);
////				listaOrdenJerarquia.put(new Integer(5), SPFJerarquia5);
//                listaOrdenJerarquia.put(Integer.valueOf(5), SPFJerarquia5);
//                listaJerSistema.setCodigoDescripcion(4, NOMBRE_jerarquiaNivel5, TEXTO_jerarquiaNivel5);
//            }
//
//            // GF 26-04-2017 Nuevas Jerarquias Cencosud Peru
//            if (CANTIDAD_NIVELES_NEW_JERARQUIA >= 1) {
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel1.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_JERARQUIA_NIVEL1 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.new.jerarquia.nivel1.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_JERARQUIA_NIVEL1 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel1.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_JERARQUIA_NIVEL1 = valor;
//                }
//
//                SPFJerarquia nj1 = new SPFJerarquia(1, NOMBRE_JERARQUIA_NIVEL1, TEXTO_JERARQUIA_NIVEL1, LISTA_JERARQUIA_NIVEL1);
//
//                listaNewJerarquia.put(NOMBRE_JERARQUIA_NIVEL1, nj1);
////				listaNewOrdenJerarquia.put(new Integer(1), nj1);
//                listaNewOrdenJerarquia.put(Integer.valueOf(1), nj1);
//
//                listaNewJerSistema.setCodigoDescripcion(0, NOMBRE_JERARQUIA_NIVEL1, TEXTO_JERARQUIA_NIVEL1, true);
//
//            }
//
//            if (CANTIDAD_NIVELES_NEW_JERARQUIA >= 2) {
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel2.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_JERARQUIA_NIVEL2 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.new.jerarquia.nivel2.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_JERARQUIA_NIVEL2 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel2.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_JERARQUIA_NIVEL2 = valor;
//                }
//
//                SPFJerarquia nj2 = new SPFJerarquia(2, NOMBRE_JERARQUIA_NIVEL2, TEXTO_JERARQUIA_NIVEL2, LISTA_JERARQUIA_NIVEL2);
//
//                listaNewJerarquia.put(NOMBRE_JERARQUIA_NIVEL2, nj2);
////				listaNewOrdenJerarquia.put(new Integer(2), nj2);
//                listaNewOrdenJerarquia.put(Integer.valueOf(2), nj2);
//
//                listaNewJerSistema.setCodigoDescripcion(1, NOMBRE_JERARQUIA_NIVEL2, TEXTO_JERARQUIA_NIVEL2, true);
//
//            }
//
//            if (CANTIDAD_NIVELES_NEW_JERARQUIA >= 3) {
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel3.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_JERARQUIA_NIVEL3 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.new.jerarquia.nivel3.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_JERARQUIA_NIVEL3 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel3.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_JERARQUIA_NIVEL3 = valor;
//                }
//
//                SPFJerarquia nj3 = new SPFJerarquia(3, NOMBRE_JERARQUIA_NIVEL3, TEXTO_JERARQUIA_NIVEL3, LISTA_JERARQUIA_NIVEL3);
//
//                listaNewJerarquia.put(NOMBRE_JERARQUIA_NIVEL3, nj3);
////				listaNewOrdenJerarquia.put(new Integer(3), nj3);
//                listaNewOrdenJerarquia.put(Integer.valueOf(3), nj3);
//
//                listaNewJerSistema.setCodigoDescripcion(2, NOMBRE_JERARQUIA_NIVEL3, TEXTO_JERARQUIA_NIVEL3, true);
//
//            }
//
//            if (CANTIDAD_NIVELES_NEW_JERARQUIA >= 4) {
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel4.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_JERARQUIA_NIVEL4 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.new.jerarquia.nivel4.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_JERARQUIA_NIVEL4 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel4.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_JERARQUIA_NIVEL4 = valor;
//                }
//
//                SPFJerarquia nj4 = new SPFJerarquia(4, NOMBRE_JERARQUIA_NIVEL4, TEXTO_JERARQUIA_NIVEL4, LISTA_JERARQUIA_NIVEL4);
//
//                listaNewJerarquia.put(NOMBRE_JERARQUIA_NIVEL4, nj4);
////				listaNewOrdenJerarquia.put(new Integer(4), nj4);
//                listaNewOrdenJerarquia.put(Integer.valueOf(4), nj4);
//
//                listaNewJerSistema.setCodigoDescripcion(3, NOMBRE_JERARQUIA_NIVEL4, TEXTO_JERARQUIA_NIVEL4, true);
//
//            }
//
//            if (CANTIDAD_NIVELES_NEW_JERARQUIA >= 5) {
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel5.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_JERARQUIA_NIVEL5 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.new.jerarquia.nivel5.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_JERARQUIA_NIVEL5 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel5.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_JERARQUIA_NIVEL5 = valor;
//                }
//
//                SPFJerarquia nj5 = new SPFJerarquia(5, NOMBRE_JERARQUIA_NIVEL5, TEXTO_JERARQUIA_NIVEL5, LISTA_JERARQUIA_NIVEL5);
//
//                listaNewJerarquia.put(NOMBRE_JERARQUIA_NIVEL5, nj5);
////				listaNewOrdenJerarquia.put(new Integer(5), nj5);
//                listaNewOrdenJerarquia.put(Integer.valueOf(5), nj5);
//
//                listaNewJerSistema.setCodigoDescripcion(4, NOMBRE_JERARQUIA_NIVEL5, TEXTO_JERARQUIA_NIVEL5, true);
//
//            }
//
//            if (CANTIDAD_NIVELES_NEW_JERARQUIA >= 6) {
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel6.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_JERARQUIA_NIVEL6 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.new.jerarquia.nivel6.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_JERARQUIA_NIVEL6 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.new.jerarquia.nivel6.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_JERARQUIA_NIVEL6 = valor;
//                }
//
//                SPFJerarquia nj6 = new SPFJerarquia(6, NOMBRE_JERARQUIA_NIVEL6, TEXTO_JERARQUIA_NIVEL6, LISTA_JERARQUIA_NIVEL6);
//
//                listaNewJerarquia.put(NOMBRE_JERARQUIA_NIVEL6, nj6);
////				listaNewOrdenJerarquia.put(new Integer(6), nj6);
//                listaNewOrdenJerarquia.put(Integer.valueOf(6), nj6);
//
//                listaNewJerSistema.setCodigoDescripcion(5, NOMBRE_JERARQUIA_NIVEL6, TEXTO_JERARQUIA_NIVEL6, true);
//
//            }
//
//            // JVG 20/10/2010 Se modifica para agregar TPago
//
//            if (CANTIDAD_NIVELES_JERARQUIA_TPAGO >= 1) {
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.SPFJerarquiaTpago.nivel1.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_jerarquiaTpagoNivel1 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.SPFJerarquiaTpago.nivel1.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_jerarquiaTpagoNivel1 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.SPFJerarquiaTpago.nivel1.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_jerarquiaTpagoNivel1 = valor;
//                }
//
//                SPFJerarquia SPFJerarquiaTpago = new SPFJerarquia(1, NOMBRE_jerarquiaTpagoNivel1, TEXTO_jerarquiaTpagoNivel1,
//                        LISTA_jerarquiaTpagoNivel1);
//
//                listaJerarquiaTpago.put(NOMBRE_jerarquiaTpagoNivel1, SPFJerarquiaTpago);
////				listaOrdenJerarquiaTpago.put(new Integer(1), SPFJerarquiaTpago);
//                listaOrdenJerarquiaTpago.put(Integer.valueOf(1), SPFJerarquiaTpago);
//            }
//
//            if (CANTIDAD_NIVELES_JERARQUIA_TPAGO >= 2) {
//                // bloque2
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.jerarquiaTpago.nivel2.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_jerarquiaTpagoNivel2 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquiaTpago.nivel2.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_jerarquiaTpagoNivel2 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.jerarquiaTpago.nivel2.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_jerarquiaTpagoNivel2 = valor;
//                }
//
//                SPFJerarquia SPFJerarquiaTpago2 = new SPFJerarquia(2, NOMBRE_jerarquiaTpagoNivel2, TEXTO_jerarquiaTpagoNivel2,
//                        LISTA_jerarquiaTpagoNivel2);
//
//                listaJerarquiaTpago.put(NOMBRE_jerarquiaTpagoNivel2, SPFJerarquiaTpago2);
////				listaOrdenJerarquiaTpago.put(new Integer(2), SPFJerarquiaTpago2);
//                listaOrdenJerarquiaTpago.put(Integer.valueOf(2), SPFJerarquiaTpago2);
//            }
//
//            // JVG 20/10/2010 Se modifica para agregar TPago
//
//            if (CANTIDAD_NIVELES_JERARQUIA_VARIEDADWS >= 1) {
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.jerarquiaVariedad.nivel1.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_jerarquiaVariedadWSNivel1 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.jerarquiaVariedad.nivel1.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_jerarquiaVariedadWSNivel1 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.jerarquiaVariedad.nivel1.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_jerarquiaVariedadWSNivel1 = valor;
//                }
//
//                SPFJerarquia SPFJerarquiaVariedadWS = new SPFJerarquia(1, NOMBRE_jerarquiaVariedadWSNivel1,
//                        TEXTO_jerarquiaVariedadWSNivel1, LISTA_jerarquiaVariedadWSNivel1);
//
//                listaJerarquiaVariedadWS.put(NOMBRE_jerarquiaVariedadWSNivel1, SPFJerarquiaVariedadWS);
////				listaOrdenJerarquiaVariedadWS.put(new Integer(1), SPFJerarquiaVariedadWS);
//                listaOrdenJerarquiaVariedadWS.put(Integer.valueOf(1), SPFJerarquiaVariedadWS);
//            }
//
//            if (CANTIDAD_NIVELES_JERARQUIA_VARIEDADWS >= 2) {
//                // bloque2
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.jerarquiaVariedad.nivel2.variable");
//                if (spfParametros.validaValorParametro(valor)) {
//                    NOMBRE_jerarquiaVariedadWSNivel2 = valor;
//                }
//
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.jerarquiaVariedad.nivel2.texto");
//                if (spfParametros.validaValorParametro(valor)) {
//                    TEXTO_jerarquiaVariedadWSNivel2 = valor;
//                }
//                valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                        "adm.jerarquiaVariedad.nivel2.validacion");
//                if (spfParametros.validaValorParametro(valor)) {
//                    LISTA_jerarquiaVariedadWSNivel2 = valor;
//                }
//
//                SPFJerarquia SPFJerarquiaVariedad2 = new SPFJerarquia(2, NOMBRE_jerarquiaVariedadWSNivel2, TEXTO_jerarquiaVariedadWSNivel2,
//                        LISTA_jerarquiaVariedadWSNivel2);
//
//                listaJerarquiaVariedadWS.put(NOMBRE_jerarquiaVariedadWSNivel2, SPFJerarquiaVariedad2);
////				listaOrdenJerarquiaVariedadWS.put(new Integer(2), SPFJerarquiaVariedad2);
//                listaOrdenJerarquiaVariedadWS.put(Integer.valueOf(2), SPFJerarquiaVariedad2);
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.java.format.date");
//            if (spfParametros.validaValorParametro(valor)) {
//                JAVA_FORMAT_DATE = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.java.format.time");
//            if (spfParametros.validaValorParametro(valor)) {
//                JAVA_FORMAT_TIME = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.java.format.timestamp");
//            if (spfParametros.validaValorParametro(valor)) {
//                JAVA_FORMAT_TIMESTAMP = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.general.caracterSaltoLinea.original");
//            if (spfParametros.validaValorParametro(valor)) {
//                SALTO_DE_LINEA_ACTUAL = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.general.caracterSaltoLinea.reemplazo");
//            if (spfParametros.validaValorParametro(valor)) {
//                SALTO_DE_LINEA = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.valorDefault.prorateo");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_PRORATEO_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.valorDefault.prioridad");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_PRIORIDAD_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.valorDefault.acumula");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_ACUMULA_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.valorDefault.tipoProm");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_TIPOMANUAL = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.validacion.nombreListaPagos");
//            if (spfParametros.validaValorParametro(valor)) {
//                NOMBRE_LISTA_PAGOS = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.reportes.listaReportesPersonalizados");
//            if (spfParametros.validaValorParametro(valor)) {
//                LISTA_REPORTES_PERSONALIZADOS = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.promo.formatoACE");
//            if (spfParametros.validaValorParametro(valor)) {
//                exportacionFormatoACE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.cambioProrateo");
//            if (spfParametros.validaValorParametro(valor)) {
//                seActivaCambioDeprorrateo = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.pasarVigente");
//            if (spfParametros.validaValorParametro(valor)) {
//                ponerAVigenteDesdeEditorPromociones = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.java.nombreClaseServicioExterno");
//            if (spfParametros.validaValorParametro(valor)) {
//                NOMBRE_CLASE_MENSAJE_EXTERNO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.numDiasAvisoVencimiento");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIAS_AVISO_VENCIMIENTO = (Integer.valueOf(valor)).intValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.remitente");
//            if (spfParametros.validaValorParametro(valor)) {
//                nombreDelEnviadorCorreo = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.stopPromo.activo");
//            if (spfParametros.validaValorParametro(valor)) {
//                mailStopPromoEnabled = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.stopPromo.subject");
//            if (spfParametros.validaValorParametro(valor)) {
//                mailStopPromoSubject = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.stopPromo.mensaje");
//            if (spfParametros.validaValorParametro(valor)) {
//                mailStopPromoMessage = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.stopPromo.remitente");
//            if (spfParametros.validaValorParametro(valor)) {
//                mailStopPromoFrom = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.tipoEjecucion");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarOpcionTipoEjecucion = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.validacion.pmm.ActivaAlGrabarPromocion");
//            if (spfParametros.validaValorParametro(valor)) {
//                validacionPMMActivaAlGrabarPromocion = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.promo.parcialEnabled");
//            if (spfParametros.validaValorParametro(valor)) {
//                generaArchivoParcialEnabled = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.promo.ApendFileEnabled");
//            if (spfParametros.validaValorParametro(valor)) {
//                generaArchivoFullConAppend = valor.equals("true");
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.promo.ApendFileTmpExt");
//            if (spfParametros.validaValorParametro(valor)) {
//                generaArchivoFullConAppendExt = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivos.promo.activarWSPromoFull");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarWSPromoFull = valor.equals("true");
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.validacion.pmm.buscaProducto");
//            if (spfParametros.validaValorParametro(valor)) {
//                buscaProductoPMM = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.valorDefault.orderBy");
//            if (spfParametros.validaValorParametro(valor)) {
//                orderByPromociones = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.activePromo.activo");
//            if (spfParametros.validaValorParametro(valor)) {
//                mailActivePromoEnabled = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.activePromo.subject");
//            if (spfParametros.validaValorParametro(valor)) {
//                mailActivePromoSubject = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.activePromo.mensaje");
//            if (spfParametros.validaValorParametro(valor)) {
//                mailActivePromoMessage = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.activePromo.remitente");
//            if (spfParametros.validaValorParametro(valor)) {
//                mailActivePromoFrom = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activar.pasarVigenteDetenida");
//            if (spfParametros.validaValorParametro(valor)) {
//                ponerAVigenteDetenidaDesdeEditorPromociones = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.redondeoComercial");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarRedondeoComercial = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cargaCliente.doCommit");
//            if (spfParametros.validaValorParametro(valor)) {
//                COMMIT_CARGA_CLIENTES = (Long.valueOf(valor)).longValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivos.cliente.nombParcialInclSeg");
//            if (spfParametros.validaValorParametro(valor)) {
//                nombArchParcialClienteInclSeg = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.opcionCondBenef");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarCondBenef = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.matriz.xml.dir");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_MATRIZ_XML = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.acumulableR");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarAcumulableR = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.login.esquemaCifrado");
//            if (spfParametros.validaValorParametro(valor)) {
//                esquemaCifrado = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.general.classpath");
//            if (spfParametros.validaValorParametro(valor)) {
//                classpathAmbiente = valor;
//            }
//
//            // actualiza fecha carteles
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.UpdateFechaPromocionCarteles");
//            if (spfParametros.validaValorParametro(valor)) {
//                UpdateFechaPromocionCarteles = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.fechaUltEnvio");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaFechaUltEnvio = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.envioTienda");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaEnvioTienda = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.detenerTurbo");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaDetenerTurbo = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.redefinir");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaRedefinir = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.barra.mostrar.prorrateoXCentroDeCosto");
//            if (spfParametros.validaValorParametro(valor)) {
//                mostrarProrrateoXCentroDeCosto = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.barra.mostrar.prorrateoManual");
//            if (spfParametros.validaValorParametro(valor)) {
//                mostrarProrrateoManual = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.barra.mostrar.textosBoleta");
//            if (spfParametros.validaValorParametro(valor)) {
//                mostrarTextosBoleta = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.barra.mostrar.localesDetenidosPromo");
//            if (spfParametros.validaValorParametro(valor)) {
//                mostrarLocalesDetenidosPromo = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.barra.mostrar.stockAsocPromo");
//            if (spfParametros.validaValorParametro(valor)) {
//                mostrarStockAsocPromo = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.ftpearPromoParcial");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarFtpearPromoParcial = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.ftpearPromoFull");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarFtpearPromoFull = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.matriz.maxFilas");
//            if (spfParametros.validaValorParametro(valor)) {
//                MATRIX_MAX_FILAS = (Integer.valueOf(valor)).intValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.matriz.maxCols");
//            if (spfParametros.validaValorParametro(valor)) {
//                MATRIX_MAX_COLS = (Integer.valueOf(valor)).intValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.diasInactivaPasaHistorico");
//            if (spfParametros.validaValorParametro(valor)) {
//                diasInactivaPasaHistorico = (Long.valueOf(valor)).longValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activar.ftp.msegsEntreFullParciales");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarFtpMsegsEntreFullParciales = (Long.valueOf(valor)).longValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activar.transmisionXMLexterna");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarTransmisionXMLexterna = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cargaListaDesc.doCommit");
//            if (spfParametros.validaValorParametro(valor)) {
//                COMMIT_LISTA_DESCUENTOS = (Long.valueOf(valor)).longValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.promo.fileNameFmt");
//            if (spfParametros.validaValorParametro(valor)) {
//                fileNameFmt = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.promo.dirRespaldo");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_RESPALDO = valor;
//            }
//
//            //
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivos.promo.reducirAtribsXmlEnFile");
//            if (spfParametros.validaValorParametro(valor)) {
//                reducirAtribsXmlEnFile = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivos.promo.reducirAtribsXmlEnFile_CONDVALDESC");
//            if (spfParametros.validaValorParametro(valor)) {
//                reducirAtribsXmlEnFile_CONDVALDESC = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivos.cliente.dirGeneracionConsola");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_ARCHIVOS_GENERADOS_CLIENTES_CONSOLA = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.bd.activarCambioDBdefecto");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarCambioDBdefecto = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.promo.respaldoEnabled");
//            if (spfParametros.validaValorParametro(valor)) {
//                generaArchivoRespaldoEnabled = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.listaDesc.archivo.incluyeDescripcion");
//            if (spfParametros.validaValorParametro(valor)) {
//                listaDescArchivoIncluyeDescripcion = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.archivoCRM");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarArchivoCRM = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.listaDesc.mostrarRedComercial");
//            if (spfParametros.validaValorParametro(valor)) {
//                listaDescMostrarRedComercial = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.promo.empresa");
//            if (spfParametros.validaValorParametro(valor)) {
//                empresa = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.promo.instancia");
//            if (spfParametros.validaValorParametro(valor)) {
//                instancia = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.jerarquia.mostrarJerarquiaVars");
//            if (spfParametros.validaValorParametro(valor)) {
//                mostrarJerarquiaVars = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.jerarquia.jerarquiaSku.validacion");
//            if (spfParametros.validaValorParametro(valor)) {
//                jerarquiaSku = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.jerarquia.jerarquiaProd.validacion");
//            if (spfParametros.validaValorParametro(valor)) {
//                jerarquiaProd = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.precioAfecto");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarPrecioAfecto = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.valorDefault.precioAfecto");
//            if (spfParametros.validaValorParametro(valor)) {
//                valorDefaultPrecioAfecto = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.prefijoCodCupon");
//            if (spfParametros.validaValorParametro(valor)) {
//                promFuturasCuponSeriadoPrefijoCodCupon = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.general.tipoValIdCliente");
//            if (spfParametros.validaValorParametro(valor)) {
//                tipoValIdCliente = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.activarEnCaja");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarEnCaja = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.acumulableO");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarAcumulableO = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.rolCartelesCreaCampanias");
//            if (spfParametros.validaValorParametro(valor)) {
//                rolCartelesCreaCampanias = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.maxDiasCartelImportar");
//            if (spfParametros.validaValorParametro(valor)) {
//                maxDiasCartelImportar = Integer.parseInt(valor);
//                ;
//            }
//
////			valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
////					"adm.carteles.tipoServiciosExternosCarteles");
////			if (spfParametros.validaValorParametro(valor)) {
////				tipoServiciosExternosCarteles = valor;
////				DAOFactory.dbFunCartel = DbFunctionsFactoryCartel.getDbFunctionsCartel();
////			}
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.dir");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_CARTELES = valor;
//            }
//
//            // directorio cupones
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cupon.dir");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_CUPON = valor;
//            }
//
//            //
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.creditoPor");
//            if (spfParametros.validaValorParametro(valor)) {
//                CREDITO_POR = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.txtCartelPrecioNormal");
//            if (spfParametros.validaValorParametro(valor)) {
//                txtCartelPrecioNormal = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.txtCartelPrecioOferta");
//            if (spfParametros.validaValorParametro(valor)) {
//                txtCartelPrecioOferta = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.txtCartelSignoMoneda");
//            if (spfParametros.validaValorParametro(valor)) {
//                txtCartelSignoMoneda = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.muestraNombreEnEditorCartel");
//            if (spfParametros.validaValorParametro(valor)) {
//                muestraNombreEnEditorCartel = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.validarStockAlGenerarCarteles");
//            if (spfParametros.validaValorParametro(valor)) {
//                validarStockAlGenerarCarteles = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.utilizarWorkflow");
//            if (spfParametros.validaValorParametro(valor)) {
//                utilizarWorkflow = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.utilizarWorkflowDetenerPromo");
//            if (spfParametros.validaValorParametro(valor)) {
//                utilizarWorkflowDetenerPromo = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.barra.mostrar.marcaTarjBanc");
//            if (spfParametros.validaValorParametro(valor)) {
//                mostrarMarcaTarjBanc = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // public static boolean admGeneraXMLTarjetasBancarias = false;
//            // public static boolean admGeneraXMLPromocionesFuturas = false;
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.GeneraXML.TarjetasBancarias");
//            if (spfParametros.validaValorParametro(valor)) {
//                admGeneraXMLTarjetasBancarias = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.GeneraXML.PromocionesFuturas");
//            if (spfParametros.validaValorParametro(valor)) {
//                admGeneraXMLPromocionesFuturas = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.GeneraXML.RangoPreciosSRX");
//            if (spfParametros.validaValorParametro(valor)) {
//                admGeneraXMLRangoPreciosSRX = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // cantidadRegistrosCommitCupones
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "cantidadRegistrosCommitCupones");
//            if (spfParametros.validaValorParametro(valor)) {
//                cantidadRegistrosCommitCupones = Integer.parseInt(valor); // (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.GeneraXML.PrmSiebelDet");
//            if (spfParametros.validaValorParametro(valor)) {
//                admGeneraXMLPrmSiebelDet = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "cantidadRegistrosDevueltos");
//            if (spfParametros.validaValorParametro(valor)) {
//                cantidadRegistrosDevueltos = Integer.parseInt(valor); // (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.Genera7Flags");
//            if (spfParametros.validaValorParametro(valor)) {
//                admGenera7Flags = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // ------------------------------------------------
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.activarModificarCarteles");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarModificarCarteles = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.activar");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarModuloCarteles = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.activarTiendasCarteles");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarTiendasCarteles = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.redefPromoActualizaCodPromCartel");
//            if (spfParametros.validaValorParametro(valor)) {
//                redefPromoActualizaCodPromCartel = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.borrarPromoBorraCartelAsoc");
//            if (spfParametros.validaValorParametro(valor)) {
//                borrarPromoBorraCartelAsoc = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.grabarJerarquiaCartel");
//            if (spfParametros.validaValorParametro(valor)) {
//                grabarJerarquiaCartel = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.filtrarPorJerarquiaCartel");
//            if (spfParametros.validaValorParametro(valor)) {
//                filtrarPorJerarquiaCartel = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.cantMaxFiltroCarteles");
//            if (spfParametros.validaValorParametro(valor)) {
//                cantMaxFiltroCarteles = Integer.parseInt(valor);
//            }
//
//            // ----------------------------------------
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.activarCartelesElectro");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarCartelesElectro = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.aliasBdAtribsCartel");
//            if (spfParametros.validaValorParametro(valor)) {
//                aliasBdAtribsCartel = valor;
//
//            }
//
//            // ---------------------------------------
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.activeCarteles.activo");
//            if (spfParametros.validaValorParametro(valor)) {
//                mailActiveCartelesEnabled = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cantidad.Registros.Entrega.Producto");
//            if (spfParametros.validaValorParametro(valor)) {
//                cantidadRegistrosEntregaProducto = Integer.parseInt(valor);
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.genera.tipoprom.activo");
//            if (spfParametros.validaValorParametro(valor)) {
//                generaTipoPromXMLEnabled = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // public static boolean generaSPlanesEXT = false;
//            //
//            // public static String SPlanesEXTConnection = "basica";
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.genera.splanesEXT.activo");
//            if (spfParametros.validaValorParametro(valor)) {
//                generaSPlanesEXT = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.splanesEXT.conexionBD");
//            if (spfParametros.validaValorParametro(valor)) {
//                splanesConnEXT = valor;
//
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.convenio.dirGeneracion");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_ARCHIVOS_GENERADOS_CONVENIO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.garantiaExtendida.excluirMarcas");
//            if (spfParametros.validaValorParametro(valor)) {
//                garantiaExtendidaExcluirMarcas = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.garantiaExtendida.excluirMarcas.codValid");
//            if (spfParametros.validaValorParametro(valor)) {
//                garantiaExtendidaExcluirMarcasCodValid = valor;
//
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.convenio.prefijotarjeta");
//            if (spfParametros.validaValorParametro(valor)) {
//                CONVENIO_PREFIJO_TARJETA = valor;
//
//            }
//
//            // JVG 15/09/2010 Agrego parametro FLAG43
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.clientes.activaFlag43");
//            if (spfParametros.validaValorParametro(valor)) {
//                CLIENTES_ACTIVAFLAG43 = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // JVG 21/09/2010
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "ext.ws.cs.url");
//            if (spfParametros.validaValorParametro(valor)) {
//                EXT_WS_TABLAS_ADICIONALES = valor;
//
//            }
//
//            // JVG 08/10/2010
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "empresa.unidadNegocio");
//            if (spfParametros.validaValorParametro(valor)) {
//                EMPRESA_UNIDAD_NEGOCIO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "empresa.directorioSalida");
//            if (spfParametros.validaValorParametro(valor)) {
//                EMPRESA_DIRECTORIO_SALIDA = valor;
//            }
//
//            // JVG AGREGADO PARA SABER EN QUE PAIS ESTA LA APP
//            // EJEMPLO CL
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "empresa.pais");
//            if (spfParametros.validaValorParametro(valor)) {
//                EMPRESA_PAIS = valor;
//            }
//            // EJEMPLO chl
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "empresa.pais2");
//            if (spfParametros.validaValorParametro(valor)) {
//                EMPRESA_PAIS_2 = valor;
//            }
//
//            // EJEMPLO super
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "empresa.unidadNegocio2");
//            if (spfParametros.validaValorParametro(valor)) {
//                EMPRESA_UNIDAD_NEGOCIO_2 = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.genera.cs.locales");
//            if (spfParametros.validaValorParametro(valor)) {
//                generaLocalesXMLCs = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.genera.cs.planes");
//            if (spfParametros.validaValorParametro(valor)) {
//                generaPlanesXMLCs = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activarFiltroLocal");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarFiltroLocal = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.generaAtribValor");
//            if (spfParametros.validaValorParametro(valor)) {
//                generaAtribValor = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activarCamposExtrasRol");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarCamposExtrasRol = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activarCamposExtrasUsuario");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarCamposExtrasUsuario = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.useLDAPValidation");
//            if (spfParametros.validaValorParametro(valor)) {
//                useLDAPValidation = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "ext.ws.simulacion");
//            if (spfParametros.validaValorParametro(valor)) {
//                EXT_WS_SIMULACION = valor;
//
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.prefijoCopiaPromo");
//            if (spfParametros.validaValorParametro(valor)) {
//                PREFIJO_COPIA_PROMO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.filtroListaPromActivar");
//            if (spfParametros.validaValorParametro(valor)) {
//                filtroListaPromActivar = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.filtroListaPromTipo");
//            if (spfParametros.validaValorParametro(valor)) {
//                filtroListaPromTipo = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.filtroListaPromCampo");
//            if (spfParametros.validaValorParametro(valor)) {
//                filtroListaPromCampo = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.cantidadMaximaParCondBenef");
//            if (spfParametros.validaValorParametro(valor)) {
//                cantidadMaximaParCondBenef = Integer.parseInt(valor);
//            }
//
//            // JVG 13/01/2011 AGREGADO PARA SOPORTAR FILTROS DE CARACTERES
//            // ESPECIALES
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.activarFiltroCaracteresEspeciales");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarFiltroCaracteresEspeciales = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.filtroCaracteresABuscar");
//            if (spfParametros.validaValorParametro(valor)) {
//                filtroCaracteresABuscar = valor;
//
//            }
//
////			valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.filtroCaracteresAReemplazar");
////			if (spfParametros.validaValorParametro(valor)) {
////				filtroCaracteresAReemplazar = valor;
////
////				if (filtroCaracteresABuscar != null) {
////					if (filtroCaracteresABuscar.length() > filtroCaracteresAReemplazar.length()) {
////						filtroCaracteresAReemplazar = UtilsString.rellenaBlanco(filtroCaracteresAReemplazar,
////								filtroCaracteresABuscar.length());
////					}
////				}
////
////			}
//
//            // JVG 26/01/2011 AGREGADO PARA SOPORTAR FILTROS DE CARACTERES
//            // ESPECIALES en WS
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.activarFiltroCaracteresEspecialesWS");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarFiltroCaracteresEspecialesWS = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.filtroCaracteresABuscarWS");
//            if (spfParametros.validaValorParametro(valor)) {
//                filtroCaracteresABuscarWS = valor;
//
//            }
//
////			valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.filtroCaracteresAReemplazarWS");
////			if (spfParametros.validaValorParametro(valor)) {
////				filtroCaracteresAReemplazarWS = valor;
////
////				if (filtroCaracteresABuscarWS != null) {
////					if (filtroCaracteresABuscarWS.length() > filtroCaracteresAReemplazarWS.length()) {
////						filtroCaracteresAReemplazarWS = UtilsString.rellenaBlanco(filtroCaracteresAReemplazarWS,
////								filtroCaracteresABuscarWS.length());
////					}
////				}
////
////			}
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "dir.archivos.teradata");
//            if (spfParametros.validaValorParametro(valor)) {
//                RUTA_ARCHIVOS_TERADATA = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "dir.archivos.excelmemo");
//            if (spfParametros.validaValorParametro(valor)) {
//                RUTA_ARCHIVOS_EXCEL_MEMO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "teradata.use.prod.list");
//            if (spfParametros.validaValorParametro(valor)) {
//                TERADATA_USE_PROD_LIST = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.cantidad.prioridad");
//            if (spfParametros.validaValorParametro(valor)) {
//                CANTIDAD_CARTELES_PRIORIDAD = Integer.parseInt(valor); // (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.diasPasaHistoricoCupones");
//            if (spfParametros.validaValorParametro(valor)) {
//                diasPasaHistoricoCupones = (Long.valueOf(valor)).longValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.activaIdentificacionCliente");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaIndentificacionCliente = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.tipoFmtCodCupon");
//            if (spfParametros.validaValorParametro(valor)) {
//                tipoFmtCodCupon = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaLupaWsConsVar");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaLupaWsConsVar = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaNuevaLupa");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaNuevaLupa = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.procesaListaSkuPlu");
//            if (spfParametros.validaValorParametro(valor)) {
//                procesaListaSkuPlu = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.procesaDatosProducto");
//            if (spfParametros.validaValorParametro(valor)) {
//                procesaDatosProducto = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.tarjetas.dirInterfazCargaTarjetas");
//            if (spfParametros.validaValorParametro(valor)) {
//                dirInterfazCargaTarjetas = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.tarjetas.dirGenArchConfigTarjetas");
//            if (spfParametros.validaValorParametro(valor)) {
//                dirGenArchConfigTarjetas = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.actEditHtmlCupSer");
//            if (spfParametros.validaValorParametro(valor)) {
//                actEditHtmlCupSer = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "empresa.unidadNegocio.codInt");
//            if (spfParametros.validaValorParametro(valor)) {
//                EMPRESA_UNIDAD_NEGOCIO_INT = Integer.parseInt(valor);
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.activaFuncExtra");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaFuncExtra = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.tcp.tipoInterfaz");
//            if (spfParametros.validaValorParametro(valor)) {
//                tipoInterfazTCP = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.GeneraXML.PromocionesFuturas");
//            if (spfParametros.validaValorParametro(valor)) {
//                admGeneraXMLPromocionesFuturas = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.GeneraXML.TasasDiferenciadas");
//            if (spfParametros.validaValorParametro(valor)) {
//                admGeneraXMLTasasDiferenciadas = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.GeneraXML.FormatoCuponCSPE");
//            if (spfParametros.validaValorParametro(valor)) {
//                admGeneraFormatoCuponCSPE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.CS.usarPrefijoCuponExternoCS");
//            if (spfParametros.validaValorParametro(valor)) {
//                usarPrefijoCuponExternoCS = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.CS.prefijoCuponExternoCS");
//            if (spfParametros.validaValorParametro(valor)) {
//                prefijoCuponExternoCS = Integer.parseInt(valor); // (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.CS.cantiadRegistrosCuponExternoCS");
//            if (spfParametros.validaValorParametro(valor)) {
//                cantiadRegistrosCuponExternoCS = Integer.parseInt(valor); // (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.WS_CSHCCL_Tienda");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CSHCCL_Tienda = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.WS_CSHCCL_consultarArticulos");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CSHCCL_consultarArticulos = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.WS_CSHCCL_consultarEANS");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CSHCCL_consultarEANS = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.WS_CSHCCL_Marcas");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CSHCCL_Marcas = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.WS_CSHCCL_Grupo");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CSHCCL_Grupo = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.WS_CSHCCL_consultaPaises");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CSHCCL_consultaPaises = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.WS_CSHCCL_consultaProveedor");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CSHCCL_consultaProveedor = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.WS_CSHCCL_Rubro");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CSHCCL_Rubro = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.WS_CSHCCL_Seccion");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CSHCCL_Seccion = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.WS_CSHCCL_Subrubro");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CSHCCL_Subrubro = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.WS_CSHCCL_UM");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CSHCCL_UM = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.maxLargoTextoCuponSer");
//            if (spfParametros.validaValorParametro(valor)) {
//                maxLargoTextoCuponSer = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.maxLargoTextoCuponSerHtml");
//            if (spfParametros.validaValorParametro(valor)) {
//                maxLargoTextoCuponSerHtml = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.GeneraXML.tagCuponDet");
//            if (spfParametros.validaValorParametro(valor)) {
//                tagCuponDetr = Boolean.valueOf(valor).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.flejes.tipoInterfazFlejes");
//            if (spfParametros.validaValorParametro(valor)) {
//                tipoInterfazFlejes = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.simulador.simulaClcompanyCode");
//            if (spfParametros.validaValorParametro(valor)) {
//                simulaClcompanyCode = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.simulador.simulaClretailStoreID");
//            if (spfParametros.validaValorParametro(valor)) {
//                simulaClretailStoreID = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivos.promo.activarWSPromoParcial");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarWSPromoParcial = Boolean.valueOf(valor).booleanValue();
//
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.rebajas.rolAdministrador");
//            if (spfParametros.validaValorParametro(valor)) {
//                rolAdministrador = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.rebajas.codTipCup");
//            if (spfParametros.validaValorParametro(valor)) {
//                codTipCup = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.tagExternoReqMotorProm");
//            if (spfParametros.validaValorParametro(valor)) {
//                tagExternoReqMotorProm = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.actTagCerrTagObli");
//            if (spfParametros.validaValorParametro(valor)) {
//                actTagCerrTagObli = Boolean.valueOf(valor).booleanValue();
//            }
//            // valor =
//            // ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,"adm.promo.activar.usuarioModifica");
//            // if (spfParametros.validaValorParametro(valor)){
//            // activaUsuarioModifica = (Boolean.valueOf(valor)).booleanValue();
//            // }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.ws.urlAttachmentWs");
//            if (spfParametros.validaValorParametro(valor)) {
//                urlAttachmentWs = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.tcp.WS_Tcp_actualizaCabecera");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_Tcp_actualizaCabecera = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.tcp.WS_Tcp_actualizacionMontoMaximo");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_Tcp_actualizacionMontoMaximo = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.tcp.WS_Tcp_actualizacionVecesUtilizadas");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_Tcp_actualizacionVecesUtilizadas = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.tcp.WS_Tcp_actualizaMontosUtilizados");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_Tcp_actualizaMontosUtilizados = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.tcp.WS_Tcp_crearCabecera");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_Tcp_crearCabecera = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.tcp.WS_Tcp_deleteTcp");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_Tcp_deleteTcp = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.tcp.WS_Tcp_insercionCliente");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_Tcp_insercionCliente = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.tcp.WS_Tcp_recuperacionCabezera");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_Tcp_recuperacionCabezera = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.tcp.WS_Tcp_recuperacionMasivaCabeceras");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_Tcp_recuperacionMasivaCabeceras = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.tcp.WS_Tcp_recuperaDetalle");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_Tcp_recuperaDetalle = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.flejes");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_flejes = valor;
//            }
//            // -----
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.diasAMantenerCarteles");
//            if (spfParametros.validaValorParametro(valor)) {
//                // diasAMantenerCarteles = Integer.parseInt(valor); // (Boolean.valueOf(valor)).booleanValue();
//                diasAMantenerCarteles = valor;
//            }
//
//            // tablaProductosActivos
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.tablaProductosActivos");
//            if (spfParametros.validaValorParametro(valor)) {
//                tablaProductosActivos = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.rebajas.prefCodCupon");
//            if (spfParametros.validaValorParametro(valor)) {
//                prefCodCupon = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cuponSimple.maxLargoTextoCuponSimple");
//            if (spfParametros.validaValorParametro(valor)) {
//                maxLargoTextoCuponSimple = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cuponSimple.maxLargoTextoCuponSimpleHtml");
//            if (spfParametros.validaValorParametro(valor)) {
//                maxLargoTextoCuponSimpleHtml = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.actMaxVecTipCup");
//            if (spfParametros.validaValorParametro(valor)) {
//                actMaxVecTipCup = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.monitoreoTienda.activaSoloOpcionConsultaUnaPromo");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaSoloOpcionConsultaUnaPromo = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.monitoreoTienda.activarSoloRadioButtonEnvioTodos");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarSoloRadioButtonEnvioTodos = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.reportes.dirExcelSODICH");
//            if (spfParametros.validaValorParametro(valor)) {
//                dirExcelSODICH = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.monitoreoTienda.activaSoloOpcionConsultaUnaPromo2");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaSoloOpcionConsultaUnaPromo2 = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.monitoreoTienda.activarSoloRadioButtonEnvioTodos2");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarSoloRadioButtonEnvioTodos2 = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.monitoreoTienda.activarAgruparMonitoreoPromoXlocal");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarAgruparMonitoreoPromoXlocal = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.tcp.WS_Tcp_insertMasivo");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_Tcp_insertMasivo = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.falanet.activarConeccionExtPortal");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarConeccionExtPortal = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.mostrartNombreUsuarioListaProm");
//            if (spfParametros.validaValorParametro(valor)) {
//                mostrartNombreUsuarioListaProm = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activar.activaCierreEditorClausula");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaCierreEditorClausula = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.general.codVariableLocal");
//            if (spfParametros.validaValorParametro(valor)) {
//                codVariableLocal = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.activa.monitoreotienda.detener");
//            if (spfParametros.validaValorParametro(valor)) {
//                monitoreotiendaDetener = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaValEditorClauCodEasy");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaValEditorClauCodEasy = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activaMuestraCodEasySinCero");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaMuestraCodEasySinCero = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaFormateoTextArea");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaFormateoTextArea = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaBusqPromKeySensitive");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaBusqPromKeySensitive = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activaValidacionBorrarPromocion");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaValidacionBorrarPromocion = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.general.separadorCsvExcel");
//            if (spfParametros.validaValorParametro(valor)) {
//                separadorCsvExcel = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaEditorLimite");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaEditorLimite = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.leerJerarquiaDeTabla");
//            if (spfParametros.validaValorParametro(valor)) {
//                leerJerarquiaDeTabla = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.ActivaListadoAtributoExtraPromocion");
//            if (spfParametros.validaValorParametro(valor)) {
//                ActivaListadoAtributoExtraPromocion = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.ActivaListadoAtributoExtraPromocionDet");
//            if (spfParametros.validaValorParametro(valor)) {
//                ActivaListadoAtributoExtraPromocionDet = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.ActivaMostrarCodigoInterno");
//            if (spfParametros.validaValorParametro(valor)) {
//                ActivaMostrarCodigoInterno = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.ActivaMostrarBeneficiosBoleta");
//            if (spfParametros.validaValorParametro(valor)) {
//                ActivaMostrarBeneficiosBoleta = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.ActivaSeparacionArchivos");
//            if (spfParametros.validaValorParametro(valor)) {
//                ActivaSeparacionArchivos = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaEnvioMailCargaBd");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaEnvioMailCargaBd = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activaBusquedaPorNombreUsuario");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaBusquedaPorNombreUsuario = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaJustificado");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaJustificado = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activaEditorSorSorteoPeriodo");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaEditorSorSorteoPeriodo = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaMoverPromocion");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaMoverPromocion = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaFormateoComillas");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaFormateoComillas = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activaGeneraArchivoSimulador");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaGeneraArchivoSimulador = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaNombreEnCorreo");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaNombreEnCorreo = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.usadoEnCondicionYBeneficio");
//            if (spfParametros.validaValorParametro(valor)) {
//                usadoEnCondicionYBeneficio = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.muestraAtrdCodWs");
//            if (spfParametros.validaValorParametro(valor)) {
//                muestraAtrdCodWs = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaProrrateoEnLista");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaProrrateoEnLista = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaTcsVecesCliente");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaTcsVecesCliente = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.numMaximoRegistroGeneraXMLHijo");
//            if (spfParametros.validaValorParametro(valor)) {
//
//                numMaximoRegistroGeneraXMLHijo = Integer.parseInt(valor);
//
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.numMaximoRegistroClienteFlag");
//            if (spfParametros.validaValorParametro(valor)) {
//
//                numMaximoRegistroClienteFlag = Integer.parseInt(valor);
//
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activaPasoHistoricoCuponesTodos");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaPasoHistoricoCuponesTodos = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaPromLimGeografica");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaPromLimGeografica = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.destinatarioCorreoSp");
//            if (spfParametros.validaValorParametro(valor)) {
//                DESTINATARIO_CORREO_SP = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.codigoCorreoSp");
//            if (spfParametros.validaValorParametro(valor)) {
//                CODIGO_CORREO_SP = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.activaEstructuraGenericaCarteles");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaEstructuraGenericaCarteles = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.activaCargaOportunidadUnica"); // fach2013-54
//            if (spfParametros.validaValorParametro(valor)) {
//                activaCargaOportunidadUnica = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.activaCamposPrecioNormalUnitario"); // fach2013-81
//            if (spfParametros.validaValorParametro(valor)) {
//                activaCamposPrecioNormalUnitario = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.ActivaGeneraFullCliente");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_GENERA_FULL_CLIENTE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.siebel.DIR_ERRORES_SIEBEL_DETALLE");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIR_ERRORES_SIEBEL_DETALLE = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.valorPesosPorPuntos");
//            if (spfParametros.validaValorParametro(valor)) {
//                valorPesosPorPuntos = Integer.parseInt(valor);
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.siebel.activaProcecAlm");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_PROCEC_ALM = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.activaAtributoCaeEnCarteles");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaAtributoCaeEnCarteles = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.numCantidadListaComunicado");
//            if (spfParametros.validaValorParametro(valor)) {
//                CANTIDAD_LISTADO_COMUNICADO = (Integer.valueOf(valor)).intValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.muestraCodigoYDescripcion");
//            if (spfParametros.validaValorParametro(valor)) {
//                MUESTRA_CODIGO_Y_DESCRIPCION = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaGeneraPrmDescrip");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_GENERA_PRMDESCRIP = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activaSeguirCodigosJerarquiasConValidacion");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaSeguirCodigosJerarquiasConValidacion = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaFutPromLimiteDet");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_FUT_PROM_LIMITE_DET = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.muestraGeneraFullCliente");
//            if (spfParametros.validaValorParametro(valor)) {
//                MUESTRA_GENERA_FULL_CLIENTE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cartel.anchoDivCartel");
//            if (spfParametros.validaValorParametro(valor)) {
//                ANCHO_DIV_CARTEL = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.siebel.destinatarioCorreoSiebel");
//            if (spfParametros.validaValorParametro(valor)) {
//                DESTINATARIO_CORREO_SIEBEL = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.tcp.activaBorrarTcp");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_BORRAR_TCP = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaPromMem");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_PROM_MEM = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activaFormateoBusquedaVariable");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_FORMATEO_BUSQUEDA_VARIABLE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cartel.tipoCartelLLamaFuncionSrx");
//            if (spfParametros.validaValorParametro(valor)) {
//                tipoCartelLLamaFuncionSrx = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.MUESTRA_NOMBRE_USUARIO_REGLA");
//            if (spfParametros.validaValorParametro(valor)) {
//                MUESTRA_NOMBRE_USUARIO_REGLA = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cupon.REEMPLAZA_CAR_CUP_DESDE");
//            if (spfParametros.validaValorParametro(valor)) {
//                REEMPLAZA_CAR_CUP_DESDE = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cupon.REEMPLAZA_CAR_CUP_HASTA");
//            if (spfParametros.validaValorParametro(valor)) {
//                REEMPLAZA_CAR_CUP_HASTA = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cupon.activaCodMediano");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_COD_MEDIANO = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.agrupaLocales");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaAgrupaLocales = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.qr.rutaImagenQr");
//            if (spfParametros.validaValorParametro(valor)) {
//                RUTA_IMAGEN_QR = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaParcialListDesc");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_PARCIAL_LIST_DESC = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.qr.urlWSQRfala");
//            if (spfParametros.validaValorParametro(valor)) {
//                urlWSQRfala = valor;
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.aud.activaAuditoria");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_AUDITORIA = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.activa.cupon");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_CUPON = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.activa.activa_fecha_editable");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_FECHA_EDITABLE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // LISTA TIENDA RIPLEY
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.ListatiendasRipley");
//            if (spfParametros.validaValorParametro(valor)) {
//                ListatiendasRipley = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // Activa checkbox requiere informacion cartel
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.ActivaCheckRequiereCartelFala");
//            if (spfParametros.validaValorParametro(valor)) {
//                ActivaCheckRequiereCartelFala = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // Activa checkbox valida tipo promocion
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.ActivaCheckTipoPagoPlantilla");
//            if (spfParametros.validaValorParametro(valor)) {
//                ActivaCheckTipoPagoPlantilla = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.aud.diasBorraAuditoria");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIAS_BORRA_AUDITORIA = Integer.parseInt(valor);
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.usuario.activaValidacionUsuarioUrl");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_VALIDACION_USUARIO_URL = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.usuario.activaVentanaHorarioCampana");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaVentanaHorarioCampana = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.xml.CPRRJEEF");
//            if (spfParametros.validaValorParametro(valor)) {
//                modificaSalidaCPRRJEFF = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.usuario.activaVentanaCargaCodEnLista");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaVentanaCargaCodEnLista = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.mpf.activaListaConecciones");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaListaConecciones = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.servicios.muestraDetenerEnServicio");
//            if (spfParametros.validaValorParametro(valor)) {
//                muestraDetenerEnServicio = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.simulador.cambiaValorBytesSimuladorBCD");
//            if (spfParametros.validaValorParametro(valor)) {
//                cambiaValorBytesSimuladorBCD = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.supervision.activaEnvioParcialDetenerEnSupervision");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaEnvioParcialDetenerEnSupervision = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.descuento.activaRellenoSkuListaDescuento");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaRellenoSkuListaDescuento = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.siebel.activaGuionSiebel");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaGuionSiebel = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.siebel.REMITENTE_CORREO_SIEBEL");
//            if (spfParametros.validaValorParametro(valor)) {
//                REMITENTE_CORREO_SIEBEL = valor;
//            }
//
//            // Valor agregado para soportar el boton vigente sin afectar el rol administrador.
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activar.todoRol.pasarVigente");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarBotonVigenteDesdeEditorPromoTodoRol = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // Valor que soporta el tipo de pago.
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.editorTipoProm.activarTipoPago");
//            if (spfParametros.validaValorParametro(valor)) {
//                TIPO_PAGO = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // Valor que determina si el precio oferta de falabella es obtenido por srx o respeta el precio
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.generacionCartel.comparacionTxtPrecioOferta");
//            if (spfParametros.validaValorParametro(valor)) {
//                COMPARACION_TXTPRECIOOFERTA = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.usuario.activaBloqueoUsuario");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaBloqueoUsuario = (Boolean.valueOf(valor)).booleanValue();
//            }

            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.aud.activaAuditoriaProm");
            if (spfParametros.validaValorParametro(valor)) {
                spfParametros.ACTIVA_AUDITORIA_PROM = (Boolean.valueOf(valor)).booleanValue();
            }

//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.verificaPromoRedefinicion");
//            if (spfParametros.validaValorParametro(valor)) {
//                verificaPromoRedefinicion = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.carteles.activarJerarquiaAlternativa");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVAR_JERARQUIA_ALTERNATIVA = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activarFuncionalRedefinicion");
//            if (spfParametros.validaValorParametro(valor)) {
//                FUNCIONALIDA_REDEFINICION = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activarFuncionalRedondeoZonas");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVAR_REDONDEO_ZONAS = (Boolean.valueOf(valor)).booleanValue();
//            }
//            // fach2014-09 agregar la columna Precio Normal a la planilla Excel de tipo de carga simple (...)
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cargaSimpleExcelJer.campoPrecioNormal");
//            if (spfParametros.validaValorParametro(valor)) {
//                CargaSimpleExcelJerarquiasPrecioNormal = (Boolean.valueOf(valor)).booleanValue();
//
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cartel.carteltipoapple");
//            if (spfParametros.validaValorParametro(valor)) {
//                activacartelapple = (Boolean.valueOf(valor)).booleanValue();
//
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cartel.agregaSignoMonedaCartelesMultiprecio");
//            if (spfParametros.validaValorParametro(valor)) {
//                agregaSignoMonedaCartelesMultiprecio = (Boolean.valueOf(valor)).booleanValue();
//
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cartel.activaCargaExcelMultiprecio");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaCargaExcelMultiprecio = (Boolean.valueOf(valor)).booleanValue();
//
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cartel.activaFuncionalidadInactivarCartel");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaFuncionalidadInactivarCartel = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activarVariablesEnPromocionLimite");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarVariablesPromocionConLimite = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.desactivaCamposEditorPromocion");
//            if (spfParametros.validaValorParametro(valor)) {
//                desactivaCamposEditorPromocion = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaPromocionConMedio");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaPromocionConMedio = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activaPromocionGrupoCliente");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaPromocionGrupoCliente = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activarCheckboxParaRolyPasarVigente");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarCheckboxParaRolyPasarVigente = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // ------------------< Checkbox Paso a Vigente>---------------------------------------
//
//            // ------------------< APROBADOR DE PROMOCION DE UN USUARIO>---------------------------------------
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.rol.activarAprobadorUsuario");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVAR_APROBADOR_USUARIO = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // ------------------< FIN APROBADOR DE PROMOCION DE UN USUARIO>---------------------------------------
//
//            // ------------------< APROBADOR WS DE LA POLAR>---------------------------------------
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "url.ws.lapolar");
//            if (spfParametros.validaValorParametro(valor)) {
//                URL_SICA = valor;
//                // URL_WS_LAPOLAR = valor;
//            }
//
//            // ------------------< FIN APROBADOR WS DE LA POLAR>---------------------------------------
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.prodActivos.tiempoBuscaSemMotor");
//            if (spfParametros.validaValorParametro(valor)) {
//                tiempoBuscaSemMotor = (Long.valueOf(valor)).longValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.prodActivos.tiempoMaxEsperaLeerDatosMotor");
//            if (spfParametros.validaValorParametro(valor)) {
//                tiempoMaxEsperaLeerDatosMotor = (Long.valueOf(valor)).longValue();
//            }
//
//            // ----------------- PARAMETrOS GENERACION ARCHIVOS L22 ----------------------------
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.internet");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIR_ARCHIVOS_NET = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.ip.ambiente.destino");
//            if (spfParametros.validaValorParametro(valor)) {
//                IP_AMBIENTE_DESTINO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.user.ftp.archivosl22");
//            if (spfParametros.validaValorParametro(valor)) {
//                USER_FTP_ARCHIVOSL22 = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.pass.ftp.archivosl22");
//            if (spfParametros.validaValorParametro(valor)) {
//                PASS_FTP_ARCHIVOSL22 = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.dir.destino.ftp");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIR_DESTINO_ARCHIVOS_FTP = valor;
//            }
//
//            // ----------------- PARAMETrOS GENERACION ARCHIVOS L22 ----------------------------
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "empresa.cron.numbaseLogCron");
//            if (spfParametros.validaValorParametro(valor)) {
//                numbaseLogCron = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activarVariablesEnPromocionMemoria");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarVariablesPromocionConMemoria = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // GENERA ARCHIVO XLM OU
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.generaxmlou.tpromo");
//            if (spfParametros.validaValorParametro(valor)) {
//                tpromo_xmlou = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.generaxmlou.tpago");
//            if (spfParametros.validaValorParametro(valor)) {
//                tpago_xmlou = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.generaxmlou.rutaxml");
//            if (spfParametros.validaValorParametro(valor)) {
//                rutaxml_xmlou = valor;
//            }
//
//            // ------------------<SIMULADOR EXTENDIDO RECARGO>---------------------------------------
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.simulador.recargo");
//            if (spfParametros.validaValorParametro(valor)) {
//                sim_recargo = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.simulador.listavales");
//            if (spfParametros.validaValorParametro(valor)) {
//                sim_listavales = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.simulador.listavales.valprodsap");
//            if (spfParametros.validaValorParametro(valor)) {
//                sim_listavales_valprodsap = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.simulador.tasas");
//            if (spfParametros.validaValorParametro(valor)) {
//                sim_tasas = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.simulador.tasas.nomjerarquia");
//            if (spfParametros.validaValorParametro(valor)) {
//                sim_nomjeraquia_tasas = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.simulador.tasas.valorjerarquia");
//            if (spfParametros.validaValorParametro(valor)) {
//                sim_valjeraquia_tasas = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "carga.cencosud.arg.tiendasExcluidas");
//            if (spfParametros.validaValorParametro(valor)) {
//                LISTA_TIENDAS_EXCLUSION_CARGA_TERADATA = valor;
//            }
//
//            // COMBO CARTEL
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "carteles.combocartel.orden");
//            if (spfParametros.validaValorParametro(valor)) {
//                combocartel_orden = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "carteles.combocartel.mccode");
//            if (spfParametros.validaValorParametro(valor)) {
//                combocartel_mccode = valor;
//            }
//
//            // TIPO PROMOCION HERENCIA
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cartel.tipoPromocion.activaHerencia");
//            if (spfParametros.validaValorParametro(valor)) {
//                activa_tipopromoherencia = (Boolean.valueOf(valor)).booleanValue();
//            }
//            // carteles multiple editable
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cartel.multipleEditable.activaMultipleEditable");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaMultipleEditable = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // carteles multiple editable
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activarLogicaRangosFechasMoverPromociones");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarLogicaRangosFechasMoverPromociones = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaApellidoUsuario");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaApellidoUsuario = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cartel.activaLogoDinamicoCmrPuntos");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaLogoDinamicoCmrPuntos = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cartel.activaFuncionalidadDecoColchones");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaFuncionalidadDecoColchones = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cartel.activaFuncionalidadConsumoRESTWEBSERVICE");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaFuncionalidadConsumoRESTWEBSERVICE = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cartel.urlFuncionalidadConsumoRESTWEBSERVICE");
//            if (spfParametros.validaValorParametro(valor)) {
//                urlFuncionalidadConsumoRESTWEBSERVICE = (String.valueOf(valor));
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cartel.urlRESTWEBSERVICEQR");
//            if (spfParametros.validaValorParametro(valor)) {
//                urlRESTWEBSERVICEQR = (String.valueOf(valor));
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cartel.activaCargaVestuario");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaCargaVestuario = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.usuario.diascaducapassword");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIAS_CADUCA_PASSWORD = (Integer.valueOf(valor)).intValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.usuario.intentosPassword");
//            if (spfParametros.validaValorParametro(valor)) {
//                INTENTOS_PASSWORD = (Integer.valueOf(valor)).intValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.usuario.largoPassword");
//            if (spfParametros.validaValorParametro(valor)) {
//                LARGO_PASSWORD = (Integer.valueOf(valor)).intValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cartel.activaCambioFiltro");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaCambioFiltroCarteles = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // ------------------< SPFParametros para generaci�n y env�o de archivos de novedades promociones internet 29/01/2015 OA.
//            // >---------------------------------------
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivo.novedades.dirGeneracion");
//            if (spfParametros.validaValorParametro(valor)) {
//                dirGeneracionArchivoNovedades = (String.valueOf(valor));
//            } else
//                dirGeneracionArchivoNovedades = DIRECTORIO_ARCHIVOS_GENERADOS;
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivo.novedades.nombreArchivo");
//            if (spfParametros.validaValorParametro(valor)) {
//                nombreArchivoNovedades = (String.valueOf(valor));
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivo.novedades.ArchivoCfg");
//            if (spfParametros.validaValorParametro(valor)) {
//                archivoCfgNovedades = (String.valueOf(valor));
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivo.novedades.activaFtp");
//            if (spfParametros.validaValorParametro(valor)) {
//                if (valor.equalsIgnoreCase("false"))
//                    activarFtpArchivoNovedades = false;
//                else if (valor.equalsIgnoreCase("true"))
//                    activarFtpArchivoNovedades = true;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivo.novedades.ipDestino");
//            if (spfParametros.validaValorParametro(valor)) {
//                ipDestinoArchivoNovedades = (String.valueOf(valor));
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivo.novedades.ftpUser");
//            if (spfParametros.validaValorParametro(valor)) {
//                userFtpArchivoNovedades = (String.valueOf(valor));
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivo.novedades.ftpPassword");
//            if (spfParametros.validaValorParametro(valor)) {
//                passFtpArchivoNovedades = (String.valueOf(valor));
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivo.novedades.dirDestino");
//            if (spfParametros.validaValorParametro(valor)) {
//                dirDestinoArchivoNovedades = (String.valueOf(valor));
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivo.novedades.rangoHorarioParcial");
//            if (spfParametros.validaValorParametro(valor)) {
//                try {
//                    rangoHorarioParcialNovedades = Integer.parseInt(valor);
//                } catch (Exception ex) {
//                }
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivo.novedades.idUsuarioGeneraArchivo");
//            if (spfParametros.validaValorParametro(valor)) {
//                try {
//                    idUsuarioGeneraArchivoNovedades = (String.valueOf(valor));
//                } catch (Exception ex) {
//                }
//            }
//            // ------------------<fin archivo noveades>-------------------
//
//            // ------------------<activausuarioscaducos>-------------------
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.usuarios.activausuarioscaducos");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaUsuarioCaducos = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // ------------------ fin activausuarioscaducos------------------
//
//            // ------------------<Monitoreo Motores>-------------------
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.motorinternet.enrutador.ip");
//            if (spfParametros.validaValorParametro(valor)) {
//                try {
//                    admMotorInternetEnrutadorIp = (String.valueOf(valor));
//                } catch (Exception ex) {
//                }
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.motorinternet.enrutador.puerto");
//            if (spfParametros.validaValorParametro(valor)) {
//                try {
//                    admMotorInternetEnrutadorPuerto = Integer.parseInt(valor);
//                } catch (Exception ex) {
//                }
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activaPromocionConCompletion");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaPromocionConCompletion = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activarFiltroAreaTematicaTipoPromocion");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarFiltroAreaTematicaTipoPromocion = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            // filtro comunicado
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activarFiltroComunicado");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarFiltroComunicado = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activarOpcionPorcentaje");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarOpcionPorcentaje = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activarUsuarioDeBajaCencExt");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarUsuarioDeBajaCencExt = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activaDescripcionConsultaProductos");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaDescripcionConsultaProductos = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.reporte.activarFiltroReporteCencosud");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarFiltroReporteCencosud = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carteles.ocultaMarcaFiltro");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarMarcaFiltroCartel = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cupon.activaGeneracionCodigoCortoEAN13");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaGeneracionCodigoCortoEAN13 = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.mail.activarEnviaMailSp");
//            if (spfParametros.validaValorParametro(valor)) {
//                activarEnviaMailSp = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.user.queryUsuarioLaPolar");
//            if (spfParametros.validaValorParametro(valor)) {
//                queryUsuarioLaPolar = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : rmesina
//             * Restriccion de Tipos de Acumulaci�n para un tipo de Promoci�n
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.user.TipoAcumulacionVSTipoPromo");
//            if (spfParametros.validaValorParametro(valor)) {
//                TIPOPROM_VS_TIPOACUM = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : rmesina
//             * Carga de Articulos en Lista Cencosud Argentina
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.user.cargaArticulosEnListaValidos");
//            if (spfParametros.validaValorParametro(valor)) {
//                CARGA_ARTICULOS_EN_LISTA_VALIDOS = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : rmesina
//             * Mensaje de Prefijo asociado al copiar promoci�n
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.user.mensajePrefijoAsociado");
//            if (spfParametros.validaValorParametro(valor)) {
//                MENSAJE_PREFIJO_ASOCIADO = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrolador : rmesina
//             * Detener Promoci�n en tienda al Borrar en BPA
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.user.detenerPromoAlBorrar");
//            if (spfParametros.validaValorParametro(valor)) {
//                DETENER_PROMO_AL_BORRAR = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrolador : rmesina
//             * Busqueda termino semejante (LIKE) al ingresado
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.user.busquedaNombrePromoSemejante");
//            if (spfParametros.validaValorParametro(valor)) {
//                NOMBRE_PROMO_LIKE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.imprimirEn");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_IMPRIMIR_EN = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : rsanchez
//             * activa correo de aviso cuando se genera un archivo parcial cuando se limpia un flag
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaEnvioMailLimpiezaBd");
//            if (spfParametros.validaValorParametro(valor)) {
//                activaEnvioMailLimpiezaBd = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.full.clientes.maximoFullDiarios");
//            if (spfParametros.validaValorParametro(valor)) {
//                try {
//                    ACTIVA_MAXIMO_FULL_DIARIOS = Integer.parseInt(valor);
//                } catch (Exception ex) {
//                }
//            }
//
//            /**
//             * Desarrollador : rsanchez
//             * valor maximo en bytes de archivos generados de clientes sin comprimir
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.full.clientes.tamanoMaximoSinComprimir");
//            if (spfParametros.validaValorParametro(valor)) {
//                tamanoMaximoSinComprimir = Long.parseLong(valor);
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promFuturas.cuponSeriado.rangoUnico");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_RANGO_UNICO = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promociones.sanearDatos");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_SANEAR_DATOS_PROMOCIONES = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.asunto");
//            if (spfParametros.validaValorParametro(valor)) {
//                SUBJECT = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.mensaje");
//            if (spfParametros.validaValorParametro(valor)) {
//                MESSAGE = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.grupo.clientes.nombre");
//            if (spfParametros.validaValorParametro(valor)) {
//                NOMBRE_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.grupo.clientes.descripcion");
//            if (spfParametros.validaValorParametro(valor)) {
//                DESCRIPCION_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.grupo.clientes.tipogrupo");
//            if (spfParametros.validaValorParametro(valor)) {
//                TIPO_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.grupo.clientes.tipoduracion");
//            if (spfParametros.validaValorParametro(valor)) {
//                TIPO_DURACION_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.grupo.clientes.tipoiden");
//            if (spfParametros.validaValorParametro(valor)) {
//                TIPO_IDENTIFICACION_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.grupo.clientes.fechades");
//            if (spfParametros.validaValorParametro(valor)) {
//                FECDESDE_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.grupo.clientes.fechahas");
//            if (spfParametros.validaValorParametro(valor)) {
//                FECHASTA_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.grupo.clientes.cantidad");
//            if (spfParametros.validaValorParametro(valor)) {
//                CANTIDAD_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.grupo.clientes.monto");
//            if (spfParametros.validaValorParametro(valor)) {
//                MONTO_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.grupo.clientes.estado");
//            if (spfParametros.validaValorParametro(valor)) {
//                ESTADO_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.grupo.clientes.dir");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_ARCHIVOS_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.grupo.clientes.name");
//            if (spfParametros.validaValorParametro(valor)) {
//                FILE_NAME_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivos.grupo.clientes.extension");
//            if (spfParametros.validaValorParametro(valor)) {
//                FILE_EXTENSION_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivos.grupo.clientes.dirRespaldo");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_RESPALDO_GRUPOCLIENTES = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.usuario.diasInactividad");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIAS_INACTIVIDAD = (Integer.valueOf(valor)).intValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.activaAutentificacion");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_EMAIL_AUTENTIFICACION = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.grupo.clientes.codigoGrupo");
//            if (spfParametros.validaValorParametro(valor)) {
//                CODIGO_GRUPOCLIENTES = (Integer.valueOf(valor)).intValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.correo.asuntoCargaAutomatica");
//            if (spfParametros.validaValorParametro(valor)) {
//                SUBJECTCARGAAUT = valor;
//            }
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que oculta el valor Rango del campo tipo limite temporal, en las promociones con limite
//             * Solicitante : Ripley Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promLimite.limite.ocultaValorRango");
//            if (spfParametros.validaValorParametro(valor)) {
//                OCULTA_VALOR_RANGO_PROMLIMITE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que activa campos descuento institucional falabella
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.tipoPromo.activaCamposDescInstitucional");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_CAMPOS_DESC_INSTITUCIONAL = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : rsanchez
//             * SPFParametro que activa la visualizacion de propiedad alisamiento Cencosud Peru
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activarAlisamiento");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVAR_ALISAMIENTO = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que permite el paso de promociones inactivas a historico en la carga de genera full automatica
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activarPromoInactivaHistCargaFullA");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVAR_PROM_I_HIST_CARGA_FULL_AUTOMATICA = (Boolean.valueOf(valor)).booleanValue();
//            }
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que setea el canal de ventas
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.canal.ventas.codigo");
//            if (spfParametros.validaValorParametro(valor)) {
//                CODIGO_CANAL_VENTAS = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que permite el paso de promociones inactivas a historico en la carga de genera full automatica
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activaControlesRolMenuProm");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_CONTROL_ROL_MENUPROMO = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que oculta el campo objetivos de la cabecera de la promocion
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.ocultaCampoObjetvos");
//            if (spfParametros.validaValorParametro(valor)) {
//                OCULTA_CAMPO_OBJETIVOS_HEAD_PROMO = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que setea a valor por defecto prorrateo entre condiciones
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.valorDefaultPEC");
//            if (spfParametros.validaValorParametro(valor)) {
//                VALOR_POR_DEFECTO_PRORRATEO_ENTRE_CONDICIONES = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que activa la comprension del archivo promociones.xml full
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.comprime.archivoXmlFull");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_COMPRIMIR_ARCHIVO_XML_FULL = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que establece la cantidad de articulos a validar contra el nuevo WS consulta articulo multiple de argentina
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivo.ConsultaArticulos.Cantidad");
//            if (spfParametros.validaValorParametro(valor)) {
//                ARCHIVO_CONSULTA_ARTICULOS_CANTIDAD = (Integer.valueOf(valor)).intValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * par�metro que sirve como contingencia por si el nuevo servicio no est�
//             * disponible es decir este par�metro deber� deshabilitar la funcionalidad
//             * haciendo que las consultas se env�en por el Servicio Original
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivo.ConsultaArticulos.Habilitacion");
//            if (spfParametros.validaValorParametro(valor)) {
//                ARCHIVO_CONSULTA_ARTICULOS_HABILITACION = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : rsanchez
//             * SPFParametro que indica si hay webservice nuevo o antiguo
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carga.webservice.nj");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_WEBSERVICE_NJ = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : rsanchez
//             * SPFParametro que indica la direccion del webservice de consulta variable
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "ext.ws.consulta.variable");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CONSULTA_VARIABLE = valor;
//            }
//
//            /**
//             * Desarrollador : rsanchez
//             * SPFParametro que indica la direccion del webservice de familias
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "ext.ws.consulta.familias");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CONSULTA_FAMILIAS = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que setea la direccion del WS Consulta articulos multiple
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "ext.ws.consulta.articulos");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CONSULTA_ARTICULOS = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que activa el uso del nuevo web service simulador
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.carga.webservice.simulador");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_NEW_WEBSERVICE_SIMULADOR = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que setea la direccion del nuevo WS simulador
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "ext.ws.simulador.articulos");
//            if (spfParametros.validaValorParametro(valor)) {
//                WS_CONSULTA_NEW_SIMULADOR = valor;
//            }
//
//            /**
//             * Desarrollador : rsanchez
//             * SPFParametro que indica la direccion del motor para generar reporte de alisamiento
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "ext.reporteAlisamiento.ip");
//            if (spfParametros.validaValorParametro(valor)) {
//                IP_MOTOR_ALISAMIENTO = valor;
//            }
//
//            /**
//             * Desarrollador : rsanchez
//             * SPFParametro que indica el puerto del motor para generar reporte de alisamiento
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "ext.reporteAlisamiento.puerto");
//            if (spfParametros.validaValorParametro(valor)) {
//                PUERTO_MOTOR_ALISAMIENTO = (Integer.valueOf(valor)).intValue();
//            }
//
//            /**
//             * Desarrollador : rsanchez
//             * SPFParametro que setea el timeout del motor para generar reporte de alisamiento
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "ext.reporteAlisamiento.timeout");
//            if (spfParametros.validaValorParametro(valor)) {
//                TIMEOUT_SOCKET_ALISAMIENTO = (Integer.valueOf(valor)).intValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que setea el directorio del API generarhash
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cliente.dir.generarHash");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIR_GENERARHASH = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * F : generacion full a partir de clientes_full.txt (lo busca en dir de xmls)
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cliente.comandoGenerarHashFull");
//            if (spfParametros.validaValorParametro(valor)) {
//                COMANDO_GENERARHASH_FULL = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * P : actualizacion a partir de clientes_parcial.txt (lo busca en dir de xmls)
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cliente.comandoGenerarParcial");
//            if (spfParametros.validaValorParametro(valor)) {
//                COMANDO_GENERARHASH_PARCIAL = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * C : genera archivo hash vacio con numReg registros
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cliente.comandoGenerarVacio");
//            if (spfParametros.validaValorParametro(valor)) {
//                COMANDO_GENERARHASH_VACIO = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Directorio respaldo destino archivos clientes_full.txt generados.
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.cliente.dirRespaldo");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_RESPALDO_CLIENTES_FULL = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Activa envio de correo sin autentificacion.
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.correo.activaCorreoSinAutentificacion");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_EMAIL_SIN_AUTENTIFICACION = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Activa envio de correo sin autentificacion.
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cliente.activaMetodoJoin");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_METODO_JOIN = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Nombre de archivo clientes txt
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cliente.NameFileClientes");
//            if (spfParametros.validaValorParametro(valor)) {
//                NOMBRE_ARCHIVO_CLIENTES = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Nombre de archivo hash
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cliente.NameFileHash");
//            if (spfParametros.validaValorParametro(valor)) {
//                NOMBRE_ARCHIVO_HASH = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Nombre de archivo hash comprimido
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cliente.NameFileHashZip");
//            if (spfParametros.validaValorParametro(valor)) {
//                NOMBRE_ARCHIVO_HASH_COMPRIMIDO = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Ejecutar aplicacion externa generar hash.
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cliente.InvocarApiGenerarHash");
//            if (spfParametros.validaValorParametro(valor)) {
//                INVOCAR_API_GENERAR_HASH = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Activa comprimir archivo hash de clientes.
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cliente.activaComprimirArchivoHash");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_COMPRIMIR_ARCHIVO_HASH = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Activa boton que elimina archivo de clientes
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cliente.activaBtnEliminarArchivoClienteTxt");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_BTN_BORRAR_FILE_CLIENTES = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Directorio temporal destino archivos clientes.
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.archivos.cliente.dirTempGeneracion");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_TEMP_ARCHIVOS_GENERADOS_CLIENTES = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Activa directorio temporal de clientes
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cliente.activaDirTempArchivoClientes");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_DIR_TEMP_ARCHIVOS_GENERADOS_CLIENTES = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Nombre de archivo clientes txt parcial
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cliente.NameFileClientParcial");
//            if (spfParametros.validaValorParametro(valor)) {
//                NOMBRE_ARCHIVO_CLIENTES_PARCIAL = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez, Activa generacion de parciales de
//             * todos los prmcode asociados a la promocion, incluso del historico
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activar.detenerAllPrmcode");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_DETENER_ALL_PRMCODE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : rsanchez,
//             * Activa despliegue de nuevas jerarquias en reporte de gestion
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.repGestion.activarnj");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_REPORTE_GESTION_NJ = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Setea directorio servicio consulta clientes
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cliente.srvExt.srvConsCliente.hash.dir");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_HASH_SRVCONSCLIENTE = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Directorio promo.pro hash.
//             * Solicitante : Falabella Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cliente.pro.pro.hash.dir");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_ARCHIVO_PROMO_HASH = valor;
//            }
//
//            /**
//             * Desarrollador : rsanchez
//             * directorio de xml de promociones.xml para reporte de alisamiento
//             * Solicitante : cencosud peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "ext.reportealisamiento.directorioXML");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_XML_REPORTE_ALISAMIENTO = valor;
//            }
//
//            /**
//             * Desarrollador : rsanchez
//             * directorio de xml de promociones.xml para reporte de alisamiento
//             * Solicitante : cencosud peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "ext.reportealisamiento.directorioExec");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_EXEC_REPORTE_ALISAMIENTO = valor;
//            }
//
//            /**
//             * Desarrollador : rsanchez,
//             * Nombre de Procedimiento almacenado que se activa en modificaciones de promociones
//             * Solicitante : Falabella
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.trigger.actualiza_prm.proc");
//            if (spfParametros.validaValorParametro(valor)) {
//                NOMBRE_PROC_ACTUALIZA_PROMO = valor;
//            }
//
//            /**
//             * Desarrollador : rsanchez,
//             * Activa el uso del procedimiento alamcenado en modificaciones de promociones
//             * Solicitante : Falabella
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.trigger.actualiza_prm.activa");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_PROC_ACTUALIZA_PROMO = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez,
//             * Activa carga batch
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activa.carga.batch");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_INSERT_MASIVO_BATCH = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez,
//             * Valida los codigos al agregar clausula, cuando no se pasa por las validaciones habituales lupa y carga por archivo
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promo.activa.val.var.AlAgregarClausulaSinValidar");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_VALIDAR_VARIABLES_EN_AGREGAR_CLAUSULA = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez,
//             * Activa cupones externos
//             * Solicitante : Ripley
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activa.cupones.externos");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_CUPONES_EXTERNOS = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez,
//             * SPFParametro que oculta el valor monto descuento del campo tipo limite beneficio, en las promociones con limite
//             * Solicitante : Pangui
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.promLimite.limite.ocultaValorMontoDesc");
//            if (spfParametros.validaValorParametro(valor)) {
//                OCULTA_VALOR_MONTODESC_PROMLIMITE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Porcentaje cupon externo
//             * Solicitante : Ripley
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.porcentaje.envio.correo");
//            if (spfParametros.validaValorParametro(valor)) {
//                PORCENTAJE_ENVIO_CORREO_CUPON_EXTERNO = (Integer.valueOf(valor)).intValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * DBD=SPFParametro que define nombre del que envia el correo,
//             * Solicitante : Ripley
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.correo.remitente.cupones.externos");
//            if (spfParametros.validaValorParametro(valor)) {
//                REMITENTE_CORREO_CUPONES_EXTERNOS = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * DBD=SPFParametro que define nombre del que recibe el correo
//             * Solicitante : Ripley
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.correo.destinatario.cupones.externos");
//            if (spfParametros.validaValorParametro(valor)) {
//                DESTINATARIO_CORREO_CUPONES_EXTERNOS = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez,
//             * Activa libreria XSTREAM para java 1.4
//             * SPFParametro usado en la clase FindIdDescAction
//             * Solicitante : Sodimac Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.activa.xstream.lib");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_XSTREAM_LIB = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * LDAP host
//             * Solicitante : Sodimac Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.LDAPValidation.host");
//            if (spfParametros.validaValorParametro(valor)) {
//                LDAP_HOST = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Activa LDAP generico
//             * Solicitante : Sodimac Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.LDAPValidation.activa.ldap.generic");
//            if (spfParametros.validaValorParametro(valor)) {
//
//                ACTIVA_LDAP_VALIDATION_GENERIC = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : djerez
//             * Activa validacion ultimo login
//             * Solicitante : tottus Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.val.password.prilogin");
//            if (spfParametros.validaValorParametro(valor)) {
//
//                ACTIVA_VAL_PASSWORD_PRILOGIN = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Activa log con la informacion de las promociones asociadas a un usuario
//             * que se inhabilira por no registrar actividad en el sistema
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.activa.log.listaPromociones.usuarioCaduco");
//            if (spfParametros.validaValorParametro(valor)) {
//
//                LOG_LISTA_PROMOCIONES_USUARIOCADUCO = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(
//                    listaParametros, "adm.rol.activarOrigenRol");
//            if(spfParametros.validaValorParametro(valor)){
//                activarOrigenRol = (Boolean.valueOf(valor)).booleanValue();
//            }
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "CANTIDAD_REGISTROS_DEVUELTOS_GRUPO_CLI");
//            if (spfParametros.validaValorParametro(valor)) {
//                CANTIDAD_REGISTROS_DEVUELTOS_GRUPO_CLI = Integer.parseInt(valor); // (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cant.passwordHist");
//            if (spfParametros.validaValorParametro(valor)) {
//                CANTIDAD_PASSWORD_HIST = (Integer.valueOf(valor)).intValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Activa notificacion push
//             * Solicitante : Pangui
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.activa.notificacion.push");
//            if (spfParametros.validaValorParametro(valor)) {
//
//                ACTIVA_NOTIFICACION_PUSH = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Activa integraci�n sap hybris marketing - bpa
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.activa.integracion.sap.hybris.marketing");
//            if (spfParametros.validaValorParametro(valor)) {
//
//                ACTIVA_INTEGRACION_SAP_HYBRIS_MARKETING = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametros para crear una oferta con valores por defecto
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_CAMPANIA_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_CAMPANIA_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_TIPO_PROMO_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_TIPO_PROMO_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_COD_USUARIO_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_COD_USUARIO_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_TIPO_ORIGEN_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_TIPO_ORIGEN_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_REPITE_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_REPITE_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_TIPO_EJEC_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_TIPO_EJEC_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_VAL_OBJ_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_VAL_OBJ_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_ESTADO_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_ESTADO_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_DESCRIP_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_DESCRIP_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_OBJETIVO_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_OBJETIVO_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_AREA_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_AREA_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_UACODE_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_UACODE_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_TIPODUR_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_TIPODUR_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_REDOND_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_REDOND_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_OPCONBEN_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_OPCONBEN_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_PREAFEC_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_PREAFEC_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_SIMULA_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_SIMULA_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_CTLCODE_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_CTLCODE_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_NOMBRE_PROMO_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_NOMBRE_PROMO_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_TIPODESC_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_TIPODESC_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_FECHA_INICIO_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_FECHA_INICIO_X_DEFECTO = valor;
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOCION_FECHA_FIN_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOCION_FECHA_FIN_X_DEFECTO = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * url servicio promociones ws
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "PROMOTIONWS_ADDRESS_URL");
//            if (spfParametros.validaValorParametro(valor)) {
//                PROMOTIONWS_ADDRESS_URL = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Usuario Hybris
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "USUARIO_CODE_HYBRIS");
//            if (spfParametros.validaValorParametro(valor)) {
//                USUARIO_CODE_HYBRIS = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Setea valor veces tcp Hybris
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "VECES_TCP");
//            if (spfParametros.validaValorParametro(valor)) {
//                VECES_TCP = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Setea valor GCLITIPO tcp Hybris
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "GCLITIPO");
//            if (spfParametros.validaValorParametro(valor)) {
//                GCLITIPO = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Setea valor GCLIMONTO tcp Hybris
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "GCLIMONTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                GCLIMONTO = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Setea valor GCLITIPID tcp Hybris
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "GCLITIPID");
//            if (spfParametros.validaValorParametro(valor)) {
//                GCLITIPID = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Setea valor DESC_TCP_X_DEFECTO tcp Hybris
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "DESC_TCP_X_DEFECTO");
//            if (spfParametros.validaValorParametro(valor)) {
//                DESC_TCP_X_DEFECTO = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * url servicio tcp ws
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "TCP_ADDRESS_URL");
//            if (spfParametros.validaValorParametro(valor)) {
//                TCP_ADDRESS_URL = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Direcccion url del servicio que solicita un token de ejecucion mediante el metodo get
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "URL_ADDRESS_SERV_CUAN_OFFER_IMPORT_SRV_$METADATA");
//            if (spfParametros.validaValorParametro(valor)) {
//                URL_ADDRESS_SERV_CUAN_OFFER_IMPORT_SRV_$METADATA = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Direcccion url del servicio creacion de oferta mediante el metodo post en hybris marketing
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "URL_ADDRESS_SERV_CUAN_OFFER_IMPORT_SRV_IMPORTHEADERS");
//            if (spfParametros.validaValorParametro(valor)) {
//                URL_ADDRESS_SERV_CUAN_OFFER_IMPORT_SRV_IMPORTHEADERS = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * replica oferta con estado en programcion a hybris marketing
//             * Solicitante : Cencosud Chile
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "ACTIVA_REPLICA_OFERTA_HYBRIS_REDEFINIR");
//            if (spfParametros.validaValorParametro(valor)) {
//
//                ACTIVA_REPLICA_OFERTA_HYBRIS_REDEFINIR = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Activa Generaci�n de Full de Promociones eCommerce
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.activa.genera.full.eCommerce");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_GENERA_FULL_ECOMMERCE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Nombre archivo full de promociones eCommerce
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.archivos.promo.fileNameECommerce");
//            if (spfParametros.validaValorParametro(valor)) {
//                FILE_NAME_ECOMMERCE = valor;
//            }
//
//            //http://www.cronmaker.com/ - http://www.quartz-scheduler.org/
//            /**
//             * Desarrollador : gfernandez
//             * CRON_TRIGGET_NAME
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "CRON_TRIGGET_NAME");
//            if (spfParametros.validaValorParametro(valor)) {
//                CRON_TRIGGET_NAME = valor;
//            }
//
//            //http://www.cronmaker.com/ - http://www.quartz-scheduler.org/
//            /**
//             * Desarrollador : gfernandez
//             * CRON_TRIGGET_GROUP
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "CRON_TRIGGET_GROUP");
//            if (spfParametros.validaValorParametro(valor)) {
//                CRON_TRIGGET_GROUP = valor;
//            }
//
//            //http://www.cronmaker.com/ - http://www.quartz-scheduler.org/
//            /**
//             * Desarrollador : gfernandez
//             * CRON_TRIGGET_CRON_EXPRESSION
//             * Solicitante : Cencosud Argentina
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "CRON_TRIGGET_CRON_EXPRESSION");
//            if (spfParametros.validaValorParametro(valor)) {
//                CRON_TRIGGET_CRON_EXPRESSION = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * SPFParametro que activa la comprension del archivo promociones.xml full en gzip
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.comprime.archivoXmlFull_gzip");
//            if (spfParametros.validaValorParametro(valor)) {
//                COMPRESS_GZIP_FILE = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * FILE_EXTENSION_GZ
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "FILE_EXTENSION_GZ");
//            if (spfParametros.validaValorParametro(valor)) {
//                FILE_EXTENSION_GZ = valor;
//            }
//
//
//            /**
//             * Desarrollador : gfernandez
//             * FILE_EXTENSION_ZIP
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "FILE_EXTENSION_ZIP");
//            if (spfParametros.validaValorParametro(valor)) {
//                FILE_EXTENSION_ZIP = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * FILE_EXTENSION_XML
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "FILE_EXTENSION_XML");
//            if (spfParametros.validaValorParametro(valor)) {
//                FILE_EXTENSION_XML = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * FILE_EXTENSION_XML
//             * Solicitante : Cencosud Peru
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.verlog");
//            if (spfParametros.validaValorParametro(valor)) {
//                Verlog = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros,
//                    "adm.cupones.exportar.cantidad.flush");
//            if (spfParametros.validaValorParametro(valor)) {
//                CANTIDAD_FLUSH_EXPORTAR_CUPONES = (Integer.valueOf(valor)).intValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Par�metro que activa validaci�n porcentaje descuento y Monto m�ximo
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.activa.validaPorcentDctoAndMontoMaximo");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVA_VAL_PORCENT_DCTO_MAXIMO_AND_MONTO_DCTO_MAXIMO = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Porcentaje descuento m�ximo
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.porcentDctoMaximo");
//            if (spfParametros.validaValorParametro(valor)) {
//                PORCENTAJE_DCTO_MAXIMO = (Integer.valueOf(valor)).intValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * Monto m�ximo
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.promo.montoMaximo");
//            if (spfParametros.validaValorParametro(valor)) {
//                MONTO_DCTO_MAXIMO = valor;
//            }
//
//            //http://www.cronmaker.com/ - http://www.quartz-scheduler.org/
//            /**
//             * Desarrollador : gfernandez
//             * CRON_TRIGGET_NAME_CARGA_CLIENTES
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "CRON_TRIGGET_NAME_CARGA_CLIENTES");
//            if (spfParametros.validaValorParametro(valor)) {
//                CRON_TRIGGET_NAME_CARGA_CLIENTES = valor;
//            }
//
//            //http://www.cronmaker.com/ - http://www.quartz-scheduler.org/
//            /**
//             * Desarrollador : gfernandez
//             * CRON_TRIGGET_GROUP_CARGA_CLIENTES
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "CRON_TRIGGET_GROUP_CARGA_CLIENTES");
//            if (spfParametros.validaValorParametro(valor)) {
//                CRON_TRIGGET_GROUP_CARGA_CLIENTES = valor;
//            }
//
//            //http://www.cronmaker.com/ - http://www.quartz-scheduler.org/
//            /**
//             * Desarrollador : gfernandez
//             * CRON_TRIGGET_CRON_EXPRESSION_CARGA_CLIENTES
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cron.trigget.cron.expression.carga.clientes");
//            if (spfParametros.validaValorParametro(valor)) {
//                CRON_TRIGGET_CRON_EXPRESSION_CARGA_CLIENTES = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * DIRECTORIO_ARCHIVOS_CLIENTES_CARGA_AUTOMATIZADA
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.directorio.archivos.clientes.carga.automatizada");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_ARCHIVOS_CLIENTES_CARGA_AUTOMATIZADA = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * CANTIDAD_REGISTROS_DEVUELTOS_LIST_PROM_HIST
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.cantidadRegistrosDevueltos.promHist");
//            if (spfParametros.validaValorParametro(valor)) {
//                CANTIDAD_REGISTROS_DEVUELTOS_LIST_PROM_HIST = Integer.parseInt(valor); // (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * USUCODE_CARGA_CLIENTES_AUTOMATIZADA
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.usucode.carga.clientes.automatizada");
//            if (spfParametros.validaValorParametro(valor)) {
//                USUCODE_CARGA_CLIENTES_AUTOMATIZADA = valor;
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * ACTIVAR_CARGA_CLIENTES_AUTOMATIZADA
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.activar.carga.clientes.automatizada");
//            if (spfParametros.validaValorParametro(valor)) {
//                ACTIVAR_CARGA_CLIENTES_AUTOMATIZADA = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * ACTIVAR_VALIDA_RUT_NUMERICO_CARGA_CLIENTES
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.desactivar.valida.rut.numerico.carga.clientes");
//            if (spfParametros.validaValorParametro(valor)) {
//                DESACTIVAR_VALIDA_RUT_NUMERICO_CARGA_CLIENTES = (Boolean.valueOf(valor)).booleanValue();
//            }
//
//            /**
//             * Desarrollador : gfernandez
//             * DIRECTORIO_ARCHIVOS_BACKUP_CLIENTES_CARGA_AUTOMATIZADA
//             * Solicitante : BPA
//             */
//            valor = ParametroDAO.retornaValorDesdeCollectionPorParamCode(listaParametros, "adm.directorio.backup.archivos.clientes.carga.automatizada");
//            if (spfParametros.validaValorParametro(valor)) {
//                DIRECTORIO_ARCHIVOS_BACKUP_CLIENTES_CARGA_AUTOMATIZADA = valor;
//            }

            return spfParametros;
        } catch (Exception ex) {
//            logger.error("Se ha producido un error", ex);
            return null;
        }
    }
}
