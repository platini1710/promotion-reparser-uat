package com.falabella.spf.constants;

import java.util.Arrays;
import java.util.List;
import java.util.Map;


public class Constants {
    public static final String TOTTUS_PERU = "TOTTUS_PERU";
    public static final String FALABELLA_PERU = "FALABELLA_PERU";
    public static final String FALABELLA_CHILE = "FALABELLA_CHILE";
    public static final String TOTTUS_CHILE = "TOTTUS_CHILE";
    public static final String FALABELLA_COLOMBIA = "FALABELLA_COLOMBIA";
    public static final String TOPE = "tope";
    public static final String FACL = "facl";
    public static final String FAPE = "fape";
    public static final String TOCL = "tocl";
    public static final String FACO = "faco";
    public static final String EVENT_TYPE = "eventType";
    public static final String EVENT_ID = "eventId";
    public static final String PUBLISHED = "promotionPublished";
    public static final String DISABLED = "promotionDisabled";
    public static final List<String> VALID_EVENTS = Arrays.asList(PUBLISHED, DISABLED);
    public static final List<String> VALID_SELLERS = Arrays.asList(FALABELLA_PERU, FALABELLA_CHILE, TOTTUS_PERU, TOTTUS_CHILE, FALABELLA_COLOMBIA);
    public static final int MAX_PARALELL_API_CALLS = 10;

    public static final String DL_CREATED = "discountListCreated";
    public static final String DL_UPDATED = "discountListUpdated";
    public static final String DL_MAPPING_CREATED = "discountListOfferingMappingsCreated";
    public static final String DL_MAPPING_DELETED = "discountListOfferingMappingsDeleted";
    public static final List<String> VALID_DL_EVENTS = Arrays.asList(DL_UPDATED, DL_MAPPING_CREATED, DL_MAPPING_DELETED,DL_CREATED);
    public static final List<String> VALID_DL_MAPPING_EVENTS = Arrays.asList(DL_MAPPING_CREATED, DL_MAPPING_DELETED);
    public static final List<String> VALID_PROMOTION_EVENTS = Arrays.asList(PUBLISHED, DISABLED);
    // JARVIS 
    public static final String UPDATE_PROMOTION = "/promotions/{promotionId}?tenant={tenantId}";
    public static final String GET_DISCOUNT_LIST = "/discount-lists/{discountListId}?tenant={tenantId}";
    public static final String GET_DISCOUND_LIST_MAPPING = "/discount-list-offering-mappings?tenant={tenantId}&discountListId={discountListId}&limit={limit}&page={page}";

    // Payment options
    public static final String PINPAD_CARD = "PINPAD_CARD";
    public static final String WALLET = "WALLET";

    // Payment issuer
    public static final String CMR_CREDIT_CARD = "CMR_CREDIT_CARD";
    public static final String BANCO_FALABELLA_DEBIT_CARD = "BANCO_FALABELLA_DEBIT_CARD";
    public static final String EXTERNAL_DEBIT_CARD = "EXTERNAL_DEBIT_CARD";
    public static final String EXTERNAL_CREDIT_CARD = "EXTERNAL_CREDIT_CARD";

    //===================== Pangui ===============================

    // Rules
    public static final String CUSTOMER_COMPLIES_HEADER = "SiClienteCumpleQue";
    public static final String CHEAPER_ITEM_HEADER = "ItemMasBaratoGratis";
    public static final String CONDITION_DISCOUNT_HEADER = "DescuentoACondicion";
    public static final String GIFT_CONDITIONS_HEADER = "RegaloCondiciones";
    public static final String TOTAL_DISCOUNT_CONDITION_HEADER = "DescAlTotal";
    public static final String COMBO_CONDITIONS_HEADER = "ComboCondiciones";
    public static final String APPLY_COMBO_CONDITIONS_HEADER = "AplicaCombo";
    public static final String ITEM_EXISTS_HEADER = "SiExisteItem";
    public static final String PAYMENT_COMPLIES_HEADER = "SiPagoCumpleQue";
    public static final String MINIMUM_AMOUNT_HEADER = "MontoMinimo";
    public static final String POR_CADA_HEADER = "PorCada";
    public static final String RANGE_AMOUNT_QUANTITY_HEADER = "RangoMontoCant";
    public static final String FOR_EVERY_ITEM_HEADER = "ParaTodoItem";
    public static final String COMPLIES_HEADER = "SiCumpleQue";
    public static final String COUPON_HEADER = "EntregaCupon";
    public static final String DISCOUNT_LIST_HEADER = "ListaDescuentos";
    public static final String CHEAPER_ITEM_WITH_DESC_HEADER = "ItemMasBaratoConDesc";
    public static final String ITEM_DISCOUNT_HEADER = "DescuentoItems";
    public static final String DELIVERY_PRODUCT = "EntregaProducto";
    public static final String CUSTOMER_GROUP_COMPLIES_HEADER = "SiGrupoCliCumpleQue";

    // Rules Type
    public static final String PANGUI_CONDITION_TYPE = "C";
    public static final String PANGUI_BENEFIT_TYPE = "B";

    // Variables
    public static final String SKU = "sku";
    public static final String AMOUNT = "monto";
    public static final String DEPARTMENT = "depto";
    public static final String LINEA = "linea";
    public static final String SUB_LINEA = "slinea";
    public static final String CLASE = "clase";
    public static final String SUB_CLASE = "sclase";
    public static final String BRAND = "marca";
    public static final String GROUP = "grupo";
    //    public static final String SET = "conjunto";
    public static final String QUANTITY = "cant";
    public static final String FIXED_PRICE = "pfijo";
    public static final String PERCENTAGE_OFF = "pdesc";
    public static final String ADDITIONAL_PERCENTAGE_OFF = "pdesc_adic";
    public static final String FLAG = "flag";
    public static final String SUBTOTAL = "subtotal";
    public static final String GROUP_DISCOUNT = "mdesc_grupo";
    public static final String SIMPLE_DISCOUNT = "mdesc";
    public static final String STORE = "tienda";
    public static final String CUSTOMER_TYPE = "tcliente";
    public static final String PAYMENT_TYPE = "tpago";
    public static final String PAYMENT_SUBTYPE = "stpago";
    public static final String CUPON = "cupon";
    public static final String DISCOUNT_LIST = "lista_desc";
    public static final String PRECIO_AFECTO = "precio_afecto";
    public static final String PRODUCT_TYPE = "tprod";
    public static final String STYLE_ID = "estilo";
    public static final String PRODUCT_CONCESSION = "acc_inc_noafec_xdef";
    public static final String SEASON = "tempo";

    // operators
    public static final String IN = "in";
    public static final String EQUAL_TO = "=";
    public static final String PANGUI_OR = "O";
    public static final String PANGUI_AND = "Y";

    // TOPE
    public static final List<String> TOPE_PAYMENT_CLIENT_TYPES = Arrays.asList("1", "11", "10", "100", "110", "111", "1010", "1111", "101010");
    public static final List<String> TOPE_EMPLOYEE_CLIENT_TYPES = Arrays.asList("110", "1010", "1111", "111111");

    // FAPE
    public static final List<String> FAPE_PAYMENT_CLIENT_TYPES = Arrays.asList("000111", "001111", "101010", "000100", "000001", "000110", "001010", "000010");
    public static final String COMBO_PROMO_FLAG = "nxsoles";

    // Attributes
    public static final String ATTRIBUTE_QTYTODISCOUNT = "promotion.item.qtyToDiscount";
    public static final String ATTRIBUTE_QTYTOBUY = "promotion.item.qtyToBuy";
    public static final String ATTRIBUTE_PAYMENT_OPTION = "payment.option.value";
    public static final String ATTRIBUTE_PAYMENT_ISSUER = "payment.issuer.value";

    // Dashboard Events
    public static final String EVENT_RECEIVED = "eventReceived";
    public static final String EVENT_PROCESSED = "eventProcessed";
    public static final String EVENT_FAILED = "eventFailed";

    // Log Messages
    public static final String EVENTS_FAILED_LOG = "Promotion processing failed.";
    public static final String EVENTS_COMPLETED_LOG = "Promotion processing completed.";

    public static final List<String> PRODUCT_CONDITION_CODES = Arrays.asList(ITEM_EXISTS_HEADER, FOR_EVERY_ITEM_HEADER);

    // discount types
    public static final String FIXED_PRICE_DISCOUNT_VALUE = "Fixed price";
    public static final String AMOUNT_OF_DISCOUNT_VALUE = "Amount off";
    public static final String PERCENTAGE_OFF_DISCOUNT_VALUE = "Percentage off";

    public static final String ITEM_DISCOUNT_OFFER_VALUE = "Item discount";
    public static final String BXGY_DISCOUNT_OFFER_VALUE = "BXGY discount";
    public static final String GROUP_DISCOUNT_OFFER_VALUE = "Group discount";
    public static final String COUPON_DISCOUNT_OFFER_VALUE = "Add Coupon To cart";
    public static final String DISCOUNT_LIST_OFFER_VALUE = "Discount list";

    public static final List<String> ITEM_CLAUSE_LIST = Arrays.asList("sku", "prod", "marca", "depto", "familia", "subfam", "grupo", "conjunto", "linea", "sublinea", "clase", "subclase", "division", "sdepto", "grupo", "estilo", "tprod",
            "temporada");

    public static final List<String> HIERARCHY_CLAUSE_LIST = Arrays.asList("marca", "depto", "familia", "subfam", "grupo", "conjunto", "linea", "sublinea", "clase", "subclase", "division", "sdepto", "grupo", "estilo");

    // API Retry constants
    public static final int API_RETRY_LIMIT = 3;
    public static final int RETRY_API_DELAY_IN_SECONDS = 1;
    public static final String[] SKU_MAPPER_API_RETRIABLE_ERRORS = new String[]{"error code: 520", "502 Bad Gateway", "500 Internal Server Error"};

    // TOPE Promotion Type and Flags Map
    public static final Map<String, String> TOPE_PROMOTION_TYPES =  Map.of(
            "combo cmr", "7",
            "gancho", "G",
            "nxcantidad cmr", "10",
            "nxcantidad tmp", "Nx",
            "nxprecio cmr", "06",
            "nxprecio tmp", "NxM",
            "2do item", "111",
            "2do item cmr", "15",
            "item a sol cmr", "20",
            "item a sol tmp", "21"
    );

    // FAPE Promotion Type and Flags Map
    public static final Map<String, String> FAPE_PROMOTION_TYPES = Map.ofEntries(
            Map.entry("combo cmr", "7"),
            Map.entry("gancho", "G"),
            Map.entry("cmrnxprecio", "6"),
            Map.entry("cmrnxm", "10"),
            Map.entry("cuponsku", "14"),
            Map.entry("descempl", "90"),
            Map.entry("nxprecio", "106"),
            Map.entry("nxm", "110"),
            Map.entry("cmr%", "1"),
            Map.entry("cmrauto", "3"),
            Map.entry("cmrcombo", "7"),
            Map.entry("cmrextra", "9"),
            Map.entry("cuponsimp", "11"),
            Map.entry("multibenef", "88"),
            Map.entry("%desc", "101"),
            Map.entry("auto", "102"),//INCLUDE 102 AS AUTO TO DEFAULT
            Map.entry("combo", "107"),
            Map.entry("extra", "109"),
            Map.entry("nxdesc", "111")
    );
    // TOCL Promotion Type and Flags Map
    public static final Map<String, String> TOCL_PROMOTION_TYPES = Map.ofEntries(
            Map.entry("combo cmr", "7"),
            Map.entry("gancho", "G"),
            Map.entry("cmrnxprecio", "6"),
            Map.entry("cmrnxm", "10"),
            Map.entry("cuponsku", "14"),
            Map.entry("descempl", "90"),
            Map.entry("nxprecio", "106"),
            Map.entry("nxm", "110"),
            Map.entry("cmr%", "1"),
            Map.entry("cmrauto", "3"),
            Map.entry("cmrcombo", "7"),
            Map.entry("cmrextra", "9"),
            Map.entry("cuponsimp", "11"),
            Map.entry("multibenef", "88"),
            Map.entry("%desc", "101"),
            Map.entry("auto", "103"),
            Map.entry("combo", "107"),
            Map.entry("extra", "109"),
            Map.entry("nxdesc", "111")
    );
    // FACL Promotion Type and Flags Map
    public static final Map<String, String> FACL_PROMOTION_TYPES = Map.ofEntries(
            Map.entry("combo cmr", "07"),
            Map.entry("gancho", "G"),
            Map.entry("cmrnxprecio", "06"),
            Map.entry("cmrnxm", "10"),
            Map.entry("cuponsku", "14"),
            Map.entry("descempl", "90"),
            Map.entry("nxprecio", "106"),
            Map.entry("nxm", "110"),
            Map.entry("cmr%", "01"),
            Map.entry("cmrauto", "03"),
            Map.entry("cmrcombo", "07"),
            Map.entry("cmrextra", "09"),
            Map.entry("cuponsimp", "11"),
            Map.entry("multibenef", "88"),
            Map.entry("%desc", "101"),
            Map.entry("auto", "103"),
            Map.entry("combo", "107"),
            Map.entry("extra", "109"),
            Map.entry("nxdesc", "111")
    );
    // FACO Promotion Type and Flags Map
    public static final Map<String, String> FACO_PROMOTION_TYPES = Map.ofEntries(
            Map.entry("combo cmr", "07"),
            Map.entry("gancho", "G"),
            Map.entry("cmrnxprecio", "06"),
            Map.entry("cmrnxm", "10"),
            Map.entry("cuponsku", "14"),
            Map.entry("descempl", "90"),
            Map.entry("nxprecio", "106"),
            Map.entry("nxm", "110"),
            Map.entry("cmr%", "01"),
            Map.entry("cmrauto", "03"),
            Map.entry("cmrcombo", "07"),
            Map.entry("cmrextra", "09"),
            Map.entry("cuponsimp", "11"),
            Map.entry("multibenef", "88"),
            Map.entry("%desc", "101"),
            Map.entry("auto", "103"),
            Map.entry("combo", "107"),
            Map.entry("extra", "109"),
            Map.entry("nxdesc", "111")
    );
    // Jarvis proration values
    public static final String PRORATE_OVER_CONDITION_ITEMS = "Prorate over condition items";
    public static final String PRORATE_OVER_ACTION_ITEMS = "Prorate over action items";
    public static final String PRORATE_OVER_CONDITION_AND_ACTION_ITEMS = "Prorate over condition and action items";
    public static final String NO_PRORATE = "No proration";
    public static final String PRORATE_OVEER_ALL_ITEMS_IN_CART = "Prorate over all items in cart";
    public static final String PRORATE_AT_CART_TOTAL = "Prorate at cart total";
    public static final String PRORATE_OVER_PROMOTED_ITEMS = "Prorate over promoted items";

    // Pangui proration values
    public static final String PANGUI_PRORATE_OVER_CONDITION_ITEMS = "C"; //	Prorrateo entre condiciones
    public static final String PANGUI_PRORATE_OVER_ACTION_ITEMS = "B";    //	Prorrateo entre beneficios
    public static final String PANGUI_NO_PRORATE = "N"; //	No prorratear
    public static final String PANGUI_PRORATE_OVER_CONDITION_AND_ACTION_ITEMS = "P"; //	Prorrateo entre cond y benef
    public static final String PANGUI_PRORATE_OVEER_ALL_ITEMS_IN_CART = "T"; //	Prorrateo entre todos los items
    public static final String PANGUI_PRORATE_TO_DISCOUNT_TOTAL = "D"; //	Descuento al total
    public static final String PANGUI_AUTOMATIC_PRORATE = "A"; //	Prorateo automatico
}
