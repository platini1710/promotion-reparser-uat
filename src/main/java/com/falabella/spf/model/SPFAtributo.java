package com.falabella.spf.model;

public class SPFAtributo {

    public static String ENTIDAD_PRODUCTO = "Producto";
    public static String ENTIDAD_TRANSACCION = "Transaccion";
    public static String ENTIDAD_CLIENTE = "Cliente";
    public static String ENTIDAD_PAGO = "Pago";
    public static String ENTIDAD_DESCUENTO = "DescItem";

    public static String VARIABLE_CANT_ITEMS = "cant";     //  "cant_items"

    public static String VARIABLE_SUMA_PRECIOS = "suma_precios";
    public static String VARIABLE_MONTO = "monto";
    public static String VARIABLE_COD_PROD = "prod"; //  "cod_prod"
    public static String VARIABLE_SKU = "sku"; //
    public static String VARIABLE_ESTILO = "estilo"; //
    public static String FUNCION_SUBTOTAL = "subtotal"; // usado en ncombos - suma montos
    public static String VARIABLE_COD_CUPON = "cupon"; //  "cod_cupon"
    public static String VARIABLE_COD_ACCION = "accion";

    public static String VARIABLE_MONTO_DESC_ITEM = "mdesc";     //   "monto_desc_item"
    public static String VARIABLE_MONTO_DESC_UNITARIO = "mdescu";    //   "monto_desc_item"
    public static String VARIABLE_PORC_DESC_ITEM = "pdesc";     //   "porc_desc_item"
    public static String VARIABLE_PORC_DESC_ITEM_ADIC = "pdesc_adic"; //   "porc_desc_adic"
    public static String VARIABLE_PRECIO_FIJO = "pfijo";      //   "precio_fijo"


    public static String VARIABLE_TOTAL_TRANS = "total";     // "total_trans"
    public static String VARIABLE_MONTO_PAGO = "monto";    //  "monto_pago"
    public static String VARIABLE_PRECIO = "precio"; //  precio de venta : fala-vigente
    public static String VARIABLE_PRECIO_LISTA = "precio1"; //  precio de lista:  fala-normal , ripley-master
    public static String VARIABLE_PRECIO_LISTA2 = "precio2"; //  precio de lista2

    // desc grupo
    public static String VARIABLE_MONTO_DESC_GRUPO = "mdesc_grupo";      //   descuento al grupo

    public static String VARIABLE_TIPO_PAGO = "tpago";

    public static String VARIABLE_COD_MATRIZ = "matriz";

    public static String VARIABLE_TIPO_EVENTO = "tipo_evento";

    public static String VARIABLE_LISTA_DESCUENTOS = "lista_desc";
    public static String VARIABLE_LISTA_DESC_RANGO = "lista_rango";
    public static String VARIABLE_LISTA_MAS_BARATO_GRATIS = "lista_nx";
    public static String VARIABLE_LISTA_MAS_BARATO_DESC = "lista_nx_desc";
    public static String VARIABLE_LISTA_COMBO = "lista_combo";

    public static String VARIABLE_NUMERO_CUOTAS = "ncuotas";

    public static String VARIABLE_MARCA = "marca";
    public static String VARIABLE_MODELO = "modelo";

    public static String VARIABLE_TIENDA = "tienda";
    public static String VARIABLE_LOCAL = "local";
    public static String VARIABLE_ZONA = "zona";

    public static String VARIABLE_LINEA = "linea";
    public static String VARIABLE_SLINEA = "slinea";
    public static String VARIABLE_CLASE = "clase";
    public static String VARIABLE_SCLASE = "sclase";

    public static String VARIABLE_FAMILIA = "familia";
    public static String VARIABLE_SUBFAMILIA = "subfam";
    public static String VARIABLE_GRUPO = "grupo";
    public static String VARIABLE_CONJUNTO = "conjunto";
    public static String VARIABLE_DEPARTAMENTO = "depto";

    public static String VARIABLE_SUB_TIPO_PAGO = "stpago";

    public static String VARIABLE_PROD_SAP = "prod_sap";
    public static String VARIABLE_UNIDAD_MEDIDA = "umedida";
    public static String VARIABLE_RUBRO = "rubro";
    public static String VARIABLE_SECCION = "seccion";
    public static String VARIABLE_SUB_RUBRO = "srubro";

    public static String LISTA_SORTEO = "lista_sorteo";

    public static String VARIABLE_GRUPO_PRODUCTO1 = "grupo1";
    public static String VARIABLE_GRUPO_PRODUCTO2 = "grupo2";
    public static String VARIABLE_GRUPO_PRODUCTO3 = "grupo3";
    public static String VARIABLE_GRUPO_PRODUCTO4 = "grupo4";

    public static String VARIABLE_ARTICULO = "articulo";
    public static String VARIABLE_DIVISION = "divprov";
    public static String VARIABLE_ESTRUCTURA = "estructura";
    public static String VARIABLE_GRAN_FAMILIA = "granfam";
    public static String VARIABLE_JER_GRUPO = "jerarquiaGrupo";
    public static String VARIABLE_JER_RUBRO = "jerarquiaRubro";
    public static String VARIABLE_JER_SECCION = "jerarquiaSeccion";
    public static String VARIABLE_JER_SUBRUBRO = "jerarquiaSubRubro";
    public static String VARIABLE_MARCA_PROPIA = "mpropia";
    public static String VARIABLE_MEDIDA = "medida";
    public static String VARIABLE_PROVEEDOR = "proveedor";
    public static String VARIABLE_SECTOR = "sector";
    public static String VARIABLE_SUBRUBRO = "subrubro";

    public static String VARIABLE_TCP = "tcp";

    //Integracion LAPOCh

    public static String VARIABLE_AREA = "area";
    public static String VARIABLE_PRENDA = "prenda";
    public static String VARIABLE_SUBPRENDA = "subprenda";
    public static String VARIABLE_PRECIO_AFECTO = "precio_afecto";
    public static String VARIABLE_NOMBRE_AREA = "nombreArea";

    public static String OPERADOR_IGUAL = "=";
    public static String TIPO_DATO_RETORNA_ENTERO = "I";

    private String atrcode;
    private String atrdesc;
    private String atrdisplay;
    private final String atrtipo;
    private String atrtipdat;
    private String valcode;
    private String entnomb;
    private String entcode;
    private String atrcond;
    private String atrbenef;
    private String atrperm;
    private String atrevobj;
    private String atrinfor;
    private String atrhaydefault;
    private String atrdefault;
    private String atrsepmil;
    private String atrcodws;

    public SPFAtributo(String pAtrcode, String pAtrdesc, String pAtrdisplay, String pAtrtipo, String pAtrtipdat,
                       String pValcode, String pEntnomb, String pEntcode, String pAtrcond, String pAtrbenef, String pAtrperm,
                       String pAtrevobj, String pAtrinfor, String pAtrhaydefault, String pAtrdefault, String atrsepmil, String atrcodws) {
        this.atrcode = pAtrcode;
        this.atrdesc = pAtrdesc;
        this.atrdisplay = pAtrdisplay;
        this.atrtipo = pAtrtipo;
        this.atrtipdat = pAtrtipdat;
        this.valcode = pValcode;
        this.entnomb = pEntnomb;
        this.entcode = pEntcode;
        this.atrcond = pAtrcond;
        this.atrbenef = pAtrbenef;
        this.atrperm = pAtrperm;
        this.atrevobj = pAtrevobj;
        this.atrinfor = pAtrinfor;
        this.atrhaydefault = pAtrhaydefault;
        this.atrdefault = pAtrdefault;
        this.atrsepmil = atrsepmil;
        this.atrcodws = atrcodws;
    }

    public SPFAtributo() {
        atrcode = "";
        atrdesc = "";
        atrdisplay = "";
        atrtipo = "";
        atrtipdat = "";
        valcode = "";
        entnomb = "";
        entcode = "";
        atrcond = "";
        atrbenef = "";
        atrperm = "";
        atrevobj = "";
        atrinfor = "";
        atrhaydefault = "";
        atrdefault = "";
        atrcodws = "";
    }

    public String getAtrcode() {
        return atrcode;
    }

    public String getAtrdesc() {
        return atrdesc;
    }

    public String getAtrdisplay() {
        return atrdisplay;
    }

    public String getAtrtipo() {
        return atrtipo;
    }

    public String getAtrtipdat() {
        return atrtipdat;
    }

    public String getValcode() {
        return valcode;
    }

    public String getEntnomb() {
        return entnomb;
    }

    public String getEntcode() {
        return entcode;
    }

    public String getAtrcond() {
        return atrcond;
    }

    public String getAtrbenef() {
        return atrbenef;
    }

    public String getAtrperm() {
        return atrperm;
    }

    public String getAtrevobj() {
        return atrevobj;
    }

    public String getAtrinfor() {
        return atrinfor;
    }

    public void setAtrcode(String pAtrcode) {
        atrcode = pAtrcode;
    }

    public void setAtrdesc(String pAtrdesc) {
        atrdesc = pAtrdesc;
    }

    public void setAtrdisplay(String pAtrdisplay) {
        atrdisplay = pAtrdisplay;
    }

    public void setAtrtipo(String pAtrtipo) {
        atrtipdat = pAtrtipo;
    }

    public void setAtrtipdat(String pAtrtipdat) {
        atrtipdat = pAtrtipdat;
    }

    public void setValcode(String pValcode) {
        valcode = pValcode;
    }

    public void setEntnomb(String pEntnomb) {
        entnomb = pEntnomb;
    }

    public void setEntcode(String pEntcode) {
        entcode = pEntcode;
    }

    public void setAtrcond(String pAtrcond) {
        atrcond = pAtrcond;
    }

    public void setAtrbenef(String pAtrbenef) {
        atrbenef = pAtrbenef;
    }

    public void setAtrperm(String pAtrperm) {
        atrperm = pAtrperm;
    }

    public void setAtrevobj(String pAtrevobj) {
        atrevobj = pAtrevobj;
    }

    public void setAtrinfor(String pAtrinfor) {
        atrinfor = pAtrinfor;
    }

    public String getAtrdefault() {
        return atrdefault;
    }

    public void setAtrdefault(String atrdefault) {
        this.atrdefault = atrdefault;
    }

    public String getAtrhaydefault() {
        return atrhaydefault;
    }

    public void setAtrhaydefault(String atrhaydefault) {
        this.atrhaydefault = atrhaydefault;
    }

    public String getAtrsepmil() {
        return atrsepmil;
    }

    public void setAtrsepmil(String atrsepmil) {
        this.atrsepmil = atrsepmil;
    }

    public String getAtrcodws() {
        return atrcodws;
    }

    public void setAtrcodws(String atrcodws) {
        this.atrcodws = atrcodws;
    }

    public static boolean esSkuProd(String codigo) {
        codigo = codigo.trim();// 01/10/2008 - Mario Maldonado: pueden venir codigos con espacios, ej> "sku      "
        if (SPFAtributo.VARIABLE_COD_PROD.equals(codigo)) {
            return true;
        } else return SPFAtributo.VARIABLE_SKU.equals(codigo);
    }

    public static boolean esSkuProdEstilo(String codigo) {
        codigo = codigo.trim();// 01/10/2008 - Mario Maldonado: pueden venir codigos con espacios, ej> "sku      "
        if (SPFAtributo.VARIABLE_COD_PROD.equals(codigo)) {
            return true;
        } else if (SPFAtributo.VARIABLE_SKU.equals(codigo)) {
            return true;
        } else return SPFAtributo.VARIABLE_ESTILO.equals(codigo);
    }

    public static boolean esEstilo(String codigo) {
        codigo = codigo.trim();// 01/10/2008 - Mario Maldonado: pueden venir codigos con espacios, ej> "sku      "
        //
        return SPFAtributo.VARIABLE_ESTILO.equals(codigo);
    }

    //multiple editable
    public static boolean esGrupoProducto(String codigo) {
        codigo = codigo.trim();

        if (SPFAtributo.VARIABLE_GRUPO_PRODUCTO1.equals(codigo)) {
            return true;
        }
        if (SPFAtributo.VARIABLE_GRUPO_PRODUCTO2.equals(codigo)) {
            return true;
        }
        if (SPFAtributo.VARIABLE_GRUPO_PRODUCTO3.equals(codigo)) {
            return true;
        }
        return SPFAtributo.VARIABLE_GRUPO_PRODUCTO4.equals(codigo);
    }

    public static int nivelJerarquia(String codigo) {
        codigo = codigo.trim();
        if (SPFAtributo.VARIABLE_AREA.equals(codigo)) {
            return 1;
        } else if (SPFAtributo.VARIABLE_PRENDA.equals(codigo)) {
            return 2;
        } else if (SPFAtributo.VARIABLE_SUBPRENDA.equals(codigo)) {
            return 3;
        } else {
            return 4;
        }
    }


}
