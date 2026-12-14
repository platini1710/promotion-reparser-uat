package com.falabella.spf.model;

import com.falabella.spf.dao.ListaAsociadaDAO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.PropertyResourceBundle;

/**
 * The Class SPFParametros.
 */
public class SPFParametros extends SPFParametrosBase {

    private final static Logger logger = LogManager.getLogger(ListaAsociadaDAO.class);

    /**
     * The parametros inicializados.
     */
    public boolean PARAMETROS_INICIALIZADOS = false;

    /**
     * The Constant ARCHIVO_CONF.
     */
    private final String ARCHIVO_CONF = "cl.pangui.promociones.SPFParametros";

    /**
     * The prb.
     */
    public PropertyResourceBundle prb = null;                                                                                                        // (PropertyResourceBundle)PropertyResourceBundle.getBundle(ARCHIVO_CONF);

    // -----------------------------<Auditoria>----------------------------------
    /**
     * DBD=Parametriza el tamaño de la lista de carga del comunicado.
     */
    public int CANTIDAD_LISTADO_COMUNICADO = 20;

    /**
     * DBD=Activa o desactiva la auditoria del sistema.
     */
    public boolean ACTIVA_AUDITORIA = false;

    /**
     * The activa cupon.
     */
    public boolean ACTIVA_CUPON = false;

    /**
     * The activa fecha editable.
     */
    public boolean ACTIVA_FECHA_EDITABLE = false;

    /**
     * DBD=Activa o desactiva lista tienda ripley.
     */
    public boolean ListatiendasRipley = false;

    /**
     * DBD=Activa o desactiva informacion adicional para carteles.
     */
    public boolean ActivaCheckRequiereCartelFala = false;

    /**
     * DBD=Activa o desactiva validar plantilla tipo cartel con medio de pago.
     */
    public boolean ActivaCheckTipoPagoPlantilla = false;

    /**
     * DBD=Parametriza la cantidad de dias hacia atras donde debe comenzar a borrar hacia atras de esta fecha.
     */
    public int DIAS_BORRA_AUDITORIA = 45;

    // -----------------------------</Auditoria>---------------------------------

    // -----------------------------<Barras>-------------------------------------

    /**
     * DBD=Muestra la opción en la barra de Prorrateo por Centro de Costo.
     */
    public boolean mostrarProrrateoXCentroDeCosto = false;

    /**
     * DBD=Activa update fechas promocion en carteles al modificar en BPA.
     */
    public boolean UpdateFechaPromocionCarteles = false;

    /**
     * DBD=Muestra la opción en la barra de Prorrateo Manual.
     */
    public boolean mostrarProrrateoManual = true;

    /**
     * DBD=Muestra la opción en la barra de Textos Boleta.
     */
    public boolean mostrarTextosBoleta = false;

    /**
     * DBD=Muestra la opción en la barra de Locales Detenidos Promoción.
     */
    public boolean mostrarLocalesDetenidosPromo = false;

    /**
     * DBD=Muestra la opción en la barra de Locales Detenidos Promoción.
     */
    public boolean mostrarStockAsocPromo = false;

    // -----------------------------</Barras>-------------------------------------

    // -------------------------------<Bd>----------------------------------------

    /**
     * DBD=Driver de base de datos.
     */
    public String DRIVER_BD = "org.postgresql.Driver";

    /**
     * DBD=SPFValidacion de usuario, redirecciona a index.jsp<br/>
     * usado en ChequeoUsuarioRedirect.java
     */
    public boolean activarConeccionExtPortal = false;

    /**
     * DBD=SPFParametro que define el rol de administrador<br/>
     * usado en UsuarioDao.validarPassword
     */
    public String ROL_DE_ADMINISTRACION = "administrador";

    /**
     * DBD=Par�metro que define el nombre de la conexion de base de datos por valor de f�brica.
     */
    public String NOMBRE_BASE_DATOS_DEFECTO = "basica";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean NEW_MODE_BD = false;

    // -------------------------------</Bd>---------------------------------------

    // -----------------------------<Carteles>------------------------------------

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public boolean activarModificarCarteles = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public boolean activarModuloCarteles = false;

    /**
     * The activar tiendas carteles.
     */
    public boolean activarTiendasCarteles = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public boolean redefPromoActualizaCodPromCartel = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public boolean borrarPromoBorraCartelAsoc = false;

    /**
     * DBD=Activa o desactiva envio de correo.
     */
    public boolean mailActiveCartelesEnabled = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String diasAMantenerCarteles = "0";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public boolean validarStockAlGenerarCarteles = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String rolCartelesCreaCampanias = "CartelesAdm";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public int maxDiasCartelImportar = 30;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String tipoServiciosExternosCarteles = "LOCAL";                                                                                                    // Defecto:
    // FAL_CL
    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String DIRECTORIO_CARTELES;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String CREDITO_POR = "";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String txtCartelPrecioNormal = "P.NORMAL";                                                                                                // TODO

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String txtCartelPrecioOferta = "PRECIO OFERTA";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String txtCartelSignoMoneda = "$";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public boolean muestraNombreEnEditorCartel = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public boolean grabarJerarquiaCartel = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public boolean filtrarPorJerarquiaCartel = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public int cantMaxFiltroCarteles = 1000;

    // carteles - electro
    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public boolean activarCartelesElectro = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String aliasBdAtribsCartel = "basica";

    /**
     * DBD=Otorga el ancho de cartel: 0=pequeño; 1=normal; 2=grande.
     */
    public boolean ANCHO_DIV_CARTEL = false;

    // -----------------------------</Carteles>-----------------------------------

    // -----------------------------<Cliente>-------------------------------------

    /**
     * DBD=Activa que se separen los archivos de cliente<br/> usado en el proceso que lee el hash de cliente y saca un archivo; con este parametro activo, saca 2.
     */
    public boolean ActivaSeparacionArchivos = false;

    /**
     * DBD=Activa que se separen los archivos de cliente.
     */
    public boolean admGenera7Flags = false;

    /**
     * DBD=Tipo validaci�n Id Cliente. 1- Chile
     */
    public String tipoValIdCliente = "1";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public long COMMIT_CARGA_CLIENTES = 1000;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public boolean nombArchParcialClienteInclSeg = false;

    /**
     * DBD=Activa flag 43 de cliente.
     */
    public boolean CLIENTES_ACTIVAFLAG43 = false;

    /**
     * DBD=Activa o desactiva que se pueda generar el full.
     */
    public boolean ACTIVA_GENERA_FULL_CLIENTE = true;

    /**
     * DBD=Muestra la opci�n de full luego de una carga en CargaMasivaClientes.do
     */
    public boolean MUESTRA_GENERA_FULL_CLIENTE = false;

    // -----------------------------</Cliente>------------------------------------

    // -------------------------------<Correo>--------------------------------------

    /**
     * DBD=Activa o desactiva que se env�e correo con nombre de usuario en vez de rut<br/>
     * usado en Mail.java
     */
    public boolean activaNombreEnCorreo = false;

    /**
     * DBD=SPFParametro que define cantidad de d�as antes que venza una promoción, usado para enviar correos.
     */

    public int DIAS_AVISO_VENCIMIENTO = 3;

    /**
     * DBD=SPFParametro que define nombre del que envia el correo,
     * usado en RevisionVencidas.java
     */
    public String nombreDelEnviadorCorreo = "o.inostrozamendez@gmail.com";

    /**
     * DBD=SPFParametro que define nombre del servidor de correo,
     * usado en Mail.java
     */
    public String SMTP_HOST_NAME = "aspmx.l.google.com";

    /**
     * DBD=Activa o desactiva que se autentique el smtp
     * usado en Mail.java
     */
    public boolean MAIL_SMTP_AUTH = false;

    /**
     * DBD=SPFParametro que define nombre de usuario de correo,
     * usado en Mail.java
     */
    public String SMTP_AUTH_USER = "usuario";

    /**
     * DBD=SPFParametro que define la password de correo,
     * usado en Mail.java
     */
    public String SMTP_AUTH_PWD = "password";

    /**
     * DBD=SPFParametro que define el puerto de conexion al servidor SMTP,
     * usado en Mail.java
     */
    public String SMTP_PORT = "25";

    /**
     * DBD=SPFParametro que define el si se usa conexion segura o no,
     * usado en Mail.java
     */
    public boolean SMTP_STARTTLS = false;

    /**
     * DBD=SPFParametro que define el si se usa SSL en la encriptacion,
     * usado en Mail.java
     */
    public boolean SMTP_SSL_ENABLE = false;

    /**
     * DBD=SPFParametro que define destinatario de correo en el envio de correo de cargas masivas usados en el SP.
     */
    public String DESTINATARIO_CORREO_SP = "correo@correo.xx";

    /**
     * DBD=SPFParametro que define el codigo en el SP usado para enviar correo PUT_MAILMSG_MAIL.
     */
    public String CODIGO_CORREO_SP = "5655";

    // -------------------------------</Correo>-------------------------------------

    // -----------------------------<Directorios-archivos>------------------------

    /**
     * DBD=Directorio de carga de interfaces, modulo tarjetas.
     */
    public String dirInterfazCargaTarjetas = "C:\\interfaces\\";

    /**
     * DBD=Directorio de configuracion de modulo tarjetas.
     */
    public String dirGenArchConfigTarjetas = "C:\\interfaces\\";

    /**
     * DBD=Ruta del archivo de configuracion de conexión de base de datos InitParams.
     */
    public String RUTA_ARCHIVOS_TERADATA = "C:/";

    /**
     * Ruta del archivo excel memo conductor.
     */
    public String RUTA_ARCHIVOS_EXCEL_MEMO = "C:/";

    /**
     * DBD=Ruta del archivo de configuracion de conexión de base de datos InitParams.
     */
    private final String ARCHIVO_INIT_CONF = "cl.pangui.promociones.InitParams";

    /**
     * DBD=SPFParametro usado en reportes<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String MANTIENE_ARCHIVO_REPORTE = "false";

    /**
     * DBD=SPFParametro usado en reportes<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String USA_ARCHIVO_COMPILADO = "false";

    /**
     * DBD=Directorio de reportes<br/> directorio definido para reportes.
     */

    public String DIRECTORIO_REPORTES;

    /**
     * DBD=Directorio de reportes<br/> directorio definido para reportes.
     */
    public String DIRECTORIO_REPORTES_COMPILACION;

    /**
     * DBD=Directorio de archivos generados<br/> donde se guarda el full y parciales xml.
     */
    public String DIRECTORIO_ARCHIVOS_GENERADOS;
    // public static String DIRECTORIO_ENVIO;
    /**
     * DBD=Directorio de archivos generados<br/> donde se guarda el full y parciales xml.
     */
    public String DIRECTORIO_ARCHIVOS_GENERADOS_CLIENTES;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String DIRECTORIO_MATRIZ_XML;

    /**
     * DBD=Directorio respaldo destino archivos xml generados.
     */
    public String DIRECTORIO_RESPALDO = "";

    /**
     * DBD=Directorio de arhivos generados por consola.
     */
    public String DIRECTORIO_ARCHIVOS_GENERADOS_CLIENTES_CONSOLA;

    /**
     * DBD=Activa o desactiva opción de generar archivo de respaldo.
     */
    public boolean generaArchivoRespaldoEnabled = false;

    /**
     * DBD=Activa o desactiva valor por defecto presencia de descripción en formato de archivos en lista descuento.
     */
    public boolean listaDescArchivoIncluyeDescripcion = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String dirExcelSODICH = "C:/";

    // -----------------------------</Directorios-archivos>-----------------------

    // -------------------------------<Formateo-caracterres>----------------------

    /**
     * DBD=SPFParametro que define formato de fecha en la aplicacion.
     */
    public String JAVA_FORMAT_DATE = "dd/MM/yyyy";

    /**
     * DBD=SPFParametro que define formato de hora en la aplicacion.
     */
    public String JAVA_FORMAT_TIME = "HH:mm:ss";

    /**
     * DBD=SPFParametro que define formato de fecha y hora para el uso de timestamp(fecha y hora actual al insertar datos) en la aplicacion.
     */
    public String JAVA_FORMAT_TIMESTAMP = "dd-MM-yyyy HH:mm:ss";

    /**
     * DBD=SPFParametro que define salto de linea actual en la aplicacion.
     */
    public String SALTO_DE_LINEA_ACTUAL = "0x0A";

    /**
     * DBD=SPFParametro que define salto de linea en la aplicacion.
     */
    public String SALTO_DE_LINEA = "0x0A";

    // -------------------------------</Formateo-caracterres>---------------------

    // -----------------------------<Ini>-----------------------------------------

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String creaIniIdVersion = "version";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String creaIniNroComercio = "nroComercio";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String creaIniIdTarjeta = "idTarjeta";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String creaIniIdComercio = "idComercio";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String creaIniLocalTerminal = "localTerminal";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String creaIniUnidadNegocioSuper = "unidadNegocioSuper";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String creaIniLocalSAP = "localSap";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String creaIniIdLocalParam = "idLocalParam";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String creaIniHabiitado = "habilitado";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String creaIniEstadoBaja = "habilitado";
    // -----------------------------</Ini>----------------------------------------

    // -------------------------------<Jerarquía>---------------------------------

    /**
     * DBD=SPFParametro usado en VentanaSeleccionAtributoAction<br/> <span style='color:red'><b>Agregar descripción</b></span>.
     */
    public String USO_VENTANA_JERARQUIA = "true";

    /**
     * DBD=SPFParametro usado en validacion de jerarquias<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int CANTIDAD_NIVELES_JERARQUIA = 4;

    /**
     * The cantidad niveles new jerarquia.
     */
    public int CANTIDAD_NIVELES_NEW_JERARQUIA = 0;

    /**
     * DBD=SPFParametro que define nombre jerarquia de nivel 1.
     */
    public String NOMBRE_jerarquiaNivel1 = "O1";

    /**
     * DBD=SPFParametro que define texto jerarquia de nivel 1.
     */
    public String TEXTO_jerarquiaNivel1 = "OSCAR1";

    /**
     * DBD=SPFParametro que define lista jerarquia de nivel 1.
     */
    public String LISTA_jerarquiaNivel1 = "jerarquiaLinea";

    /**
     * DBD=SPFParametro que define nombre jerarquia de nivel 2.
     */
    public String NOMBRE_jerarquiaNivel2 = "O2";

    /**
     * DBD=SPFParametro que define texto jerarquia de nivel 2.
     */
    public String TEXTO_jerarquiaNivel2 = "OSCAR2";

    /**
     * DBD=SPFParametro que define lista jerarquia de nivel 2.
     */
    public String LISTA_jerarquiaNivel2 = "jerarquiaSubLinea";

    /**
     * DBD=SPFParametro que define nombre jerarquia de nivel 3.
     */
    public String NOMBRE_jerarquiaNivel3 = "O3";

    /**
     * DBD=SPFParametro que define texto jerarquia de nivel 3.
     */
    public String TEXTO_jerarquiaNivel3 = "oscar3";

    /**
     * DBD=SPFParametro que define lista jerarquia de nivel 3.
     */
    public String LISTA_jerarquiaNivel3 = "jerarquiaClase";

    /**
     * DBD=SPFParametro que define nombre jerarquia de nivel 4.
     */
    public String NOMBRE_jerarquiaNivel4 = "O4";

    /**
     * DBD=SPFParametro que define texto jerarquia de nivel 4.
     */
    public String TEXTO_jerarquiaNivel4 = "oscar4";

    /**
     * DBD=SPFParametro que define lista jerarquia de nivel 4.
     */
    public String LISTA_jerarquiaNivel4 = "jerarquiaSubClase";

    /**
     * DBD=SPFParametro que define nombre jerarquia de nivel 5.
     */
    public String NOMBRE_jerarquiaNivel5 = "sclase";

    /**
     * DBD=SPFParametro que define texto jerarquia de nivel 5.
     */
    public String TEXTO_jerarquiaNivel5 = "SubClase";

    /**
     * DBD=SPFParametro que define lista jerarquia de nivel 5.
     */
    public String LISTA_jerarquiaNivel5 = "jerarquiaSubClase";

    /**
     * DBD=SPFParametro que define cantidad de niveles de jerarquia de tipo de pago <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    // JVG 20/10/2010 Se agrega nueva SPFJerarquia TPago
    public int CANTIDAD_NIVELES_JERARQUIA_TPAGO = 2;

    /**
     * DBD=SPFParametro que define nombre de jerarquia de tipo de pago nivel 1.
     */
    public String NOMBRE_jerarquiaTpagoNivel1 = "";                                                                                                        // "tpago";

    /**
     * DBD=SPFParametro que define texto de jerarquia de tipo de pago nivel 1.
     */
    public String TEXTO_jerarquiaTpagoNivel1 = "";                                                                                                        // "Tpago";

    /**
     * DBD=SPFParametro que define lista de jerarquia de tipo de pago nivel 1.
     */
    public String LISTA_jerarquiaTpagoNivel1 = "";                                                                                                        // "jerarquiaTpago";

    /**
     * DBD=SPFParametro que define nombre de jerarquia de tipo de pago nivel 2.
     */
    public String NOMBRE_jerarquiaTpagoNivel2 = "";                                                                                                        // "stpago";

    /**
     * DBD=SPFParametro que define texto de jerarquia de tipo de pago nivel 2.
     */
    public String TEXTO_jerarquiaTpagoNivel2 = "";                                                                                                        // "Stpago";

    /**
     * DBD=SPFParametro que define lista de jerarquia de tipo de pago nivel 2.
     */
    public String LISTA_jerarquiaTpagoNivel2 = "";                                                                                                        // "jerarquiaStpago";

    /**
     * DBD=SPFParametro que define cantidad de de niveles de jerarquia de variedad <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int CANTIDAD_NIVELES_JERARQUIA_VARIEDADWS = 2;

    /**
     * DBD=SPFParametro que define nombre de jerarquia de VariedadWS nivel 1.
     */
    public String NOMBRE_jerarquiaVariedadWSNivel1 = "";                                                                                                        // "variedad";

    /**
     * DBD=SPFParametro que define texto de jerarquia de VariedadWS nivel 1.
     */
    public String TEXTO_jerarquiaVariedadWSNivel1 = "";                                                                                                        // "Variedad";

    /**
     * DBD=SPFParametro que define lista de jerarquia de VariedadWS nivel 1.
     */
    public String LISTA_jerarquiaVariedadWSNivel1 = "";                                                                                                        // "jerarquiaVariedad";

    /**
     * DBD=SPFParametro que define nombre de jerarquia de VariedadWS nivel 2.
     */
    public String NOMBRE_jerarquiaVariedadWSNivel2 = "";                                                                                                        // "tvariedad";

    /**
     * DBD=SPFParametro que define texto de jerarquia de VariedadWS nivel 2.
     */
    public String TEXTO_jerarquiaVariedadWSNivel2 = "";                                                                                                        // "Tvariedad";

    /**
     * DBD=SPFParametro que define lista de jerarquia de VariedadWS nivel 2.
     */
    public String LISTA_jerarquiaVariedadWSNivel2 = "";                                                                                                        // "jerarquiaVariedad";

    // -------------------------------</Jerarqu�a>--------------------------------

    // -------------------------------<listaDesc>---------------------------------
    /**
     * DBD=Activa o desactiva el parcial de lista de descuento al editarla.
     */
    public boolean ACTIVA_PARCIAL_LIST_DESC = false;

    // -------------------------------</listaDesc>--------------------------------

    // -----------------------------<Modulo siebel>-------------------------------

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean admGeneraXMLPrmSiebelDet = false;

    /**
     * DBD=Directorio de errores en detalle de carga siebel, si no est� configurado toma el valor de la carpeta temporal del SO.
     */
    public String DIR_ERRORES_SIEBEL_DETALLE = "/tmp/";

    /**
     * DBD=Destinatario de carga siebel.
     */
    public String DESTINATARIO_CORREO_SIEBEL = "o.inostrozamendez@gmail.com";

    // -----------------------------</Modulo siebel>------------------------------

    // -----------------------------<Modulo Tarjetas bancarias>-------------------

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean admGeneraXMLTarjetasBancarias = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean mostrarMarcaTarjBanc = false;

    // -----------------------------</Modulo Tarjetas bancarias>------------------

    // -----------------------------<Modulo workflow>-----------------------------

    /**
     * DBD=Activa el uso de Workflow en promociones.
     */
    public boolean utilizarWorkflow = false;

    /**
     * DBD=Activa el uso de Workflow en promociones.
     */
    public boolean utilizarWorkflowDetenerPromo = false;                                                                                                    // solo
    // para
    // sodimac
    // colombia
    // -----------------------------</Modulo workflow>----------------------------

    // -----------------------------<Monitoreo tienda>----------------------------

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activaSoloOpcionConsultaUnaPromo = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activarSoloRadioButtonEnvioTodos = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activaSoloOpcionConsultaUnaPromo2 = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activarSoloRadioButtonEnvioTodos2 = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activarAgruparMonitoreoPromoXlocal = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean monitoreotiendaDetener = false;

    // -----------------------------</Monitoreo tienda>---------------------------

    /**
     * The directorio cupon.
     */
    // --------------------- RUTA CUPONES
    public String DIRECTORIO_CUPON = "C:\\opt\\cupon\\";

    // -------------------------------<No parametrizable en BD>-------------------

    /**
     * The lista jerarquia.
     */
    public HashMap listaJerarquia = new HashMap();

    /**
     * The lista orden jerarquia.
     */
    public HashMap listaOrdenJerarquia = new HashMap();

    /**
     * The lista new jerarquia.
     */
    // GF 26-04-2017 Nuevas Jerarquias Cencosud
    public HashMap listaNewJerarquia = new HashMap();

    /**
     * The lista new orden jerarquia.
     */
    public HashMap listaNewOrdenJerarquia = new HashMap();

    /**
     * The lista jerarquia tpago.
     */
    public HashMap listaJerarquiaTpago = new HashMap();

    /**
     * The lista jerarquia variedad WS.
     */
    public HashMap listaJerarquiaVariedadWS = new HashMap();

    /**
     * The lista orden jerarquia tpago.
     */
    public HashMap listaOrdenJerarquiaTpago = new HashMap();

    /**
     * The lista orden jerarquia variedad WS.
     */
    public HashMap listaOrdenJerarquiaVariedadWS = new HashMap();
    // -------------------------------</No parametrizable en BD>------------------

    // -----------------------------<Otros>---------------------------------------

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activaCierreEditorClausula = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String codVariableLocal = "tienda";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activaValEditorClauCodEasy = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activaMuestraCodEasySinCero = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activaBusqPromKeySensitive = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String separadorCsvExcel = ";";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean leerJerarquiaDeTabla = false;

    /**
     * DBD=Activa o desactiva justificado en opcion de tinymce(editor html incrustado en pagina, javascript).
     */
    public boolean activaJustificado = false;

    /**
     * DBD=Activa o desactiva formateo de comillas<br/> puede usarse en toda la aplicaion, principalmente usado en consultas de promociones en lista.
     */
    public boolean activaFormateoComillas = false;

    /**
     * DBD=Activa o desactiva que se muestre opcion en select para filtrar<br/> por que la accion sea usada en condiciones y beneficios en ListadoAccionAction(MOD_ACCION).
     */
    public boolean usadoEnCondicionYBeneficio = false;

    /**
     * DBD=Activa o desactiva que se muestre y modifique atrcodws<br/> para su uso general (CRUD); en EditorAtributoAction.
     */
    public boolean muestraAtrdCodWs = false;

    /**
     * DBD=Activa o desactiva la lista de prorrateo.
     */
    public boolean activaProrrateoEnLista = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int EMPRESA_UNIDAD_NEGOCIO_INT = 1;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activaFuncExtra = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String tipoInterfazTCP = "DAO";

    // PGD 03/08/2011 Tasas Diferenciadas
    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean admGeneraXMLTasasDiferenciadas = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean admGeneraFormatoCuponCSPE = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean usarPrefijoCuponExternoCS = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int prefijoCuponExternoCS = 24;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int cantiadRegistrosCuponExternoCS = 64;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String maxLargoTextoCuponSer = "4000";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String maxLargoTextoCuponSerHtml = "4000";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean tagCuponDetr = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String rolAdministrador = "1";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String tagExternoReqMotorProm = "pangui";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean actTagCerrTagObli = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String tablaProductosActivos = "";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activarFiltroCaracteresEspecialesWS = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String filtroCaracteresABuscarWS = "";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String filtroCaracteresAReemplazarWS = "";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean TERADATA_USE_PROD_LIST = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int CANTIDAD_COMMIT_ARCHIVOS = 10000;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int CANTIDAD_CARTELES_PRIORIDAD = 8;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activaIndentificacionCliente = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activaNuevaLupa = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activaLupaWsConsVar = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean procesaListaSkuPlu = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean procesaDatosProducto = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    private static final PropertyResourceBundle prbInit = null;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String initParams = null;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean generaLocalesXMLCs = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean generaPlanesXMLCs = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean generaAtribValor = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activarCamposExtrasRol = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activarCamposExtrasUsuario = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Activa validacion via activeDirectory al conectarse </b></span>.
     */
    public boolean useLDAPValidation = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String EXT_WS_SIMULACION = "http://d095srtec146/Cencosud.BizTalk.Interfases.SAS.ESB.SM_ServicioSimulacionArticulos_BPA/Request.asmx";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String PREFIJO_COPIA_PROMO = "Copia ";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean filtroListaPromActivar = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String filtroListaPromTipo = "ROLFILTRO";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String filtroListaPromCampo = "PRMTIPORIG";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int cantidadMaximaParCondBenef = 9;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activarFiltroCaracteresEspeciales = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String filtroCaracteresABuscar = "";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String filtroCaracteresAReemplazar = "";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activarFiltroLocal = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String EXT_WS_TABLAS_ADICIONALES = "http://D095SRTEC146/Cencosud.BizTalk.Interfases.SAS.ESB.SM_ConsultaVariablesPromociones/Request.asmx";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String EMPRESA_UNIDAD_NEGOCIO = "SM";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String EMPRESA_UNIDAD_NEGOCIO_2 = "super";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String EMPRESA_DIRECTORIO_SALIDA = "c:/";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String EMPRESA_PAIS = "AR";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String EMPRESA_PAIS_2 = "arg";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String DIRECTORIO_ARCHIVOS_GENERADOS_CONVENIO = "";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String CONVENIO_PREFIJO_TARJETA = "60109";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int cantidadRegistrosEntregaProducto = 5;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean garantiaExtendidaExcluirMarcas = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String garantiaExtendidaExcluirMarcasCodValid = " select * from prdegevf";

    /**
     * DBD=SPFParametro que define nombre de lista de reportes personalizados.
     */
    public String LISTA_REPORTES_PERSONALIZADOS = "listaReportesPersonalizados";

    /**
     * DBD=SPFParametro usado en Arbol.java<br/>
     * <span style='color:red'><b>Agregar descripci�n</b></span>
     */
    public boolean exportacionFormatoACE = false;

    /**
     * DBD=SPFParametro usado en Editores.java<br/>
     * <span style='color:red'><b>Agregar descripci�n</b></span>
     */
    public boolean seActivaCambioDeprorrateo = true;

    /**
     * DBD=SPFParametro usado en Editores.java<br/>
     * <span style='color:red'><b>Agregar descripci�n</b></span>
     */
    public boolean ponerAVigenteDesdeEditorPromociones = false;

    /**
     * DBD=SPFParametro que define nombre clase mensaje externo<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String NOMBRE_CLASE_MENSAJE_EXTERNO = "interno";

    /**
     * DBD=<br/>
     * usado en confirmacionAsistente.jsp<br/>
     * <span style='color:red'><b>Agregar descripci�n</b></span>
     */
    public String buscaProductoPMM = "false";

    /**
     * DBD=Par�metro que define el ordenamiento de las consultas a la tabla de promociones<br/>
     * usado en promocionDAO.java
     */
    public String orderByPromociones = " ORDER BY PRMACUM DESC,PRMPRIOR ASC,PRMCODE ASC";

    /**
     * DBD=Par�metro que define tipo de cifrado a usar en la contrase�a de usuario<br/>
     * usado en UsuarioDAO.java
     */
    public String esquemaCifrado = "cipher";

    /**
     * DBD=Par�metro que define el libpath usado en la aplicacion.
     */
    public String classpathAmbiente = "org.apache.catalina.jsp_classpath";

    /**
     * DBD=Activa env�o del archivo de Promo Parcial a FTP.
     */
    public boolean activarFtpearPromoParcial = false;

    /**
     * DBD=Activa env�o del archivo de Promo Full a FTP.
     */
    public boolean activarFtpearPromoFull = false;

    /**
     * DBD=Cantidad m�xima de filas en la matriz de descuento.
     */
    public int MATRIX_MAX_FILAS = 15;

    /**
     * DBD=Cantidad m�xima de columnas en la matriz de descuento.
     */
    public int MATRIX_MAX_COLS = 15;

    /**
     * DBD=Par�metro que define el valor del commit<br/> usado en listas y editores de validaciones.
     */
    public long COMMIT_LISTA_DESCUENTOS = 1000;

    /**
     * DBD=Forma en que se nombran archivos parciales generados, valores: -S -F.
     */
    public String fileNameFmt = "F";

    /**
     * DBD=Permite activar la opci�n de cambio de base de datos en login.
     */
    public boolean activarCambioDBdefecto = false;

    /**
     * DBD=Activa o desactiva la opci�n de Redondeo Comercial en Lista Descuento.
     */
    public boolean listaDescMostrarRedComercial = false;

    /**
     * DBD=Acitva o desactiva ventana selecci�n contenido ruta jerarqu�a.
     */
    public boolean mostrarJerarquiaVars = false;

    /**
     * DBD=Nombre validaci�n SQL jerarqu�a Sku.
     */
    public String jerarquiaSku = "";
    /**
     * Nombre validaci�n SQL jerarqu�a Prod.
     */
    public String jerarquiaProd = "";

    /**
     * DBD=Activa campo precio afecto en el editor de promociones.
     */
    public boolean activarPrecioAfecto = false;
    /**
     * DBD=Valor por defecto de Precio Afecto.
     */
    public String valorDefaultPrecioAfecto = "0";

    /**
     * DBD=Activa En Caja (filtro y columna) en Listado Promociones.
     */
    public boolean activarEnCaja = false;

    /**
     * DBD=Activa opci�n acumulable O (No acumula con otro atributo).
     */
    public boolean activarAcumulableO = false;

    // -----------------------------</Otros>--------------------------------------

    // -----------------------------<PromFutura-cupones>--------------------------

    /**
     * DBD=Activa o desactiva el campo TCSVECESCLIENTE de la tabla FUT_TIPO_CUPON<br/> para su uso general (CRUD).
     */
    public boolean activaTcsVecesCliente = false;

    /**
     * DBD=Activa o desactiva que se genere el codigo mediano(36) caracteres al momento de trabajar con cupones seriados.
     */
    public boolean ACTIVA_COD_MEDIANO = false;

    /**
     * DBD= Activa que se mande un mail luego de cargar cupones seriados.
     */
    public boolean activaEnvioMailCargaBd = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String codTipCup = "1";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String tipoInterfazFlejes = "DAO";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String prefCodCupon = "93";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String maxLargoTextoCuponSimple = "100";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String maxLargoTextoCuponSimpleHtml = "100";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean actMaxVecTipCup = false;

    /**
     * DBD=Activa o desactiva el editor de cupones seriados html.
     */
    public boolean actEditHtmlCupSer = true;

    /**
     * DBD=Indica el tipo de formato del cup�n seriado.
     */
    public String tipoFmtCodCupon = "1";                                                                                                        // 1
    // =
    // idtipocliente
    // actual

    /**
     * DBD=Cantidad de dias para pasar a historico los cupones.
     */
    public long diasPasaHistoricoCupones = 30;

    /**
     * DBD=Prefijo codigo cupon (futcodcupon) de prom Futuras (2 bytes).
     */
    public String promFuturasCuponSeriadoPrefijoCodCupon = "99";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean admGeneraXMLPromocionesFuturas = true;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int cantidadRegistrosCommitCupones = 1000;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int cantidadRegistrosDevueltos = 10000;
    // -----------------------------</PromFutura-cupones>-------------------------

    // -----------------------------<Promocion>-----------------------------------

    /**
     * DBD=Activa o desactiva editor periodo<br/>
     * usado enlistadoDetSorteoPer.jsp
     */
    public boolean activaEditorSorSorteoPeriodo = false;

    /**
     * DBD=Activa o desactiva mover promocion<br/> en ListadoPromocion se pidio para un cliente que no se moviera promocion.
     */
    public boolean activaMoverPromocion = true;

    /**
     * DBD=Activa o desactiva la busqueda por nombre de ususario<br/> se da la opcion de buscar promociones por nombre de usuario, se usa en todo tipo de busqueda.
     */
    public boolean activaBusquedaPorNombreUsuario = false;

    /**
     * DBD=Activa o desactiva menu de barra.jsp<br/>
     * activa la edicion de atributos extra para la promocion
     */
    public boolean ActivaListadoAtributoExtraPromocion = false;
    /**
     * DBD=Activa o desactiva menu de barra.jsp<br/>
     * activa la edicion de atributos extra para la promocion
     */
    public boolean ActivaListadoAtributoExtraPromocionDet = false;
    /**
     * DBD=Activa o desactiva que se muestre prmcode<br/>
     * usado en listadoPromociionHistorico.jsp
     */
    public boolean ActivaMostrarCodigoInterno = true;

    /**
     * DBD=Activa o desactiva menu de barra.jsp<br/>
     * activa la edicion de editor de promocion con limite
     */
    public boolean activaEditorLimite = false;

    /**
     * DBD=Activa o desactiva validacion de borrar promocion<br/> se hace una validacion mas para borrar la promocion.
     */
    public boolean activaValidacionBorrarPromocion = false;

    /**
     * DBD=Activa o desactiva el dar formato al textarea<br/>
     * usado en editorClausula.jsp
     */
    public boolean activaFormateoTextArea = true;

    /**
     * DBD=Activa o desactiva mostrar nombre de usuario en lista promo<br/> usado en listados de promocion, carteles tambien.
     */
    public boolean mostrartNombreUsuarioListaProm = false;

    /**
     * DBD=SPFParametro que define nombre de lista de pagos.
     */
    public String NOMBRE_LISTA_PAGOS = "tipoPago";

    /**
     * DBD=SPFParametro que define prorrateo por valor de f�brica en la promoci�n.
     */
    public String PROMOCION_PRORATEO_X_DEFECTO = "N";

    /**
     * DBD=SPFParametro que define prioridad de promoci�n por valor de f�brica.
     */
    public String PROMOCION_PRIORIDAD_X_DEFECTO = "3";

    /**
     * DBD=SPFParametro que define si acumula promoci�n por defecto.
     */
    public String PROMOCION_ACUMULA_X_DEFECTO = "N";

    /**
     * GF SPFParametros que definen valores por defecto para una promocion promoci�n.
     */
    public String PROMOCION_CAMPANIA_X_DEFECTO = "86";

    /**
     * The promocion tipo promo x defecto.
     */
    public String PROMOCION_TIPO_PROMO_X_DEFECTO = "300";

    /**
     * The promocion cod usuario x defecto.
     */
    public String PROMOCION_COD_USUARIO_X_DEFECTO = "hybris";

    /**
     * The promocion tipo origen x defecto.
     */
    public String PROMOCION_TIPO_ORIGEN_X_DEFECTO = "C";

    /**
     * The promocion repite x defecto.
     */
    public String PROMOCION_REPITE_X_DEFECTO = "0";

    /**
     * The promocion tipo ejec x defecto.
     */
    public String PROMOCION_TIPO_EJEC_X_DEFECTO = "I";

    /**
     * The promocion val obj x defecto.
     */
    public String PROMOCION_VAL_OBJ_X_DEFECTO = "N";

    /**
     * The promocion estado x defecto.
     */
    public String PROMOCION_ESTADO_X_DEFECTO = "P";

    /**
     * The promocion descrip x defecto.
     */
    public String PROMOCION_DESCRIP_X_DEFECTO = "";

    /**
     * The promocion objetivo x defecto.
     */
    public String PROMOCION_OBJETIVO_X_DEFECTO = "";

    /**
     * The promocion area x defecto.
     */
    public String PROMOCION_AREA_X_DEFECTO = "";

    /**
     * The promocion uacode defecto.
     */
    public String PROMOCION_UACODE_DEFECTO = "tienda";

    /**
     * The promocion tipodur defecto.
     */
    public String PROMOCION_TIPODUR_DEFECTO = "P";

    /**
     * The promocion redond x defecto.
     */
    public String PROMOCION_REDOND_X_DEFECTO = "";

    /**
     * The promocion opconben x defecto.
     */
    public String PROMOCION_OPCONBEN_X_DEFECTO = "N";

    /**
     * The promocion preafec x defecto.
     */
    public String PROMOCION_PREAFEC_X_DEFECTO = "0";

    /**
     * The promocion simula x defecto.
     */
    public String PROMOCION_SIMULA_X_DEFECTO = "N";

    /**
     * The promocion ctlcode x defecto.
     */
    public String PROMOCION_CTLCODE_X_DEFECTO = "3";

    /**
     * The promocion nombre promo x defecto.
     */
    public String PROMOCION_NOMBRE_PROMO_X_DEFECTO = "";

    /**
     * The promocion tipodesc x defecto.
     */
    public String PROMOCION_TIPODESC_X_DEFECTO = "N";

    /**
     * The promocion fecha inicio x defecto.
     */
    public String PROMOCION_FECHA_INICIO_X_DEFECTO = "";

    /**
     * The promocion fecha fin x defecto.
     */
    public String PROMOCION_FECHA_FIN_X_DEFECTO = "";

    /**
     * The promotionws address url.
     */
    public String PROMOTIONWS_ADDRESS_URL = "";


    /**
     * DBD=SPFParametro que define promoci�n tipo manual<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String PROMOCION_TIPOMANUAL = "G";

    /**
     * DBD=Activa o desactiva el combobox para poder dar un tipo de opraci�n en la promoci�n.
     */
    public boolean activarOpcionTipoEjecucion = true;

    /**
     * DBD=Activa o desactiva que se genere el archivo parcial<br/>
     * usado en ListadoPromocionAction.java
     */
    public String generaArchivoParcialEnabled = "false";
    /**
     * DBD=<br/>
     * usado en ListadoPromocionAction.java<br/>
     * <span style='color:red'><b>Agregar descripci�n</b></span>
     */
    public String validacionPMMActivaAlGrabarPromocion = "false";

    /**
     * DBD=Activa o desactiva que se pueda pasar una
     * promoci�n detenida a vigente desde alg�n editor de promociones<br/>
     * usado en reglas.jsp
     */
    public boolean ponerAVigenteDetenidaDesdeEditorPromociones = false;

    /**
     * DBD=Activa o desactiva que se muestre el nombre de usuario en el editor de reglas.
     */
    public boolean MUESTRA_NOMBRE_USUARIO_REGLA = false;

    /**
     * DBD=Activa o desactiva redondeo comercial<br/> usado en promociones en general.
     */
    public boolean activarRedondeoComercial = false;

    /**
     * DBD=Activa o desactiva uso de condicion beneficio<br/>
     * usado en editorPromocion.jsp
     */
    public boolean activarCondBenef = false;

    /**
     * DBD=Activa o desactiva que se muestre la columna con el detalle de la fecha de envio<br/>
     * usado en listadoPromocion.jsp
     */
    public boolean activaFechaUltEnvio = false;

    /**
     * DBD=Activa o desactiva la opcion de env�o a tienda
     * usado en listadoPromocion.jsp
     */
    public boolean activaEnvioTienda = false;

    /**
     * DBD=Activa o desactiva la opcion de detener turbo
     * usado en listadoPromocion.jsp
     */
    public boolean activaDetenerTurbo = false;

    /**
     * DBD=Activa o desactiva la opcion de redefinir promoci�n
     * usado en listadoPromocion.jsp
     */
    public boolean activaRedefinir = false;

    /**
     * DBD=D�as en que una promoci�n inactiva pasa a hist�rico<br/>
     * usado en PromocionDAO.java
     */
    public long diasInactivaPasaHistorico = 3;

    /**
     * DBD=Activa o desactiva que se muestre codigo y ademas descripcion en la seleccion de items por lista.
     */
    public boolean MUESTRA_CODIGO_Y_DESCRIPCION = true;

    /**
     * DBD=Activa o desactiva que se agreguen 0 a la busqueda por variable.
     */
    public boolean ACTIVA_FORMATEO_BUSQUEDA_VARIABLE = false;
    // -----------------------------</Promocion>----------------------------------

    // -----------------------------<PromocionLimite>-----------------------------
    /**
     * DBD=Activa o desactiva que se pueda editar la distribucion geografica en el editor de promocion con limite.
     */
    public boolean activaPromLimGeografica = false;

    /**
     * DBD=Activa o desactiva que se pueda trabajasr la tabla FUT_PROM_LIMITE_DET.
     */
    public boolean ACTIVA_FUT_PROM_LIMITE_DET = false;

    // -----------------------------</PromocionLimite>----------------------------

    // -----------------------------<Promocion con memoria>-----------------------
    /**
     * DBD=Activa o desactiva el uso hacia PRM_PROM_MEM.
     */
    public boolean ACTIVA_PROM_MEM = false;

    // -----------------------------</Promocion con memoria>----------------------

    // -----------------------------<Qr>------------------------------------------

    /**
     * DBD=ruta de las imagenes qr.
     */
    public String RUTA_IMAGEN_QR = "\\WEB-INF\\classes\\";

    // -----------------------------</Qr>-----------------------------------------

    // -----------------------------<Rp>------------------------------------------

    /**
     * DBD=Activa columna Archivo CRM en Listado Promociones.
     */
    public boolean activarArchivoCRM = false;
    // -----------------------------</Rp>-----------------------------------------

    // -----------------------------<Simulacion>----------------------------------

    /**
     * DBD=Activa o desactiva que se genere archivo en simulacion<br/>
     * en SimuladorAction.java y derivados; si no esta vigente no enviar promo en simulacion y si no esta el parametro activo tampoco
     */
    public boolean activaGeneraArchivoSimulador = true;

    /**
     * DBD=Activa o desactiva mostrar beneficios<br/> usado en simulacion de boleta.
     */
    public boolean ActivaMostrarBeneficiosBoleta = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String simulaClcompanyCode = "C004";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String simulaClretailStoreID = "E633";

    // -----------------------------</Simulacion>---------------------------------

    // -----------------------------<TCP>-----------------------------------------

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int ESTADO_TCP_ACTIVO = 1;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int ESTADO_TCP_INACTIVO = 0;

    // -----------------------------</TCP>----------------------------------------

    // -----------------------------<SPFValidacion cmr>------------------------------

    /**
     * DBD=Activa campos extendidos tipo promocion.
     */
    public boolean generaTipoPromXMLEnabled = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean generaSPlanesEXT = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String splanesConnEXT = "basica";

    // -----------------------------</SPFValidacion cmr>-----------------------------

    // -----------------------------<WebServices-attachment>----------------------

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String urlAttachmentWs = "";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activarWSPromoFull = false;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean activarWSPromoParcial = false;
    // -----------------------------</WebServices-attachment>---------------------

    // -----------------------------<WebServices-flejes>--------------------------

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_flejes = "http://osbdesa.cencosud.corp:8011/Promotions/TCP/Discount/SendDiscountItems";

    // -----------------------------</WebServices-flejes>-------------------------

    // -----------------------------<WebServices-tcp>-----------------------------

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_Tcp_actualizaCabecera = "http://osbdesa.cencosud.corp:8011/Promotions/TCP/CustomerPromotion/UpdateHeader";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_Tcp_actualizacionMontoMaximo = "http://osbdesa.cencosud.corp:8011/Promotions/TCP/Customer/UpdateMaxAmount";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_Tcp_actualizacionVecesUtilizadas = "http://osbdesa.cencosud.corp:8011/Promotions/TCP/Customer/UpdateUsedQuantity";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_Tcp_actualizaMontosUtilizados = "http://osbdesa.cencosud.corp:8011/Promotions/TCP/Customer/UpdateUsedAmount";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_Tcp_crearCabecera = "http://osbdesa.cencosud.corp:8011/Promotions/TCP/CustomerPromotion/CreateHeader";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_Tcp_deleteTcp = "http://osbdesa.cencosud.corp:8011/Promotions/TCP/Customer/DeleteCustomers";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_Tcp_insercionCliente = "http://osbdesa.cencosud.corp:8011/Promotions/TCP/Customer/CreateCustomer";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_Tcp_recuperacionCabezera = "http://osbdesa.cencosud.corp:8011/Promotions/TCP/CustomerPromotion/QueryHeader";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_Tcp_recuperacionMasivaCabeceras = "http://osbdesa.cencosud.corp:8011/Promotions/TCP/CustomerPromotion/QueryHeaderByStatus";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_Tcp_recuperaDetalle = "http://osbprod.cencosud.corp:8101/Promotions/TCP/Customer/QueryCustomers";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_Tcp_insertMasivo = "http://osbdesa.cencosud.corp:8011/Promotions/TCP/CustomerPromotion/InsertMassive";

    /**
     * DBD=Activa o desactiva que se puda borrar un tcp.
     */
    public boolean ACTIVA_BORRAR_TCP = false;

    // -----------------------------</WebServices-tcp>----------------------------

    // -----------------------------<WebServices-variables>-----------------------

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_CSHCCL_Tienda;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_CSHCCL_consultarArticulos;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_CSHCCL_consultarEANS;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_CSHCCL_Marcas;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_CSHCCL_Grupo;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_CSHCCL_consultaPaises;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_CSHCCL_consultaProveedor;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_CSHCCL_Rubro;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_CSHCCL_Seccion;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_CSHCCL_Subrubro;

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public String WS_CSHCCL_UM;

    // -----------------------------</WebServices-variables>----------------------

    // -----------------------------<Xml>-----------------------------------------

    /**
     * DBD=Toma el caracter de cupones a reemplazar.
     */
    public String REEMPLAZA_CAR_CUP_DESDE = "";

    /**
     * DBD=Toma el caracter de cupones a reemplazar y lo reemplaza por el valor indicado.
     */
    public String REEMPLAZA_CAR_CUP_HASTA = "";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean admGeneraXMLRangoPreciosSRX = true;

    /**
     * DBD=Identifica empresa en XML generado.
     */
    public String empresa = "";

    /**
     * DBD=Identifica instancia en XML generado.
     */
    public String instancia = "";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean reducirAtribsXmlEnFile = false;

    /**
     * DBD=<br/> Contiene el numero de registros que se van escribiendo en LISTCOND <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public boolean reducirAtribsXmlEnFile_CONDVALDESC = false;

    /**
     * DBD='Activa o desactiva Append en generacion XML.
     */
    public boolean generaArchivoFullConAppend = false;

    /**
     * DBD=extencion de archivo temporal de generacion de XML.
     */
    public String generaArchivoFullConAppendExt = "tmp";

    /**
     * DBD=<br/> <span style='color:red'><b>Agregar descripci�n</b></span>.
     */
    public int numMaximoRegistroGeneraXMLHijo = 0;

    /**
     * DBD=cantidad maxima de registros que se cargan en la web de listado flag de clientes.
     */
    public int numMaximoRegistroClienteFlag = 0;

    /**
     * DBD=activa o desactiva que se genere la seccion de PRMDESCRIP en el xml.
     */
    public boolean ACTIVA_GENERA_PRMDESCRIP = false;

    // ------------------<PARAMETRO PASAR A VIGENTE>---------------------------------------
    /**
     * SPFParametro utilizado para la visualizacion del boton pasar a vigene.
     */
    public boolean activarBotonVigenteDesdeEditorPromoTodoRol = true;

    // ------------------<FIN>---------------------------------------
    // -----------------------------</Xml>----------------------------------------

    // ------------------------<SPFParametros no usados>-----------------------------

    /**
     * <span style='color:red'><b>SPFParametro no usado, favor validar</b></span>.
     */
    public boolean activarTransmisionXMLexterna = false;

    /**
     * <span style='color:red'><b>SPFParametro no usado, favor validar</b></span>.
     */
    public boolean mailStopPromoEnabled = false;

    /**
     * <span style='color:red'><b>SPFParametro no usado, favor validar</b></span>.
     */
    public String mailStopPromoSubject = "Promociones, Detención de Promoción";

    /**
     * <span style='color:red'><b>SPFParametro no usado, favor validar</b></span>.
     */
    public String mailStopPromoMessage = "Hoy FECHA, El usuario USUNOMB detuvo la promoción: \nCodigo: PRMCODUSR \nDescripcion: PRMDESCRIP";

    /**
     * <span style='color:red'><b>SPFParametro no usado, favor validar</b></span>.
     */
    public String mailStopPromoFrom = "";

    /**
     * <span style='color:red'><b>SPFParametro no usado, favor validar</b></span>.
     */
    public boolean activarAcumulableR = false;

    /**
     * <span style='color:red'><b>SPFParametro no usado, favor validar</b></span>.
     */
    public boolean mailActivePromoEnabled = false;

    /**
     * <span style='color:red'><b>SPFParametro no usado, favor validar</b></span>.
     */
    public String mailActivePromoSubject = "Promociones, Detención de Promoción";

    /**
     * <span style='color:red'><b>SPFParametro no usado, favor validar</b></span>.
     */
    public String mailActivePromoMessage = "Hoy FECHA, El usuario USUNOMB activa la promoción: \nCodigo: PRMCODUSR \nDescripcion: PRMDESCRIP";

    /**
     * <span style='color:red'><b>SPFParametro no usado, favor validar</b></span>.
     */
    public String mailActivePromoFrom = "";

    /**
     * <span style='color:red'><b>SPFParametro no usado, favor validar</b></span>.
     */
    public long activarFtpMsegsEntreFullParciales = 5000;

    /**
     * The activa paso historico cupones todos.
     */
    public boolean activaPasoHistoricoCuponesTodos = false;

    /**
     * The activa estructura generica carteles.
     */
    public boolean activaEstructuraGenericaCarteles = false;

    /**
     * The activa carga oportunidad unica.
     */
    public boolean activaCargaOportunidadUnica = false;

    /**
     * The activa campos precio normal unitario.
     */
    public boolean activaCamposPrecioNormalUnitario = false;

    // ------------------------</SPFParametros no usados>----------------------------

    // ------------------------<Usuarios>-----------------------------------------

    /**
     * The activa validacion usuario url.
     */
    public boolean ACTIVA_VALIDACION_USUARIO_URL = false;

    // ------------------------</Usuarios>-----------------------------------------

    // -----------------------<TIPO_PROMOCION.TIPO_PAGO>----------------------------------

    /**
     * The tipo pago.
     */
    public boolean TIPO_PAGO = false;

    // ------------------<TIPO_PROMOCION.TIPO_PAGO>---------------------------------------

    // -----------------------<PROMOCION.FUNCIONAMIENTO_REDEFINICION>----------------------------------

    /**
     * The funcionalida redefinicion.
     */
    public boolean FUNCIONALIDA_REDEFINICION = false;

    // ------------------<TIPO_PROMOCION.TIPO_PAGO>---------------------------------------

    // -----------------------<CARTELES_FALABELLA.COMPARACION_PRECIOOFERTA>----------------------------------

    /**
     * The comparacion txtpreciooferta.
     */
    /*
     * True: Solo para Falabella, debido a que solicitaron la extraccion de valores por comparacion
     * de texto
     * False: El resto de clientes, el cual, no realiza esta comparacion.
     */
    public boolean COMPARACION_TXTPRECIOOFERTA = false;

    // ------------------<CARTELES_FALABELLA.JERARQUIA_ALTERNATIVA>---------------------------------------

    /**
     * The activar jerarquia alternativa.
     */
    public boolean ACTIVAR_JERARQUIA_ALTERNATIVA = false;

    // ------------------<CARTELES_FALABELLA.COMPARACION_PRECIOOFERTA>---------------------------------------

    // ------------------<PROMO_FALABELLA.REDONDEOXZONAS>---------------------------------------

    /**
     * The activar redondeo zonas.
     */
    public boolean ACTIVAR_REDONDEO_ZONAS = false;

    // ------------------<PROMO.VARIABLES_EN_PROMOCION_LIMITES>---------------------------------------

    /**
     * The activar variables promocion con limite.
     */
    public boolean activarVariablesPromocionConLimite = false;

    /**
     * The activar variables promocion con memoria.
     */
    public boolean activarVariablesPromocionConMemoria = false;

    // ------------------<PROMO.activaUsuarioCaducos>---------------------------------------

    /**
     * The activa usuario caducos.
     */
    public boolean activaUsuarioCaducos = false;

    // ------------------<PROMO.activaPromocionConCompletion>---------------------------------------

    /**
     * The activa promocion con completion.
     */
    public boolean activaPromocionConCompletion = false;

    // ------------------<PROMO.activaPromocionConCompletion>---------------------------------------

    /**
     * The activa atributo cae en carteles.
     */
    public boolean activaAtributoCaeEnCarteles = true;

    /**
     * The activa descripcion consulta productos.
     */
    // ------------------<PROMO.activaDescripcionConsultaProductos>---------------------------------------
    public boolean activaDescripcionConsultaProductos = false;

    /**
     * The activa generacion codigo corto EAN 13.
     */
    // ------------------<PROMO.activaGeneracionCodigoCortoEAN13>---------------------------------------
    public boolean activaGeneracionCodigoCortoEAN13 = false;

    /**
     * The valor pesos por puntos.
     */
    public int valorPesosPorPuntos = 150;

    /**
     * The activa seguir codigos jerarquias con validacion.
     */
    public boolean activaSeguirCodigosJerarquiasConValidacion = true;

    /**
     * DBD=Activa o desactiva que se use un procedimiento almacenado para borrar campa�a, en vez del c�digo en java.
     */

    public boolean ACTIVA_PROCEC_ALM = false;

    /**
     * The limite muestra cupones paso historico.
     */
    public int limiteMuestraCuponesPasoHistorico = 100;

    /**
     * The tipo cartel L lama funcion srx.
     */
    public String tipoCartelLLamaFuncionSrx = "notiene";

    /**
     * The activa agrupa locales.
     */
    public boolean activaAgrupaLocales = false;

    /**
     * The url WSQ rfala.
     */
    public String urlWSQRfala = "http://middlewaretest.falabella.cl/corp/bus/TPD/CORP/producto/v1_0/consultarExistenciaProductoSKU?wsdl";

    /**
     * The modifica salida CPRRJEFF.
     */
    public boolean modificaSalidaCPRRJEFF = false;

    /**
     * The activa ventana horario campa�a.
     */
    public boolean activaVentanaHorarioCampana = false;

    /**
     * The activa ventana carga cod en lista.
     */
    public boolean activaVentanaCargaCodEnLista = true;

    /**
     * The activa lista conecciones.
     */
    public boolean activaListaConecciones = true;

    /**
     * The muestra detener en servicio.
     */
    public boolean muestraDetenerEnServicio = true;

    /**
     * The cambia valor bytes simulador BCD.
     */
    public boolean cambiaValorBytesSimuladorBCD = false;

    /**
     * The activa envio parcial detener en supervision.
     */
    public boolean activaEnvioParcialDetenerEnSupervision = false;

    /**
     * The activa relleno sku lista descuento.
     */
    public boolean activaRellenoSkuListaDescuento = true;

    /**
     * The activa guion siebel.
     */
    public boolean activaGuionSiebel = false;

    /**
     * The remitente correo siebel.
     */
    public String REMITENTE_CORREO_SIEBEL = "test2007@sodimac.cl";

    /**
     * The activa bloqueo usuario.
     */
    public boolean activaBloqueoUsuario = false;

    /**
     * The activa auditoria prom.
     */
    public boolean ACTIVA_AUDITORIA_PROM = false;

    /**
     * The verifica promo redefinicion.
     */
    public boolean verificaPromoRedefinicion = false;

    /**
     * The activa funcionalidad inactivar cartel.
     */
    public boolean activaFuncionalidadInactivarCartel = false;

    /**
     * The desactiva campos editor promocion.
     */
    public boolean desactivaCamposEditorPromocion = false;

    /**
     * The activa tipo impl cupon.
     */
    public boolean activaTipoImplCupon = false;

    /**
     * The activa promocion con medio.
     */
    public boolean activaPromocionConMedio = false;

    /**
     * The activa promocion grupo cliente.
     */
    public boolean activaPromocionGrupoCliente = false;

    /**
     * The Carga simple excel jerarqu�as precio normal.
     */
    // FACH2014-09 agregar la columna Precio Normal a la planilla Excel de tipo de carga simple
    public boolean CargaSimpleExcelJerarquiasPrecioNormal = false;

    /**
     * The activacartelapple.
     */
    // FACH2014-08 CartelTipoApple_28.04.2014
    public boolean activacartelapple = false;

    /**
     * The agrega signo moneda carteles multiprecio.
     */
    public boolean agregaSignoMonedaCartelesMultiprecio = false;

    /**
     * The activa carga excel multiprecio.
     */
    public boolean activaCargaExcelMultiprecio = false;

    /**
     * The activar checkbox para roly pasar vigente.
     */
    // ------------------< APROBADOR DE PROMOCION DE UN USUARIO>---------------------------------------
    public boolean activarCheckboxParaRolyPasarVigente = false;

    // ------------------< FIN>---------------------------------------

    // ------------------< APROBADOR DE PROMOCION DE UN USUARIO>---------------------------------------

    /**
     * The activar aprobador usuario.
     */
    public boolean ACTIVAR_APROBADOR_USUARIO = false;

    // ------------------< APROBADOR CXN WS LA POLAR >---------------------------------------

// public boolean ACTIVAR_SICA= false;
//// public boolean ACTIVAR_WS_LAPOLAR = false;
    /**
     * The url sica.
     */
    //
    public String URL_SICA = "http://10.3.9.244:9018/LaPolarInformixService/LaPolarInformix";
//// public String URL_WS_LAPOLAR = "http://10.3.9.244:9018/LaPolarInformixService/LaPolarInformix";
//
// public String SERVICE_SICA = "PROMOPANGUI";
//// public String SERVICE_WS_LAPOLAR = "PROMOPANGUI";
//
// public String IDEVENTO_SICA = "0";
//// public String IDEVENTO_WS_LAPOLAR = "0";
//
// public String RANGO_CAMPA�A_MINIMO_SICA;
//// public String RANGO_CAMPA�A_MINIMO;
//
// public String RANGO_CAMPA�A_MAXIMO_SICA;
// public String RANGO_CAMPA�A_MAXIMO;

    // ------------------< APROBADOR CXN WS LA POLAR >---------------------------------------

    /**
     * The tiempo busca sem motor.
     */
// en minutos
    public long tiempoBuscaSemMotor = 3;

    /**
     * The tiempo max espera leer datos motor.
     */
    public long tiempoMaxEsperaLeerDatosMotor = 1;
    //

    // Archivos Internet LOCAL 22

    /**
     * The dir archivos net.
     */
    public String DIR_ARCHIVOS_NET = "/opt/pangui/archivointernet";

    /**
     * The ip ambiente destino.
     */
    public String IP_AMBIENTE_DESTINO = "10.159.145.6";                                                                                            // DEFAULT:
    // APUNTA
    // A
    /**
     * The user ftp archivosl22.
     */
    // DESA
    public String USER_FTP_ARCHIVOSL22 = "interfaces";

    /**
     * The pass ftp archivosl22.
     */
    public String PASS_FTP_ARCHIVOSL22 = "interfaces";

    /**
     * The dir destino archivos ftp.
     */
    public String DIR_DESTINO_ARCHIVOS_FTP = "/home/interfaces/";

    // Fin SPFParametros LOCAL 22

    /**
     * The numbase log cron.
     */
    public String numbaseLogCron = "800";

    // SPFParametros xml promociones tipo ou

    /**
     * The tpromo xmlou.
     */
    public String tpromo_xmlou = "ou";

    /**
     * The tpago xmlou.
     */
    public String tpago_xmlou = "cmr";

    /**
     * The rutaxml xmlou.
     */
    public String rutaxml_xmlou = "C:\\";

    /**
     * The sim recargo.
     */
    // SPFParametro para generar xml simulador con recargo
    public boolean sim_recargo = false;

    /**
     * The sim listavales.
     */
    // SPFParametro para generar xml simulador con lista de vales
    public boolean sim_listavales = false;

    /**
     * The sim listavales valprodsap.
     */
    public String sim_listavales_valprodsap = "0";

    /**
     * The sim tasas.
     */
    // SPFParametro para generar xml simulador con tasas
    public boolean sim_tasas = false;

    /**
     * The sim nomjeraquia tasas.
     */
    public String sim_nomjeraquia_tasas = "grupo";

    /**
     * The sim valjeraquia tasas.
     */
    public String sim_valjeraquia_tasas = "0";

    // ------------------< Grupos de exclusion de tiendas: Carga Tedatata Argentina >---------------------------------------

    /**
     * The lista tiendas exclusion carga teradata.
     */
    public String LISTA_TIENDAS_EXCLUSION_CARGA_TERADATA = "";

    // ------------------< Activar Funcionalidad Filtro Area Tematica por Tipo Promocion >---------------------------------------

    /**
     * The activar filtro area tematica tipo promocion.
     */
    public boolean activarFiltroAreaTematicaTipoPromocion = false;

    /**
     * The activar filtro comunicado.
     */
    // -------< Activar Funcionalidad Filtro Comunicado >----------
    public boolean activarFiltroComunicado = false;

    /**
     * The activar opcion porcentaje.
     */
    public boolean activarOpcionPorcentaje = false;

    // SPFParametro Combo Cartel - activar orden

    /**
     * The combocartel orden.
     */
    public boolean combocartel_orden = false;

    /**
     * The combocartel mccode.
     */
    public String combocartel_mccode = "0";

    // SPFParametro Tipo Promocion Herencia

    /**
     * The activa tipopromoherencia.
     */
    public boolean activa_tipopromoherencia = false;

    /**
     * The activa multiple editable.
     */
    public boolean activaMultipleEditable = false;

    /**
     * The activar logica rangos fechas mover promociones.
     */
    // Par�metro EFC - Mover_Promociones_Pangui V_1.0_24072013lserrano (mover promoción a campaña y condicionar fechas)
    public boolean activarLogicaRangosFechasMoverPromociones = false;

    /**
     * The activa apellido usuario.
     */
    public boolean activaApellidoUsuario = false;

    /**
     * The activa logo dinamico cmr puntos.
     */
    public boolean activaLogoDinamicoCmrPuntos = false;

    /**
     * The activa funcionalidad deco colchones.
     */
    public boolean activaFuncionalidadDecoColchones = false;

    /**
     * The activa funcionalidad consumo RESTWEBSERVICE.
     */
    public boolean activaFuncionalidadConsumoRESTWEBSERVICE = false;

    /**
     * The url funcionalidad consumo RESTWEBSERVICE.
     */
    public String urlFuncionalidadConsumoRESTWEBSERVICE = "http://wolframio.falabella.cl:11805/TPD/CORP/Producto/V1_0/FichaTecnicaDescripcionObtener?wsdl";

    /**
     * The url RESTWEBSERVICEQR.
     */
    public String urlRESTWEBSERVICEQR = "http://www.falabella.com/falabella-cl/SKU/product";

    /**
     * The activa carga vestuario.
     */
    public boolean activaCargaVestuario = false;

    /**
     * The activa cambio filtro carteles.
     */
    public boolean activaCambioFiltroCarteles = false;

    /**
     * The dias caduca password.
     */
    public int DIAS_CADUCA_PASSWORD = 0;

    /**
     * The intentos password.
     */
    public int INTENTOS_PASSWORD = 0;

    /**
     * The largo password.
     */
    public int LARGO_PASSWORD = 8;

    // ------------------< SPFParametros para generación y envío de archivos de novedades promociones internet 29/01/2015 OA.
    /**
     * The dir generacion archivo novedades.
     */
    // >---------------------------------------
    public String dirGeneracionArchivoNovedades = "c:\\temp\\xml\\";

    /**
     * The nombre archivo novedades.
     */
    public String nombreArchivoNovedades = "novedades.xml";

    /**
     * The archivo cfg novedades.
     */
    public String archivoCfgNovedades = "c:\\temp\\xml\\novedades_cfg.xml";

    /**
     * The activar ftp archivo novedades.
     */
    public boolean activarFtpArchivoNovedades = false;

    /**
     * The ip destino archivo novedades.
     */
    public String ipDestinoArchivoNovedades = "192.168.150.25";

    /**
     * The user ftp archivo novedades.
     */
    public String userFtpArchivoNovedades = "oalmonacid";

    /**
     * The pass ftp archivo novedades.
     */
    public String passFtpArchivoNovedades = "diciembre2013";

    /**
     * The dir destino archivo novedades.
     */
    public String dirDestinoArchivoNovedades = "Temporal/";

    /**
     * The rango horario parcial novedades.
     */
    public int rangoHorarioParcialNovedades = 6;

    /**
     * The id usuario genera archivo novedades.
     */
    public String idUsuarioGeneraArchivoNovedades = "generaFull";

    // SPFParametros Monitoreo Motor

    /**
     * The adm motor internet enrutador ip.
     */
    public String admMotorInternetEnrutadorIp = "";

    /**
     * The adm motor internet enrutador puerto.
     */
    public int admMotorInternetEnrutadorPuerto = 0;

    // Fin SPFParametros Monitoreo Motor

    // -----------------------<>----------------------------------

    /**
     * The activar usuario de baja cenc ext.
     */
    public boolean activarUsuarioDeBajaCencExt = false;

    // -----------------------<>----------------------------------

    /**
     * The activar filtro reporte cencosud.
     */
    public boolean activarFiltroReporteCencosud = false;

    // -----------------------<>----------------------------------

    /**
     * The activar marca filtro cartel.
     */
    public boolean activarMarcaFiltroCartel = false;

    // Intregacion LAPOCH

    /**
     * The nombre implementacion cliente.
     */
    public String nombreImplementacionCliente = "FAL";                                                                                                    // ESTANDAR
    // -
    // FAL
    // //
    // FAL
    // -
    // FAL
    // //

    /**
     * Codigos Variable SPFJerarquia LA POLAR.
     */

    public int LAPOLAR_CARTELES_CODIGO_AREA = 1;

    /**
     * The lapolar carteles codigo prenda.
     */
    public int LAPOLAR_CARTELES_CODIGO_PRENDA = 2;

    /**
     * The lapolar carteles codigo subprenda.
     */
    public int LAPOLAR_CARTELES_CODIGO_SUBPRENDA = 3;

    /**
     * The lapolar carteles codigo articulo.
     */
    public int LAPOLAR_CARTELES_CODIGO_ARTICULO = 4;

    /**
     * Se contrala acesso al metodo enviaMailSp para los clientes que no tienen el SP.
     */
    public boolean queryUsuarioLaPolar = false;

    /**
     * Se contrala acesso al metodo enviaMailSp para los clientes que no tienen el SP.
     */
    public boolean activarEnviaMailSp = false;

//	/** Lista de Jerarquías usadas en el sistema. */
//	public SPFJerarquiaGenerica listaJerSistema										= new SPFJerarquiaGenerica();
//
//	/** Lista de Nuevas Jerarquias usadas en el sistema Cencosud peru. */
//	public SPFJerarquiaGenerica listaNewJerSistema									= new SPFJerarquiaGenerica();

    /**
     * Desarrolador : rmesina Validaci�n Tipo Promoc�n, versus Tipo de Acumulaci�n Solicitante : Falabella Chile.
     */
    public boolean TIPOPROM_VS_TIPOACUM = false;

    /**
     * Desarrolador : rmesina Validaci�n de carga de articulos en lista con errores Solicitante : Cencosud Argentina.
     */
    public boolean CARGA_ARTICULOS_EN_LISTA_VALIDOS = false;

    /**
     * Desarrolador : rmesina Validaci�n de carga de articulos en lista con errores Solicitante : Cencosud Argentina.
     */
    public boolean MENSAJE_PREFIJO_ASOCIADO = false;

    /**
     * Desarrolador : rmesina Detener Promoci�n en tienda al Borrar en BPA Solicitante : Cencosud Argentina.
     */
    public boolean DETENER_PROMO_AL_BORRAR = false;

    /**
     * Desarrolador : rmesina Busqueda termino semejante (LIKE) al ingresado Solicitante : Cencosud Argentina.
     */
    public boolean NOMBRE_PROMO_LIKE = false;

    /**
     * Activa campos imprimir en (Ripley).
     */

    public boolean ACTIVA_IMPRIMIR_EN = false;

    /**
     * Activa envio de correos de limpieza de Flag (Falabella).
     */

    public boolean activaEnvioMailLimpiezaBd = false;

    /**
     * Controla la cantidad maxima de full diarios a enviar.
     */

    public int ACTIVA_MAXIMO_FULL_DIARIOS = -1;

    /**
     * Controla el tamaño maximo sin comprimir de archivo de clientes generados por defecto 5Mb.
     */
    public long tamanoMaximoSinComprimir = 5242880;

    /**
     * Activa rango unico, en carga de cupones ripley.
     */

    public boolean ACTIVA_RANGO_UNICO = true;

    /**
     * Activa sanear datos promociones repetidas.
     */

    public boolean ACTIVA_SANEAR_DATOS_PROMOCIONES = false;

    /**
     * Asunto correo
     * usado en Mail.java
     */
    public String SUBJECT = "asunto";

    /**
     * Mensaje correo
     * usado en Mail.java
     */
    public String MESSAGE = "mensaje";

    /**
     * Define nombre grupo clientes.
     */
    public String NOMBRE_GRUPOCLIENTES = "Carga automatica";

    /**
     * Define descripción grupo clientes.
     */
    public String DESCRIPCION_GRUPOCLIENTES = "Carga automatica grupo clientes";

    /**
     * Define tipo grupo clientes.
     */
    public String TIPO_GRUPOCLIENTES = "1";

    /**
     * Define duracion grupo clientes.
     */
    public String TIPO_DURACION_GRUPOCLIENTES = "P";

    /**
     * Define identificacion grupo clientes.
     */
    public String TIPO_IDENTIFICACION_GRUPOCLIENTES = "1";

    /**
     * Define fecha desde grupo clientes.
     */
    public String FECDESDE_GRUPOCLIENTES = "";

    /**
     * Define fecha hasta grupo clientes.
     */
    public String FECHASTA_GRUPOCLIENTES = "";

    /**
     * Define cantidad grupo clientes.
     */
    public String CANTIDAD_GRUPOCLIENTES = "0";

    /**
     * Define monto grupo clientes.
     */
    public String MONTO_GRUPOCLIENTES = "0";

    /**
     * Define estado grupo clientes.
     */
    public String ESTADO_GRUPOCLIENTES = "A";

    /**
     * Directorio donde se lee el archivo de grupo clientes.
     */
    public String DIRECTORIO_ARCHIVOS_GRUPOCLIENTES = "C:\\grupos\\";

    /**
     * Nombre archivo grupo clientes.
     */
    public String FILE_NAME_GRUPOCLIENTES = "grupo";

    /**
     * Extension archivo grupo clientes.
     */
    public String FILE_EXTENSION_GRUPOCLIENTES = ".txt";

    /**
     * Directorio respaldo destino archivos grupos clientes leidos.
     */
    public String DIRECTORIO_RESPALDO_GRUPOCLIENTES = "C:\\grupos\\RespaldoGrupos";

    /**
     * Se deberia inactivar el ingreso a la web de Pangui de manera automatica a todos aquellos usuarios que no hayan ingresado por mas de 30 dias.
     */
    public int DIAS_INACTIVIDAD = 30;

    /**
     * Activa envio de correo con autentificacion.
     */
    public boolean ACTIVA_EMAIL_AUTENTIFICACION = false;

    /**
     * Código grupo clientes para carga automática.
     */
    public int CODIGO_GRUPOCLIENTES = 0;

    /**
     * Asunto correo carga automatica grupo clientes.
     */
    public String SUBJECTCARGAAUT = "Carga grupo clientes automatica";

    /**
     * SPFParametro que oculta el valor Rango del campo tipo limite temporal, en las promociones con limite.
     */
    public boolean OCULTA_VALOR_RANGO_PROMLIMITE = false;

    /**
     * SPFParametro que activa campos descuento institucional falabella.
     */
    public boolean ACTIVA_CAMPOS_DESC_INSTITUCIONAL = false;

    /**
     * SPFParametro que activa ventana que contiene las 6 nuevas jerarquias de cencosud Peru SM.
     */
    public boolean ACTIVA_VENTANA_NUEVAS_JERARQUIAS_CENCOSUD_PERU_SM = false;
    // SPFParametros Nuevas Jerarquias Cencosud peru
    /**
     * SPFParametro que define nombre jerarquia de nivel 1.
     */
    public String NOMBRE_JERARQUIA_NIVEL1 = "area";

    /**
     * SPFParametro que define texto jerarquia de nivel 1.
     */
    public String TEXTO_JERARQUIA_NIVEL1 = "Area";

    /**
     * SPFParametro que define lista jerarquia de nivel 1.
     */
    public String LISTA_JERARQUIA_NIVEL1 = "jerarquiaNivelArea";

    /**
     * SPFParametro que define nombre jerarquia de nivel 2.
     */
    public String NOMBRE_JERARQUIA_NIVEL2 = "depto";

    /**
     * SPFParametro que define texto jerarquia de nivel 2.
     */
    public String TEXTO_JERARQUIA_NIVEL2 = "Departamento";

    /**
     * SPFParametro que define lista jerarquia de nivel 2.
     */
    public String LISTA_JERARQUIA_NIVEL2 = "jerarquiaNivelDepart";

    /**
     * SPFParametro que define nombre jerarquia de nivel 3.
     */
    public String NOMBRE_JERARQUIA_NIVEL3 = "nseccion";

    /**
     * SPFParametro que define texto jerarquia de nivel 3.
     */
    public String TEXTO_JERARQUIA_NIVEL3 = "Seccion";

    /**
     * SPFParametro que define lista jerarquia de nivel 3.
     */
    public String LISTA_JERARQUIA_NIVEL3 = "jerarquiaNivelSecc";

    /**
     * SPFParametro que define nombre jerarquia de nivel 4.
     */
    public String NOMBRE_JERARQUIA_NIVEL4 = "categoria";

    /**
     * SPFParametro que define texto jerarquia de nivel 4.
     */
    public String TEXTO_JERARQUIA_NIVEL4 = "Categoria";

    /**
     * SPFParametro que define lista jerarquia de nivel 4.
     */
    public String LISTA_JERARQUIA_NIVEL4 = "jerarquiaNivelCate";

    /**
     * SPFParametro que define nombre jerarquia de nivel 5.
     */
    public String NOMBRE_JERARQUIA_NIVEL5 = "scategoria";

    /**
     * SPFParametro que define texto jerarquia de nivel 5.
     */
    public String TEXTO_JERARQUIA_NIVEL5 = "SubCategoria";

    /**
     * SPFParametro que define lista jerarquia de nivel 5.
     */
    public String LISTA_JERARQUIA_NIVEL5 = "jerarquiaNivelSubCat";

    /**
     * SPFParametro que define nombre jerarquia de nivel 6.
     */
    public String NOMBRE_JERARQUIA_NIVEL6 = "ngrupo";

    /**
     * SPFParametro que define texto jerarquia de nivel 6.
     */
    public String TEXTO_JERARQUIA_NIVEL6 = "GrupoArticulo";

    /**
     * SPFParametro que define lista jerarquia de nivel 6.
     */
    public String LISTA_JERARQUIA_NIVEL6 = "jerarquiaNivelGArt";

    /**
     * SPFParametro que permite visualizacion de alisamiento en edicion de promociones.
     */
    public boolean ACTIVAR_ALISAMIENTO = false;

    /**
     * SPFParametro que permite el paso de promociones inactivas a historico en la carga de genera full automatica.
     */
    public boolean ACTIVAR_PROM_I_HIST_CARGA_FULL_AUTOMATICA = false;

    /**
     * SPFParametro que setea el canal de ventas.
     */
    public String CODIGO_CANAL_VENTAS = "3";

    /**
     * SPFParametro que activa los controles del rol en menu promociones.
     */
    public boolean ACTIVA_CONTROL_ROL_MENUPROMO = false;

    /**
     * SPFParametro que oculta el campo objetivos de la cabecera de la promocion.
     */
    public boolean OCULTA_CAMPO_OBJETIVOS_HEAD_PROMO = false;

    /**
     * SPFParametro que setea a valor por defecto prorrateo entre condiciones.
     */
    public boolean VALOR_POR_DEFECTO_PRORRATEO_ENTRE_CONDICIONES = false;

    /**
     * SPFParametro que activa la comprension del archivo promociones.xml full
     */
    public boolean ACTIVA_COMPRIMIR_ARCHIVO_XML_FULL = false;

    /**
     * SPFParametro que establece la cantidad de articulos a validar contra el ws nuevo de argentina.
     */
    public int ARCHIVO_CONSULTA_ARTICULOS_CANTIDAD = 100;

    /**
     * par�metro que sirve como contingencia por si el nuevo servicio no est� disponible es decir este par�metro deber� deshabilitar la funcionalidad haciendo que las consultas se env�en por el Servicio Original.
     */
    public boolean ARCHIVO_CONSULTA_ARTICULOS_HABILITACION = false;

    /**
     * SPFParametro que activa el uso de los nuevos webservices de nueva jerarquia.
     */
    public boolean ACTIVA_WEBSERVICE_NJ = false;

    /**
     * SPFParametro que setea la direccion de consulta variables.
     */
    public String WS_CONSULTA_VARIABLE = "http://g500603svgkf:7010/ConsultaVariablesPanguiOnline/ConsultaVariablesPanguiOnlineSOAP11";

    /**
     * SPFParametro que setea la direccion de consulta familias.
     */
    public String WS_CONSULTA_FAMILIAS = "http://g500603svgkf:7010/ConsultaFamiliasPanguiOnlineWS/ConsultaFamiliasPanguiOnlineSOAP11";

    /**
     * SPFParametro que setea la direccion del WS Consulta articulos multiple.
     */
    public String WS_CONSULTA_ARTICULOS = "http://g100603sv23k.cencosud.corp:7010/SMAR_ConsultaArticulos_INT2576/ConsultaArticulosPS";

    /**
     * SPFParametro que activa el uso del nuevo web service simulador.
     */
    public boolean ACTIVA_NEW_WEBSERVICE_SIMULADOR = false;

    /**
     * SPFParametro que setea la direccion del nuevo WS simulador.
     */
    public String WS_CONSULTA_NEW_SIMULADOR = "http://g500603svgkf:7010/ServicioSimulacionArticulosPanguiOnline/ConsultaPanguiOnlineSOAP11";

    /**
     * SPFParametro que setea la direccion del motor para reporte de alisamiento.
     */
    public String IP_MOTOR_ALISAMIENTO = "127.0.0.1";

    /**
     * SPFParametro que setea el puerto del motor para reporte de alisamiento.
     */
    public int PUERTO_MOTOR_ALISAMIENTO = 7451;

    /**
     * DBD=Par�metro que define el timeout de la conexi�n por socket.
     */
    public int TIMEOUT_SOCKET_ALISAMIENTO = 1000;

    /**
     * SPFParametro que setea el directorio del API generarhash.
     */
    public String DIR_GENERARHASH = "";

    /**
     * F : generacion full a partir de clientes_full.txt (lo busca en dir de xmls)
     */
    public String COMANDO_GENERARHASH_FULL = "ProyGenerarHash F";

    /**
     * P : actualizacion a partir de clientes_parcial.txt (lo busca en dir de xmls)
     */
    public String COMANDO_GENERARHASH_PARCIAL = "ProyGenerarHash P";

    /**
     * C : genera archivo hash vacio con numReg registros.
     */
    public String COMANDO_GENERARHASH_VACIO = "ProyGenerarHash C";

    /**
     * Directorio respaldo destino archivos clientes_full.txt generados.
     */
    public String DIRECTORIO_RESPALDO_CLIENTES_FULL = "";

    /**
     * Activa envio de correo sin autentificacion.
     */
    public boolean ACTIVA_EMAIL_SIN_AUTENTIFICACION = false;

    /**
     * Activa metodo join() para trabajar con hilos.
     */
    public boolean ACTIVA_METODO_JOIN = false;

    /**
     * Nombre de archivo clientes txt.
     */
    public String NOMBRE_ARCHIVO_CLIENTES = "clientes_full.txt";

    /**
     * Nombre de archivo clientes txt parcial.
     */
    public String NOMBRE_ARCHIVO_CLIENTES_PARCIAL = "clientes_parcial";

    /**
     * Nombre de archivo hash.
     */
    public String NOMBRE_ARCHIVO_HASH = "clientes.hash";

    /**
     * Nombre de archivo hash rar.
     */
    public String NOMBRE_ARCHIVO_HASH_COMPRIMIDO = "clientes.rar";

    /**
     * Nombre de archivo parcial rar.
     */
    public String NOMBRE_ARCHIVO_PARCIAL_COMPRIMIDO = "clientes_parcial.rar";

    /**
     * Ejecutar aplicacion externa generar hash.
     */
    public boolean INVOCAR_API_GENERAR_HASH = false;

    /**
     * Activa comprimir archivo hash de clientes.
     */
    public boolean ACTIVA_COMPRIMIR_ARCHIVO_HASH = false;

    /**
     * Activa boton que elimina archivo de clientes.
     */
    public boolean ACTIVA_BTN_BORRAR_FILE_CLIENTES = false;

    /**
     * Directorio temporal destino archivos clientes.
     */
    public String DIRECTORIO_TEMP_ARCHIVOS_GENERADOS_CLIENTES = "";

    /**
     * Activa directorio temporal de clientes.
     */
    public boolean ACTIVA_DIR_TEMP_ARCHIVOS_GENERADOS_CLIENTES = false;

    /**
     * Activa generacion de parciales de todos los prmcode asociados a la promocion, incluso del historico.
     */
    public boolean ACTIVA_DETENER_ALL_PRMCODE = false;

    /**
     * Activa reporte gestion filtros por nuevas jerarquias.
     */
    public boolean ACTIVA_REPORTE_GESTION_NJ = false;

    /**
     * Setea directorio hash servicio externo consulta clientes.
     */
    public String DIRECTORIO_HASH_SRVCONSCLIENTE = "/pangui/xml/";

    /**
     * Directorio promo.pro hash.
     */
    public String DIRECTORIO_ARCHIVO_PROMO_HASH = "/pangui/";

    /**
     * Directorio donde se guarda el xml de promociones.
     */
    public String DIRECTORIO_XML_REPORTE_ALISAMIENTO = "";

    /**
     * Directorio donde esta el ejecutable del motor para reporte de alisamiento.
     */
    public String DIRECTORIO_EXEC_REPORTE_ALISAMIENTO = "/opt/webapps/pangui/promoSM_local/";

    /**
     * Nombre de Procedimiento almacenado que se activa en modificaciones de promociones.
     */
    public String NOMBRE_PROC_ACTUALIZA_PROMO = "";

    /**
     * Activa reporte gestion filtros por nuevas jerarquias.
     */
    public boolean ACTIVA_PROC_ACTUALIZA_PROMO = false;

    /**
     * Activa carga batch.
     */
    public boolean ACTIVA_INSERT_MASIVO_BATCH = false;

    /**
     * Valida los codigos al agregar clausula, cuando no se pasa por las validaciones habituales lupa y carga por archivo.
     */
    public boolean ACTIVA_VALIDAR_VARIABLES_EN_AGREGAR_CLAUSULA = false;

    /**
     * Activa cupones externos.
     */
    public boolean ACTIVA_CUPONES_EXTERNOS = false;

    /**
     * SPFParametro que oculta el valor monto descuento del campo tipo limite beneficio, en las promociones con limite.
     */
    public boolean OCULTA_VALOR_MONTODESC_PROMLIMITE = false;

    /**
     * Porcentaje cupones externos.
     */
    public int PORCENTAJE_ENVIO_CORREO_CUPON_EXTERNO = 90;

    /**
     * DBD=SPFParametro que define nombre del que envia el correo.
     */
    public String REMITENTE_CORREO_CUPONES_EXTERNOS = "gabriel.pangui@gmail.com";

    /**
     * DBD=SPFParametro que define nombre del que recibe el correo.
     */
    public String DESTINATARIO_CORREO_CUPONES_EXTERNOS = "gfernandez@pangui.com";

    /**
     * Activa libreria XSTREAM para java 1.4
     */
    public boolean ACTIVA_XSTREAM_LIB = false;

    /**
     * LDAP host.
     */
    public String LDAP_HOST = "cencosud.test"; //"cencosud.corp";

    /**
     * Activa LDAP generico.
     */
    public boolean ACTIVA_LDAP_VALIDATION_GENERIC = false;

    /**
     * The activa val password prilogin.
     */
    public boolean ACTIVA_VAL_PASSWORD_PRILOGIN = false;

    /**
     * The cantidad password hist.
     */
    public int CANTIDAD_PASSWORD_HIST = 6;

    /**
     * The activa notificacion push.
     */
    public boolean ACTIVA_NOTIFICACION_PUSH = false;

    /**
     * The usuario code hybris.
     */
    public String USUARIO_CODE_HYBRIS = "hybris";

    /**
     * The veces tcp.
     */
    public String VECES_TCP = "999";

    /**
     * The gclitipo.
     */
    public String GCLITIPO = "0";

    /**
     * The gclimonto.
     */
    public String GCLIMONTO = "";

    /**
     * The gclitipid.
     */
    public String GCLITIPID = "3";

    /**
     * The desc tcp x defecto.
     */
    public String DESC_TCP_X_DEFECTO = "Descripcion por defecto";

    /**
     * The tcp address url.
     */
    public String TCP_ADDRESS_URL = "";

    /**
     * The UR L SER V CUA N OFFE R IMPOR T SR V $ METADATA.
     */
    public String URL_ADDRESS_SERV_CUAN_OFFER_IMPORT_SRV_$METADATA = "";

    /**
     * The url serv cuan offer import srv importheaders.
     */
    public String URL_ADDRESS_SERV_CUAN_OFFER_IMPORT_SRV_IMPORTHEADERS = "";

    /**
     * The activa replica oferta hybris redefinir.
     */
    public boolean ACTIVA_REPLICA_OFERTA_HYBRIS_REDEFINIR = false;


    /**
     * Activa log con la informacion de las promociones asociadas a un usuario que se inhabilira por no registrar actividad en el sistema.
     */
    public boolean LOG_LISTA_PROMOCIONES_USUARIOCADUCO = false;

    /**
     * The activar origen rol.
     */
    //------------------< Activa consulta por origen del rol= P>---------------------------------------
    public boolean activarOrigenRol = false;
    /**
     * The cantidad registros devueltos grupo cli.
     */
    public int CANTIDAD_REGISTROS_DEVUELTOS_GRUPO_CLI = 10000;

    /**
     * Activa integraci�n sap hybris marketing - bpa.
     */
    public boolean ACTIVA_INTEGRACION_SAP_HYBRIS_MARKETING = false;

    /**
     * The activa genera full ecommerce.
     */
    public boolean ACTIVA_GENERA_FULL_ECOMMERCE = false;

    /**
     * The Constant ECOMMERCE_CONSOLA.
     */
    public final String ECOMMERCE_CONSOLA = "consola.generacionarchConsola.ecommerce";

    /**
     * The Constant ECOMMERCE_CONSOLA.
     */
    public final String ECOMMERCE_MENU = "menu.servicios.generacionarch.ecommerce";

    /**
     * The file name ecommerce.
     */
    public String FILE_NAME_ECOMMERCE = "eCommerce";

    /**
     * The cron trigget name.
     */
    public String CRON_TRIGGET_NAME = "MyTrigger";

    /**
     * The cron trigget group.
     */
    public String CRON_TRIGGET_GROUP = "MyTrigger_Group";

    /**
     * The cron trigget cron expression.
     */
    public String CRON_TRIGGET_CRON_EXPRESSION = "0 0/1 * 1/1 * ? *";

    /**
     * The compress gzip file.
     */
    public boolean COMPRESS_GZIP_FILE = false;

    /**
     * The file extension gz.
     */
    public String FILE_EXTENSION_GZ = ".gz";

    /**
     * The file extension zip.
     */
    public String FILE_EXTENSION_ZIP = ".zip";

    /**
     * The file extension xml.
     */
    public String FILE_EXTENSION_XML = ".xml";

    public boolean Verlog = false;

    public int CANTIDAD_FLUSH_EXPORTAR_CUPONES = 200;

    public boolean ACTIVA_VAL_PORCENT_DCTO_MAXIMO_AND_MONTO_DCTO_MAXIMO = false;

    public String MONTO_DCTO_MAXIMO = "0";

    public int PORCENTAJE_DCTO_MAXIMO = 100;


    public String CRON_TRIGGET_NAME_CARGA_CLIENTES = "MyTrigger_CC";

    public String CRON_TRIGGET_GROUP_CARGA_CLIENTES = "MyTrigger_Group_CC";

    public String CRON_TRIGGET_CRON_EXPRESSION_CARGA_CLIENTES = "0 0/1 * 1/1 * ? *";

    public String DIRECTORIO_ARCHIVOS_CLIENTES_CARGA_AUTOMATIZADA;

    public int CANTIDAD_REGISTROS_DEVUELTOS_LIST_PROM_HIST = 10000;

    public String USUCODE_CARGA_CLIENTES_AUTOMATIZADA = "gfernandez";

    public boolean ACTIVAR_CARGA_CLIENTES_AUTOMATIZADA = false;

    public boolean DESACTIVAR_VALIDA_RUT_NUMERICO_CARGA_CLIENTES = false;

    public String DIRECTORIO_ARCHIVOS_BACKUP_CLIENTES_CARGA_AUTOMATIZADA;

    public SPFParametros() {
//		init();
    }

//	private void init() {
//		listaJerSistema.setCodigoDescripcion(0, NOMBRE_jerarquiaNivel1, TEXTO_jerarquiaNivel1);
//		listaJerSistema.setCodigoDescripcion(1, NOMBRE_jerarquiaNivel2, TEXTO_jerarquiaNivel2);
//		listaJerSistema.setCodigoDescripcion(2, NOMBRE_jerarquiaNivel3, TEXTO_jerarquiaNivel3);
//		listaJerSistema.setCodigoDescripcion(3, NOMBRE_jerarquiaNivel4, TEXTO_jerarquiaNivel4);
//	}

    /**
     * Recarga parametros.
     */

}
