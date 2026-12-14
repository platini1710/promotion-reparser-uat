package com.falabella.spf;

import com.falabella.spf.model.jarvis.DiscountList;
import com.falabella.spf.model.jarvis.DiscountListOffering;
import com.falabella.spf.model.jarvis.DlEvent;
import com.falabella.spf.model.jarvis.DlMappingEvent;
import com.falabella.spf.model.jarvis.Promotion;
import com.falabella.spf.model.jarvis.PromotionEvent;
import com.falabella.spf.utils.FileUtils;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;

/**
 * Componente responsable de la lectura y deserialización de datos de promociones y listas de descuento
 * desde el sistema Jarvis.
 *
 * <p>Esta clase proporciona funcionalidad para:
 * <ul>
 *   <li>Leer archivos JSON de promociones desde un directorio configurado</li>
 *   <li>Deserializar cadenas JSON en objetos de promociones (Promotion)</li>
 *   <li>Deserializar cadenas JSON en objetos de listas de descuento (DiscountList)</li>
 *   <li>Deserializar cadenas JSON en objetos de mapeo de listas de descuento (DiscountListOffering)</li>
 * </ul>
 *
 * <p>Utiliza Jackson ObjectMapper configurado para:
 * <ul>
 *   <li>Ignorar propiedades desconocidas durante la deserialización</li>
 *   <li>Excluir valores nulos en la serialización</li>
 *   <li>Manejar fechas en formato ISO 8601 con zona horaria GMT</li>
 * </ul>
 *
 * @author Falabella SPF Team
 * @version 1.0
 * @see Promotion
 * @see DiscountList
 * @see DiscountListOffering
 */
@Component
public class JarvisPromotionReader {

    private final static Logger logger = LogManager.getLogger(JarvisToSpfProcessor.class);

    /**
     * Instancia de ObjectMapper de Jackson configurada para la deserialización de objetos Jarvis.
     * Se configura en el constructor con opciones específicas de formato y manejo de propiedades.
     */
    private final ObjectMapper objectMapper;

    /**
     * Constructor que inicializa el ObjectMapper con la configuración necesaria para
     * procesar correctamente los datos JSON provenientes del sistema Jarvis.
     *
     * <p>Configuraciones aplicadas:
     * <ul>
     *   <li>FAIL_ON_UNKNOWN_PROPERTIES = false: Permite ignorar propiedades JSON no mapeadas en las clases Java</li>
     *   <li>NON_NULL: Solo incluye propiedades no nulas en la serialización</li>
     *   <li>Formato de fecha: yyyy-MM-dd'T'HH:mm:ss.SSS'Z' en zona horaria GMT</li>
     * </ul>
     */
    public JarvisPromotionReader() {
        objectMapper = new ObjectMapper();
        // Permite deserializar JSON con propiedades adicionales no definidas en el modelo
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        // Excluye valores nulos de la serialización para reducir el tamaño del JSON
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        // Configura el formato de fecha ISO 8601 con zona horaria GMT
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
        objectMapper.setDateFormat(sdf);
    }

    /**
     * Lee y deserializa todos los archivos JSON de promociones desde un directorio configurado.
     *
     * <p>Este método escanea el directorio de importación en busca de archivos con extensión .json,
     * deserializa cada archivo en un objeto PromotionEvent y extrae el objeto Promotion contenido
     * en la propiedad 'data' del evento.
     *
     * <p>Si un archivo individual falla durante la deserialización, se registra el error pero
     * el proceso continúa con los archivos restantes, permitiendo procesar parcialmente el lote.
     *
     * @return Lista de objetos Promotion deserializados exitosamente. Puede estar vacía si no hay
     *         archivos o si todos fallaron en la deserialización.
     * @throws Exception Si ocurre un error al listar los archivos del directorio o cualquier otro
     *                   error no relacionado con la deserialización de archivos individuales.
     */
    public List<Promotion> readPromotionsFromDirectory() throws Exception {
        List<Promotion> promotions = new ArrayList<Promotion>();
        try {
            // Obtiene la lista de archivos JSON del directorio de importación configurado
            List<File> jarvisPromotionFiles = FileUtils.listFiles("ParameterEnum.IMPORT_DIRECTORY.getValue()", ".json");
            // Procesa cada archivo individualmente
            for (File file : jarvisPromotionFiles) {
                try {
                    // Deserializa el archivo JSON en un objeto PromotionEvent
                    PromotionEvent jarvisPromotion = objectMapper.readValue(file, PromotionEvent.class);
                    // Extrae el objeto Promotion del wrapper PromotionEvent y lo agrega a la lista
                    promotions.add(jarvisPromotion.data);
                } catch (Exception ex) {
                    // Registra el error pero continúa procesando los demás archivos
                    logger.error(file.getName(), ex);
                }
            }
            return promotions;
        } catch (Exception ex) {
            throw ex;
        }
    }

    /**
     * Deserializa una cadena JSON en un objeto Promotion.
     *
     * <p>Este método recibe una cadena JSON que representa un PromotionEvent completo,
     * la deserializa y extrae el objeto Promotion contenido en la propiedad 'data'.
     * El resultado se retorna como una lista para mantener consistencia con otros métodos
     * de lectura de la clase.
     *
     * @param strJarvisPromotion Cadena JSON que contiene un PromotionEvent con su estructura
     *                           completa (stores, channel, data). No debe ser null.
     * @return Lista conteniendo un único objeto Promotion deserializado. La lista nunca es null
     *         pero puede contener un objeto Promotion con propiedades null si el JSON está vacío.
     * @throws Exception Si la cadena JSON es inválida, no cumple con el formato esperado de
     *                   PromotionEvent, o si ocurre cualquier error durante la deserialización.
     */
    public List<Promotion> readPromoitonFromString(String strJarvisPromotion) throws Exception {
        List<Promotion> promotions = new ArrayList<Promotion>();
        try {
            // Deserializa la cadena JSON en un objeto PromotionEvent
            PromotionEvent jarvisPromotion = objectMapper.readValue(strJarvisPromotion, PromotionEvent.class);
            // Extrae el objeto Promotion del wrapper PromotionEvent
            promotions.add(jarvisPromotion.data);
            return promotions;
        } catch (Exception ex) {
            throw ex;
        }
    }

    /**
     * Deserializa una cadena JSON en un objeto DiscountList (Lista de Descuento).
     *
     * <p>Este método procesa eventos de tipo DlEvent que contienen información sobre
     * listas de descuento. Extrae el objeto DiscountList de la propiedad 'data' del evento.
     *
     * @param strJarvis Cadena JSON que contiene un DlEvent con su estructura completa
     *                  (stores, channel, data). No debe ser null.
     * @return Objeto DiscountList deserializado que contiene información como id, tenant,
     *         panguiCode, name, discountType, y metadatos de auditoría. Puede ser null si
     *         la propiedad 'data' del evento es null.
     * @throws Exception Si la cadena JSON es inválida, no cumple con el formato esperado de
     *                   DlEvent, o si ocurre cualquier error durante la deserialización.
     */
    public DiscountList readDLFromString(String strJarvis) throws Exception {
        try {
            // Deserializa la cadena JSON en un objeto DlEvent (Discount List Event)
            DlEvent discountList = objectMapper.readValue(strJarvis, DlEvent.class);
            // Extrae y retorna el objeto DiscountList del wrapper DlEvent
            return discountList.data;
        } catch (Exception ex) {
            throw ex;
        }
    }

    /**
     * Deserializa una cadena JSON en una lista de objetos DiscountListOffering (Mapeo de Lista de Descuento).
     *
     * <p>Este método procesa eventos de tipo DlMappingEvent que contienen el mapeo entre
     * listas de descuento y ofertas (offerings). Cada DiscountListOffering representa la
     * asociación de un producto/oferta específica con una lista de descuento y su valor
     * de descuento correspondiente.
     *
     * @param strJarvis Cadena JSON que contiene un DlMappingEvent con su estructura completa
     *                  (stores, channel, data). No debe ser null.
     * @return Lista de objetos DiscountListOffering deserializados. Cada elemento contiene
     *         información como id, tenant, discountListId, offeringId, discountValue y
     *         metadatos de auditoría. Puede ser null si la propiedad 'data' del evento es null.
     * @throws Exception Si la cadena JSON es inválida, no cumple con el formato esperado de
     *                   DlMappingEvent, o si ocurre cualquier error durante la deserialización.
     */
    public List<DiscountListOffering> readDLMappingFromString(String strJarvis) throws Exception {
        try {
            // Deserializa la cadena JSON en un objeto DlMappingEvent (Discount List Mapping Event)
            DlMappingEvent discountListOfferings = objectMapper.readValue(strJarvis, DlMappingEvent.class);
            // Extrae y retorna la lista de DiscountListOffering del wrapper DlMappingEvent
            return discountListOfferings.data;
        } catch (Exception ex) {
            throw ex;
        }
    }

}
