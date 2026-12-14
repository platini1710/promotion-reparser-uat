import docx
from docx.shared import Inches, Pt, RGBColor
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.enum.table import WD_TABLE_ALIGNMENT, WD_ALIGN_VERTICAL
from docx.oxml import OxmlElement, parse_xml
from docx.oxml.ns import nsdecls, qn

def set_cell_background(cell, hex_color):
    shading_elm = parse_xml(f'<w:shd {nsdecls("w")} w:fill="{hex_color}"/>')
    cell._tc.get_or_add_tcPr().append(shading_elm)

def set_cell_margins(cell, top=100, bottom=100, left=150, right=150):
    tcPr = cell._tc.get_or_add_tcPr()
    tcMar = OxmlElement('w:tcMar')
    for m, val in [('top', top), ('bottom', bottom), ('left', left), ('right', right)]:
        node = OxmlElement(f'w:{m}')
        node.set(qn('w:w'), str(val))
        node.set(qn('w:type'), 'dxa')
        tcMar.append(node)
    tcPr.append(tcMar)

def add_header_styled(doc, text, level):
    p = doc.add_heading(text, level=level)
    p.paragraph_format.space_before = Pt(14)
    p.paragraph_format.space_after = Pt(6)
    p.paragraph_format.keep_with_next = True
    for run in p.runs:
        if level == 1:
            run.font.size = Pt(18)
            run.font.color.rgb = RGBColor(0, 51, 102) # Dark Navy
            run.bold = True
        elif level == 2:
            run.font.size = Pt(14)
            run.font.color.rgb = RGBColor(0, 102, 153) # Steel Blue
            run.bold = True
        elif level == 3:
            run.font.size = Pt(12)
            run.font.color.rgb = RGBColor(51, 51, 51) # Charcoal
            run.bold = True
    return p

def format_table(table, col_widths, headers, data):
    table.alignment = WD_TABLE_ALIGNMENT.CENTER
    table.autofit = False

    # Header Row
    hdr_cells = table.rows[0].cells
    for i, header_text in enumerate(headers):
        hdr_cells[i].text = header_text
        set_cell_background(hdr_cells[i], "003366")
        set_cell_margins(hdr_cells[i], top=120, bottom=120, left=140, right=140)
        p = hdr_cells[i].paragraphs[0]
        p.alignment = WD_ALIGN_PARAGRAPH.LEFT
        for run in p.runs:
            run.font.bold = True
            run.font.size = Pt(9.5)
            run.font.color.rgb = RGBColor(255, 255, 255)

    # Data Rows
    for row_idx, row_data in enumerate(data):
        row_cells = table.add_row().cells
        bg_color = "F7F9FB" if row_idx % 2 == 1 else "FFFFFF"
        for col_idx, cell_value in enumerate(row_data):
            row_cells[col_idx].text = str(cell_value)
            set_cell_background(row_cells[col_idx], bg_color)
            set_cell_margins(row_cells[col_idx], top=80, bottom=80, left=140, right=140)
            p = row_cells[col_idx].paragraphs[0]
            for run in p.runs:
                run.font.size = Pt(9)
                run.font.color.rgb = RGBColor(40, 40, 40)

    # Set column widths
    for row in table.rows:
        for idx, width in enumerate(col_widths):
            row.cells[idx].width = width

def build_document():
    doc = docx.Document()

    # Page Margins
    for section in doc.sections:
        section.top_margin = Inches(1)
        section.bottom_margin = Inches(1)
        section.left_margin = Inches(1)
        section.right_margin = Inches(1)

    # --- PORTADA / TÍTULO PRINCIPAL ---
    title_p = doc.add_paragraph()
    title_p.paragraph_format.space_before = Pt(30)
    title_p.paragraph_format.space_after = Pt(4)
    run_sub = title_p.add_run("FALABELLA TECH · CORE COMMERCE · POS DCS\n")
    run_sub.font.size = Pt(11)
    run_sub.font.bold = True
    run_sub.font.color.rgb = RGBColor(100, 150, 50) # Falabella Green-ish

    run_title = title_p.add_run("Documento de Especificación Técnica y Arquitectura\nJarvis Pangui Transformer (APP02269)")
    run_title.font.size = Pt(24)
    run_title.font.bold = True
    run_title.font.color.rgb = RGBColor(0, 51, 102)

    meta_p = doc.add_paragraph()
    meta_p.paragraph_format.space_before = Pt(10)
    meta_p.paragraph_format.space_after = Pt(25)
    run_meta = meta_p.add_run("Versión: 1.0.0 | Ambiente: UAT / Local / Producción | Fecha: Diciembre 2026")
    run_meta.font.size = Pt(9.5)
    run_meta.font.italic = True
    run_meta.font.color.rgb = RGBColor(120, 120, 120)

    # Separator Line
    sep = doc.add_paragraph()
    sep.paragraph_format.space_after = Pt(20)
    r_sep = sep.add_run("―" * 58)
    r_sep.font.color.rgb = RGBColor(200, 200, 200)

    # --- SECCIÓN 1: INTRODUCCIÓN Y PROPÓSITO ---
    add_header_styled(doc, "1. Introducción y Objetivo del Sistema", level=1)
    p = doc.add_paragraph(
        "El microservicio Jarvis Pangui Transformer (APP02269-promotion-reparser) es el componente "
        "orquestador encargado de desacoplar y transformar las definiciones modernas de promociones originadas "
        "en la plataforma Jarvis (GCP Pub/Sub) hacia el motor de promociones legacy Pangui (SPF). "
        "Su función primordial es permitir que los sistemas de punto de venta (POS, SCO, MPOS, Scan & Go) "
        "puedan interpretar las promociones configuradas centralmente en Jarvis, asegurando la sincronización "
        "bidireccional y la compatibilidad con bases de datos relacionales heterogéneas (Oracle y PostgreSQL)."
    )
    p.paragraph_format.space_after = Pt(10)

    p_obj = doc.add_paragraph("Objetivos Principales:")
    p_obj.paragraph_format.space_after = Pt(4)
    bullets = [
        ("Consumo en Tiempo Real:", " Escuchar y procesar eventos asíncronos de promociones publicados en Google Cloud Pub/Sub."),
        ("Normalización y Mapeo:", " Transformar estructuras complejas de reglas y condiciones (rulesets, operadores, canales y listas) al modelo relacional de SPF."),
        ("Resolución de Segmentos y Entidades:", " Consultar e integrar en tiempo real los segmentos de clientes (RUTs), SKUs de vendedores y marcas registradas."),
        ("Persistencia Multi-Tenant:", " Rutar e insertar los datos según la unidad de negocio en esquemas Oracle (TOPE, FACO, FAPE) o PostgreSQL (FACL)."),
        ("Generación Parcial de Contingencia:", " Notificar al servicio SOAP (GeneraParcialWSImpl) para disparar la compilación del archivo XML de contingencia de promociones."),
        ("Retroalimentación (Sync-Back):", " Notificar a Jarvis mediante peticiones PATCH del código de promoción generado en Pangui (panguiCode).")
    ]
    for b_title, b_desc in bullets:
        bp = doc.add_paragraph(style='List Bullet')
        bp.paragraph_format.space_after = Pt(3)
        r1 = bp.add_run(b_title)
        r1.bold = True
        bp.add_run(b_desc)

    # --- SECCIÓN 2: FLUJO DE PROCESAMIENTO END-TO-END ---
    add_header_styled(doc, "2. Flujo de Datos y Secuencia de Ejecución", level=1)
    p_flow = doc.add_paragraph(
        "El ciclo de vida del procesamiento de una promoción consta de las siguientes 7 etapas continuas:"
    )
    p_flow.paragraph_format.space_after = Pt(8)

    flow_steps = [
        ("Paso 1: Ingesta del Evento Pub/Sub", 
         "El servicio escucha de la suscripción 'promodef-promotion-pangui-subscription'. "
         "El payload JSON de Jarvis viene codificado en Base64 dentro del mensaje de Pub/Sub. "
         "La clase Subscriber decodifica el mensaje y lo deserializa en un objeto PromotionEventDTO."),
        
        ("Paso 2: Validación y Detección de Tenant", 
         "Se identifican las tiendas, canales y el seller/tenant involucrado (FALABELLA_CHILE, FALABELLA_COLOMBIA, etc.). "
         "Esto determina el alias de base de datos destino (facl, tope, faco o fape)."),

        ("Paso 3: Enriquecimiento de Segmentos de Clientes (RUTs)", 
         "Si la condición de la promoción especifica un segmento de clientes (ej. 'SEG_CLIENTES_VIP'), "
         "CustomerSegmentRestClient invoca el microservicio de Segmentos. Los RUTs recibidos se consolidan "
         "en memoria con caché activa (PassiveExpiringMap) para evitar saturación de red."),

        ("Paso 4: Mapeo de SKUs y Marcas (Sellers)", 
         "Si la promoción contiene identificadores de plataforma de marcas o SKUs externos, "
         "MappingRestClient consulta las APIs de 'business-mapper' y 'marketplace-jarvis-service' "
         "para obtener los identificadores canónicos válidos en tienda."),

        ("Paso 5: Persistencia Transaccional Relacional (SPF)", 
         "A través de SpfDao y del Datasource seleccionado, se ejecutan en transacción atómica: "
         "1) Obtención de ID correlativo desde secuencia (seq_promocion / seq_promocion_usr). "
         "2) Insert en PRM_PROMOCION (cabecera). "
         "3) Insert en PRM_REGLA y PRM_CONDICION (lógica AND/OR y operadores). "
         "4) Insert en PRM_LISTA_VAL y PRM_LISTA_DET (inyección detallada de cada RUT o SKU). "
         "5) Registro de auditoría en PRM_AUDIT."),

        ("Paso 6: Invocación de Generación de XML (GeneraParcialWS)", 
         "Se invoca el Web Service SOAP GeneraParcialWSImpl (asociado a promotopets / BPA) "
         "para construir el artefacto parcial de contingencia requerido por las cajas POS."),

        ("Paso 7: Actualización del Código Pangui en Jarvis (Sync-Back)", 
         "Se realiza una petición HTTP PATCH al endpoint de Jarvis (/promotions/{id}) "
         "adjuntando el panguiCode asignado. Finalmente, se hace acknowledge (ack) del mensaje de Pub/Sub.")
    ]

    for step_title, step_desc in flow_steps:
        sp = doc.add_paragraph()
        sp.paragraph_format.space_before = Pt(4)
        sp.paragraph_format.space_after = Pt(4)
        r_title = sp.add_run(step_title + ":\n")
        r_title.bold = True
        r_title.font.color.rgb = RGBColor(0, 102, 153)
        sp.add_run(step_desc)

    # --- SECCIÓN 3: MODELAMIENTO DE DATOS ---
    add_header_styled(doc, "3. Modelamiento de Datos (Oracle & PostgreSQL)", level=1)
    doc.add_paragraph(
        "El modelo relacional de SPF se replica de manera análoga en Oracle y PostgreSQL. "
        "A continuación se documentan las entidades principales, tipos de datos y propósitos funcionales:"
    )

    # Tabla PRM_PROMOCION
    add_header_styled(doc, "3.1. Tabla: PRM_PROMOCION (Cabecera de Promoción)", level=2)
    headers_prm = ["Columna", "Tipo Oracle", "Tipo Postgres", "Descripción Funcional"]
    data_prm = [
        ["PRMCODE", "NUMBER(10) PK", "BIGINT PK", "Identificador único correlativo de la promoción."],
        ["CAMPCODE", "NUMBER(10)", "BIGINT", "Identificador de la campaña asociada (PRM_CAMPANIA)."],
        ["TPRMCODE", "VARCHAR2(50)", "VARCHAR(50)", "Tipo de promoción (ej. 'IMP' - Importada)."],
        ["PRMNOMB", "VARCHAR2(100)", "VARCHAR(100)", "Nombre comercial o descriptivo de la promoción."],
        ["PRMFDESDE", "DATE", "TIMESTAMP", "Fecha y hora de inicio de vigencia de la promoción."],
        ["PRMFHASTA", "DATE", "TIMESTAMP", "Fecha y hora de término de vigencia de la promoción."],
        ["PRMTIPDESC", "VARCHAR2(50)", "VARCHAR(50)", "Tipo de descuento aplicado (Porcentaje, Monto fijo, etc.)."],
        ["PRMTIPORIG", "VARCHAR2(10)", "VARCHAR(10)", "Origen de la promoción ('T': Tienda)."],
        ["PRMESTADO", "VARCHAR2(10)", "VARCHAR(10)", "Estado en SPF ('V': Vigente, 'P': En Programación)."],
        ["USUCODE", "VARCHAR2(50)", "VARCHAR(50)", "Código de usuario que registra la creación ('admin')."],
        ["PRMCODUSR", "NUMBER(10)", "BIGINT", "Código visible para el usuario POS / Operador."]
    ]
    t1 = doc.add_table(rows=1, cols=4)
    format_table(t1, [Inches(1.3), Inches(1.1), Inches(1.1), Inches(2.8)], headers_prm, data_prm)
    doc.add_paragraph().paragraph_format.space_after = Pt(10)

    # Tabla PRM_REGLA y PRM_CONDICION
    add_header_styled(doc, "3.2. Tablas: PRM_REGLA y PRM_CONDICION (Lógica de Evaluación)", level=2)
    headers_reg = ["Tabla", "Columna Clave", "Tipo de Dato", "Función y Contenido"]
    data_reg = [
        ["PRM_REGLA", "PRMCODE, REGCORR", "BIGINT, INT (PK)", "Número de regla dentro de la promoción."],
        ["PRM_REGLA", "REGLOGIC", "VARCHAR(10)", "Operador lógico entre reglas ('AND' / 'OR')."],
        ["PRM_REGLA", "ACCCODE", "VARCHAR(50)", "Código de acción asociada (ej. MOD_ACCION)."],
        ["PRM_CONDICION", "CONDCORR", "INT (PK)", "Correlativo de la condición dentro de la regla."],
        ["PRM_CONDICION", "CONDTIPVAR", "VARCHAR(50)", "Tipo de variable analizada (Producto, Cliente, Medio Pago)."],
        ["PRM_CONDICION", "CONDVARIAB", "VARCHAR(50)", "Nombre del atributo específico evaluado."],
        ["PRM_CONDICION", "CONDOPER", "VARCHAR(20)", "Operador relacional ('=', 'in', 'anyOf', 'between')."],
        ["PRM_CONDICION", "CONDVALOR", "VARCHAR(255)", "Valor de comparación o puntero a lista."]
    ]
    t2 = doc.add_table(rows=1, cols=4)
    format_table(t2, [Inches(1.4), Inches(1.4), Inches(1.2), Inches(2.3)], headers_reg, data_reg)
    doc.add_paragraph().paragraph_format.space_after = Pt(10)

    # Tabla PRM_LISTA_VAL y PRM_LISTA_DET
    add_header_styled(doc, "3.3. Tablas: PRM_LISTA_VAL y PRM_LISTA_DET (Inyección de RUTs y SKUs)", level=2)
    headers_lst = ["Tabla", "Columna", "Tipo de Dato", "Detalle de Inyección"]
    data_lst = [
        ["PRM_LISTA_VAL", "LISCORR", "BIGINT (PK)", "ID único correlativo de la lista dinámica creada."],
        ["PRM_LISTA_VAL", "LISTIPO", "VARCHAR(10)", "Tipo de lista ('RUT', 'SKU', 'BIN')."],
        ["PRM_LISTA_VAL", "JARVISID", "VARCHAR(100)", "Identificador del segmento o lista original en Jarvis."],
        ["PRM_LISTA_VAL", "LISESTADO", "VARCHAR(10)", "Estado de la lista ('A': Activa)."],
        ["PRM_LISTA_DET", "LISCORR", "BIGINT (FK)", "Relación con la cabecera PRM_LISTA_VAL."],
        ["PRM_LISTA_DET", "DLISCODE", "VARCHAR(50)", "RUT del cliente (ej. '12345678-9') o SKU específico."],
        ["PRM_LISTA_DET", "DLISVALOR", "NUMERIC(10,2)", "Valor numérico o ponderación del ítem en lista."]
    ]
    t3 = doc.add_table(rows=1, cols=4)
    format_table(t3, [Inches(1.4), Inches(1.2), Inches(1.3), Inches(2.4)], headers_lst, data_lst)
    doc.add_paragraph().paragraph_format.space_after = Pt(12)

    # --- SECCIÓN 4: COMPONENTES Y CLASES MODIFICADAS ---
    add_header_styled(doc, "4. Catálogo de Clases y Componentes Clave", level=1)
    doc.add_paragraph(
        "A continuación se describe el rol técnico de las principales clases del proyecto Java Spring Boot:"
    )

    headers_cls = ["Clase / Componente", "Paquete", "Responsabilidad Técnica"]
    data_cls = [
        ["JarvisToSpfApplication", "com.falabella.spf", 
         "Clase principal con anotación @SpringBootApplication. Inicializa el contexto de Spring Boot."],
        ["JarvisToSpfMapper", "com.falabella.spf.map", 
         "Motor núcleo de transformación. Mapea reglas Jarvis JSON a modelos SPF (SPFRegla, SPFCondicion, SPFHorario)."],
        ["CustomerSegmentRestClient", "com.falabella.spf.services", 
         "Cliente HTTP REST encargado de resolver segmentos de clientes a listas de RUTs vía WireMock/API externa con caché TTL."],
        ["MappingRestClient", "com.falabella.spf.services", 
         "Cliente HTTP REST para la homologación de marcas y SKUs entre la plataforma de Sellers y POS."],
        ["SpfDao / Datasource", "com.falabella.spf.datasource", 
         "Capa de acceso a datos que gestiona dinámicamente conexiones HikariCP a Oracle (TOPE, FACO, FAPE) y Postgres (FACL)."],
        ["PubSub", "com.falabella.spf.services", 
         "Gestor de suscripción e interacción con Google Cloud Pub/Sub, controlando recepción y ack."],
        ["CustomerSegmentResponse", "com.falabella.spf.model.jarvis", 
         "DTO que representa la respuesta del servicio de clientes con los campos segmentId, ruts y totalRecords."]
    ]
    t4 = doc.add_table(rows=1, cols=3)
    format_table(t4, [Inches(1.8), Inches(1.6), Inches(2.9)], headers_cls, data_cls)
    doc.add_paragraph().paragraph_format.space_after = Pt(12)

    # --- SECCIÓN 5: SERVICIOS EXTERNOS E INTERFACES ---
    add_header_styled(doc, "5. Interfaces y Servicios Invocados (Entradas / Salidas)", level=1)
    
    headers_srv = ["Servicio", "Protocolo / Método", "URL / Tópico", "Entrada (Input)", "Salida (Output)"]
    data_srv = [
        ["GCP Pub/Sub", "Streaming / Pull", "projects/.../jarvis-promotions", 
         "Mensaje PubSub con payload base64 de Jarvis.", "Acknowledge (ACK)."],
        ["API Segmentos", "HTTP GET", "/v1/segments/{segmentId}/customers", 
         "Parámetros: segmentId, tenant, seller.", "JSON con ruts: [...] y totalRecords."],
        ["API SKU Mapper", "HTTP GET", "/.../skus/getSellerSkus", 
         "Parámetros: operatorCode, sellerChannel, platformSkuId.", "JSON con array de skus homologados."],
        ["API Brand Mapper", "HTTP GET", "/.../brands/getSellerBrandId/{brandId}", 
         "Parámetros: operatorCode, sellerChannel, platformBrandId.", "JSON con sellerBrandId."],
        ["Sync-Back Jarvis", "HTTP PATCH", "/promotion/definition/v1/promotions/{id}", 
         "JSON con panguiCode y estado.", "HTTP 200 OK."],
        ["GeneraParcialWS", "SOAP / XML", "http://.../GeneraParcialWSImpl", 
         "XML Envelope con ID de promoción y tienda.", "XML Envelope con status de compilación."]
    ]
    t5 = doc.add_table(rows=1, cols=5)
    format_table(t5, [Inches(1.1), Inches(1.1), Inches(1.6), Inches(1.3), Inches(1.2)], headers_srv, data_srv)
    doc.add_paragraph().paragraph_format.space_after = Pt(12)

    # --- SECCIÓN 6: PODS E INFRAESTRUCTURA ---
    add_header_styled(doc, "6. Infraestructura de Pods y Contenedores", level=1)
    doc.add_paragraph(
        "El ciclo de vida del sistema comprende dos entornos de ejecución claramente diferenciados:"
    )

    add_header_styled(doc, "6.1. Contenedores de Simulación Local (Docker Compose)", level=2)
    headers_dk = ["Nombre Contenedor", "Imagen Docker", "Puerto", "Rol en el Stack"]
    data_dk = [
        ["reparser-pubsub-emulator", "google-cloud-cli:emulators", "8086", "Emulador local oficial de GCP Pub/Sub."],
        ["reparser-pubsub-init", "curlimages/curl:latest", "N/A", "Inicializador bash para crear tópicos y suscripciones."],
        ["reparser-oracle-pangui", "gvenzl/oracle-free:latest", "1521", "Motor Oracle XE/Free para esquemas TOPE, FACO, FAPE."],
        ["reparser-postgres-db", "postgres:15-alpine", "5435", "Motor PostgreSQL para simular esquema FACL (Chile)."],
        ["reparser-mock-apis", "wiremock/wiremock:latest", "8089", "WireMock para simular API de Segmentos, Jarvis y Mappers."]
    ]
    t6 = doc.add_table(rows=1, cols=4)
    format_table(t6, [Inches(1.6), Inches(1.6), Inches(0.8), Inches(2.3)], headers_dk, data_dk)
    doc.add_paragraph().paragraph_format.space_after = Pt(10)

    add_header_styled(doc, "6.2. Pods en Kubernetes (UAT y Producción)", level=2)
    headers_k8s = ["Recurso Kubernetes", "Nombre / Manifiesto", "Configuración y Responsabilidad"]
    data_k8s = [
        ["Pod Principal", "jarvis-pangui-transformer", 
         "Contenedor principal en puerto 8080. Healthchecks en /actuator/health (Liveness y Startup)."],
        ["Workload Identity", "workload-identity-reverse-parser", 
         "ServiceAccount federada con IAM de Google Cloud para autenticarse sin llaves estáticas."],
        ["HPA (Autoscaling)", "hpa.yaml", 
         "Escalamiento automático horizontal basado en consumo de CPU/Memoria y lag de mensajes en Pub/Sub."],
        ["Sidecar SQL Proxy", "sql-proxy-container.yaml", 
         "Contenedor adjunto al Pod para establecer túneles seguros y cifrados hacia bases de datos Cloud SQL."]
    ]
    t7 = doc.add_table(rows=1, cols=3)
    format_table(t7, [Inches(1.5), Inches(1.8), Inches(3.0)], headers_k8s, data_k8s)
    doc.add_paragraph().paragraph_format.space_after = Pt(15)

    # Conclusión / Firma
    p_end = doc.add_paragraph()
    p_end.paragraph_format.space_before = Pt(20)
    r_end = p_end.add_run("Documento generado automáticamente para UAT y Producción.\nÁrea de Ingeniería y Arquitectura Falabella POS.")
    r_end.font.size = Pt(9)
    r_end.font.italic = True
    r_end.font.color.rgb = RGBColor(120, 120, 120)

    output_path = "Documentacion_Tecnica_Jarvis_Pangui_Transformer.docx"
    doc.save(output_path)
    print(f"Document successfully created at {output_path}")

if __name__ == "__main__":
    build_document()
