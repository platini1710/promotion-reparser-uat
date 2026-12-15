import docx
from docx.shared import Inches, Pt, RGBColor
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.enum.table import WD_TABLE_ALIGNMENT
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
            run.font.size = Pt(16)
            run.font.color.rgb = RGBColor(0, 51, 102) # Dark Navy
            run.bold = True
        elif level == 2:
            run.font.size = Pt(13)
            run.font.color.rgb = RGBColor(0, 102, 153) # Steel Blue
            run.bold = True
        elif level == 3:
            run.font.size = Pt(11)
            run.font.color.rgb = RGBColor(51, 51, 51)
            run.bold = True
    return p

def add_code_block(doc, code_text):
    tbl = doc.add_table(rows=1, cols=1)
    tbl.alignment = WD_TABLE_ALIGNMENT.CENTER
    tbl.autofit = False
    cell = tbl.rows[0].cells[0]
    cell.width = Inches(6.5)
    set_cell_background(cell, "2D2D2D") # Dark terminal background
    set_cell_margins(cell, top=100, bottom=100, left=150, right=150)
    p = cell.paragraphs[0]
    p.paragraph_format.space_before = Pt(0)
    p.paragraph_format.space_after = Pt(0)
    run = p.add_run(code_text)
    run.font.name = "Courier New"
    run.font.size = Pt(8.5)
    run.font.color.rgb = RGBColor(220, 240, 220) # Light terminal text
    doc.add_paragraph().paragraph_format.space_after = Pt(4)

def format_table(table, col_widths, headers, data):
    table.alignment = WD_TABLE_ALIGNMENT.CENTER
    table.autofit = False

    # Header Row
    hdr_cells = table.rows[0].cells
    for i, header_text in enumerate(headers):
        hdr_cells[i].text = header_text
        set_cell_background(hdr_cells[i], "003366")
        set_cell_margins(hdr_cells[i], top=100, bottom=100, left=120, right=120)
        p = hdr_cells[i].paragraphs[0]
        for run in p.runs:
            run.font.bold = True
            run.font.size = Pt(9)
            run.font.color.rgb = RGBColor(255, 255, 255)

    # Data Rows
    for row_idx, row_data in enumerate(data):
        row_cells = table.add_row().cells
        bg_color = "F7F9FB" if row_idx % 2 == 1 else "FFFFFF"
        for col_idx, cell_value in enumerate(row_data):
            row_cells[col_idx].text = str(cell_value)
            set_cell_background(row_cells[col_idx], bg_color)
            set_cell_margins(row_cells[col_idx], top=80, bottom=80, left=120, right=120)
            p = row_cells[col_idx].paragraphs[0]
            for run in p.runs:
                run.font.size = Pt(8.5)
                run.font.color.rgb = RGBColor(40, 40, 40)

    # Set column widths
    for row in table.rows:
        for idx, width in enumerate(col_widths):
            row.cells[idx].width = width

def build_mac_guide():
    doc = docx.Document()

    for section in doc.sections:
        section.top_margin = Inches(0.8)
        section.bottom_margin = Inches(0.8)
        section.left_margin = Inches(0.8)
        section.right_margin = Inches(0.8)

    # --- PORTADA ---
    title_p = doc.add_paragraph()
    title_p.paragraph_format.space_before = Pt(20)
    title_p.paragraph_format.space_after = Pt(4)
    run_sub = title_p.add_run("GUÍA OFICIAL DE REPRODUCCIÓN EN MACBOOK (macOS)\n")
    run_sub.font.size = Pt(11)
    run_sub.font.bold = True
    run_sub.font.color.rgb = RGBColor(100, 150, 50)

    run_title = title_p.add_run("Configuración y Pruebas Locales desde Cero\nJarvis Pangui Transformer (APP02269)")
    run_title.font.size = Pt(22)
    run_title.font.bold = True
    run_title.font.color.rgb = RGBColor(0, 51, 102)

    meta_p = doc.add_paragraph()
    meta_p.paragraph_format.space_before = Pt(8)
    meta_p.paragraph_format.space_after = Pt(18)
    run_meta = meta_p.add_run("Diseñado para macOS (Apple Silicon M1/M2/M3/M4 e Intel) · Shell: zsh / bash")
    run_meta.font.size = Pt(9.5)
    run_meta.font.italic = True
    run_meta.font.color.rgb = RGBColor(100, 100, 100)

    doc.add_paragraph("―" * 60).paragraph_format.space_after = Pt(15)

    # --- SECCIÓN 1: REQUISITOS EN MACBOOK ---
    add_header_styled(doc, "1. Requisitos Previos en tu MacBook", level=1)
    doc.add_paragraph(
        "Antes de iniciar, debes tener instaladas las siguientes herramientas en tu MacBook. "
        "Si aún no las tienes, puedes instalarlas fácilmente desde la Terminal usando Homebrew:"
    )

    doc.add_paragraph("Comandos de instalación vía Terminal (zsh):")
    add_code_block(doc, 
        "# 1. Instalar Homebrew (si no lo tienes instalado)\n"
        '/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"\n\n'
        "# 2. Instalar Java 21 y Maven\n"
        "brew install openjdk@21 maven\n\n"
        "# 3. Configurar JAVA_HOME en tu ~/.zshrc\n"
        'echo \'export JAVA_HOME="$(brew --prefix openjdk@21)"\' >> ~/.zshrc\n'
        'echo \'export PATH="$JAVA_HOME/bin:$PATH"\' >> ~/.zshrc\n'
        "source ~/.zshrc\n\n"
        "# 4. Verificar versiones instaladas\n"
        "java -version\n"
        "mvn -version\n"
        "docker --version\n"
        "docker compose version"
    )

    p_note = doc.add_paragraph()
    r_n = p_note.add_run("⚠️ Nota Importante para Apple Silicon (M1/M2/M3/M4):\n")
    r_n.bold = True
    r_n.font.color.rgb = RGBColor(180, 50, 0)
    p_note.add_run(
        "Abre Docker Desktop en tu Mac, ve a Settings (Configuración) -> General y asegúrate de que "
        "esté activada la opción 'Use Rosetta for x86/amd64 emulation on Apple Silicon'. "
        "Esto garantiza que el contenedor de Oracle Free (x86_64) corra de forma fluida y rápida."
    )
    p_note.paragraph_format.space_after = Pt(12)

    # --- SECCIÓN 2: ESTRUCTURA DE ARCHIVOS ---
    add_header_styled(doc, "2. Estructura de Carpetas del Proyecto", level=1)
    doc.add_paragraph("Tu carpeta raíz del proyecto en el MacBook debe tener la siguiente disposición de archivos:")
    add_code_block(doc,
        "APP02269-promotion-reparser-uat/\n"
        "├── docker-compose.yml\n"
        "├── pom.xml\n"
        "├── payload.json                  # Evento para Oracle (FACO / Colombia)\n"
        "├── payload-segmento.json         # Evento con Segmento de Clientes (FACL / Chile)\n"
        "├── docker/\n"
        "│   ├── oracle-init/\n"
        "│   │   ├── 01_schema.sql         # Tablas PRM_PROMOCION, PRM_CONDICION, etc.\n"
        "│   │   └── 02_data.sql           # Datos maestros (campañas, usuarios, validaciones)\n"
        "│   ├── postgres-init/\n"
        "│   │   ├── 01_schema.sql         # Tablas PostgreSQL para FACL\n"
        "│   │   └── 02_data.sql           # Datos maestros para FACL\n"
        "│   └── wiremock/\n"
        "│       └── mappings/\n"
        "│           ├── segment-ruts.json # Mock con los 4 RUTs de prueba\n"
        "│           └── ...\n"
        "└── src/main/resources/\n"
        "    ├── application.yaml\n"
        "    └── application-local.yaml   # Configuración de URLs y credenciales locales"
    )

    # --- SECCIÓN 3: CONTENIDO DE LOS ARCHIVOS CLAVE ---
    add_header_styled(doc, "3. Configuración de Archivos Esenciales", level=1)
    
    add_header_styled(doc, "3.1. Archivo: application-local.yaml", level=2)
    doc.add_paragraph(
        "Este archivo en src/main/resources/application-local.yaml define la conexión al emulador Pub/Sub, "
        "a la base de datos Oracle (servicio FREEPDB1), a PostgreSQL (puerto 5435) y desactiva Google Cloud Storage:"
    )
    add_code_block(doc,
        "# src/main/resources/application-local.yaml\n"
        "CAMPAIGN_NAME: \"tope:10803;fape:214;faco:88;facl:1315\"\n"
        "USER_CODE: \"admin\"\n"
        "ENABLE_SYSTEM_EVENTS: \"false\"\n"
        "ENABLE_DUPLICATES_CHECK: \"false\"\n"
        "PROMOTION_SUBSCRIPTION: \"projects/core-commerce-prod/subscriptions/promodef-promotion-pangui-subscription\"\n"
        "DL_SUBSCRIPTION: \"projects/core-commerce-prod/subscriptions/promodef-discount-list-pangui-subscription\"\n"
        "ENABLE_DASHBOARD: \"false\"\n"
        "DASHBOARD_TOPIC_NAME: \"projects/core-commerce-prod/topics/store-promotion-events\"\n"
        "JARVIS_URL: \"http://localhost:8089\"\n"
        "SKU_MAPPER_URL: \"http://localhost:8089/marketplace-jarvis-service/mapping/v1/skus/getSellerSkus?operatorCode={operatorCode}&sellerChannel={sellerChannel}&platformSkuId={platformSkuId}\"\n"
        "BRAND_MAPPER_URL: \"http://localhost:8089/business-mapper/mapping/v1/brands/getSellerBrandId/{platformBrandId}?operatorCode={operatorCode}&sellerChannel={sellerChannel}\"\n"
        "CUSTOMER_SEGMENT_URL: \"http://localhost:8089/v1/segments/{segmentId}/customers?tenant={tenant}&seller={seller}\"\n"
        "TOPE_SOAP_WS_URL: \"http://localhost:8089/GeneraParcialWSImpl\"\n"
        "GCP_SECRETS_PROJECT: \"core-commerce-prod\"\n"
        "GCP_PROJECT: \"core-commerce-prod\"\n"
        "PROFILE: \"local\"\n\n"
        "# Placeholders de Base de Datos para resolver application.yaml\n"
        "TOPE_DB_SPF_USERNAME: SPF_USER\n"
        "TOPE_DB_SPF_PASSWORD: spf_password\n"
        "TOPE_DB_SPF_DRIVER: oracle.jdbc.OracleDriver\n"
        "TOPE_DB_SPF_URL: jdbc:oracle:thin:@//localhost:1521/FREEPDB1\n\n"
        "FACO_DB_SPF_USERNAME: SPF_USER\n"
        "FACO_DB_SPF_PASSWORD: spf_password\n"
        "FACO_DB_SPF_DRIVER: oracle.jdbc.OracleDriver\n"
        "FACO_DB_SPF_URL: jdbc:oracle:thin:@//localhost:1521/FREEPDB1\n\n"
        "FAPE_DB_SPF_USERNAME: SPF_USER\n"
        "FAPE_DB_SPF_PASSWORD: spf_password\n"
        "FAPE_DB_SPF_DRIVER: oracle.jdbc.OracleDriver\n"
        "FAPE_DB_SPF_URL: jdbc:oracle:thin:@//localhost:1521/FREEPDB1\n\n"
        "FACL_DB_SPF_USERNAME: spf_user\n"
        "FACL_DB_SPF_PASSWORD: spf_password\n"
        "FACL_DB_SPF_DRIVER: org.postgresql.Driver\n"
        "FACL_DB_SPF_URL: jdbc:postgresql://localhost:5435/spf_db\n\n"
        "spring:\n"
        "  autoconfigure:\n"
        "    exclude:\n"
        "      - com.google.cloud.spring.autoconfigure.storage.GcpStorageAutoConfiguration\n"
        "  cloud:\n"
        "    gcp:\n"
        "      project-id: core-commerce-prod\n"
        "      storage:\n"
        "        enabled: false\n"
        "      pubsub:\n"
        "        emulator-host: localhost:8086\n\n"
        "import:\n"
        "  jarvis-url: http://localhost:8089\n"
        "  customer-segment-url: http://localhost:8089/v1/segments/{segmentId}/customers?tenant={tenant}&seller={seller}\n"
        "  business-unit-alias-list: tope,facl,faco,fape\n\n"
        "datasource:\n"
        "  tope:\n"
        "    spf:\n"
        "      username: SPF_USER\n"
        "      password: spf_password\n"
        "      driver: oracle.jdbc.OracleDriver\n"
        "      url: jdbc:oracle:thin:@//localhost:1521/FREEPDB1\n"
        "  faco:\n"
        "    spf:\n"
        "      username: SPF_USER\n"
        "      password: spf_password\n"
        "      driver: oracle.jdbc.OracleDriver\n"
        "      url: jdbc:oracle:thin:@//localhost:1521/FREEPDB1\n"
        "  fape:\n"
        "    spf:\n"
        "      username: SPF_USER\n"
        "      password: spf_password\n"
        "      driver: oracle.jdbc.OracleDriver\n"
        "      url: jdbc:oracle:thin:@//localhost:1521/FREEPDB1\n"
        "  facl:\n"
        "    spf:\n"
        "      username: spf_user\n"
        "      password: spf_password\n"
        "      driver: org.postgresql.Driver\n"
        "      url: jdbc:postgresql://localhost:5435/spf_db"
    )

    add_header_styled(doc, "3.2. Archivo Mock: docker/wiremock/mappings/segment-ruts.json", level=2)
    doc.add_paragraph("Simula la API externa de clientes de Jarvis para devolver los RUTs al resolver un segmento:")
    add_code_block(doc,
        "{\n"
        '  "request": {\n'
        '    "method": "GET",\n'
        '    "urlPattern": "/v1/segments/([^/]+)/customers(\\\\?.*)?"\n'
        "  },\n"
        '  "response": {\n'
        '    "status": 200,\n'
        '    "headers": { "Content-Type": "application/json" },\n'
        '    "jsonBody": {\n'
        '      "segmentId": "{{request.pathSegments.[2]}}",\n'
        '      "ruts": [\n'
        '        "12345678-9",\n'
        '        "98765432-1",\n'
        '        "11223344-5",\n'
        '        "15543302-K"\n'
        "      ],\n"
        '      "totalRecords": 4\n'
        "    },\n"
        '    "transformers": ["response-template"]\n'
        "  }\n"
        "}"
    )

    add_header_styled(doc, "3.3. Código Java: Validación de NPE en JarvisToSpfProcessor.java", level=2)
    doc.add_paragraph("Asegúrate de que en JarvisToSpfProcessor.java (líneas 454 y 662) esté la validación contra nulo:")
    add_code_block(doc,
        "// src/main/java/com/falabella/spf/JarvisToSpfProcessor.java\n"
        "PubSubLog pubSubLog = loggerService.getContext(EVENT_PROCESSED);\n"
        "Boolean anyErrors = pubSubLog.getError() != null && !pubSubLog.getError().isEmpty();"
    )

    # --- SECCIÓN 4: PASO A PASO EN TERMINAL MAC ---
    add_header_styled(doc, "4. Secuencia Paso a Paso de Ejecución (Terminal zsh)", level=1)
    
    steps = [
        ("Paso 1: Iniciar los Contenedores Docker",
         "Abre la Terminal en tu MacBook y ve a la carpeta del proyecto. Levanta todos los servicios simulados:",
         "cd ~/tu-ruta/APP02269-promotion-reparser-uat\n"
         "docker compose up -d\n\n"
         "# Verificar que estén los 4 contenedores Up:\n"
         "docker compose ps"
        ),

        ("Paso 2: Crear Tópicos y Suscripciones en el Emulador Pub/Sub",
         "Ejecuta estos dos comandos curl para inicializar la suscripción en el emulador (puerto 8086):",
         "# Suscripción de promociones:\n"
         'curl -s -X PUT http://localhost:8086/v1/projects/core-commerce-prod/subscriptions/promodef-promotion-pangui-subscription \\\n'
         '  -H "Content-Type: application/json" \\\n'
         '  -d \'{"topic":"projects/core-commerce-prod/topics/jarvis-promotions"}\'\n\n'
         "# Suscripción de discount lists:\n"
         'curl -s -X PUT http://localhost:8086/v1/projects/core-commerce-prod/subscriptions/promodef-discount-list-pangui-subscription \\\n'
         '  -H "Content-Type: application/json" \\\n'
         '  -d \'{"topic":"projects/core-commerce-prod/topics/jarvis-promotions"}\''
        ),

        ("Paso 3: Inicializar Tablas y Datos en Oracle (FREEPDB1)",
         "En Oracle Free, las tablas deben crearse dentro de la base de datos pluggable FREEPDB1:",
         "# 1. Crear las 17 tablas y secuencias con el usuario SPF_USER:\n"
         'docker exec -i reparser-oracle-pangui bash -c "sqlplus -s SPF_USER/spf_password@//localhost:1521/FREEPDB1 @/docker-entrypoint-initdb.d/01_schema.sql <<EOF\nexit;\nEOF"\n\n'
         "# 2. Insertar los datos maestros:\n"
         'docker exec -i reparser-oracle-pangui bash -c "(cat /docker-entrypoint-initdb.d/02_data.sql; echo -e \'\\nCOMMIT;\\nEXIT;\') | sqlplus -s SPF_USER/spf_password@//localhost:1521/FREEPDB1"\n\n'
         "# 3. Verificar que las tablas existan:\n"
         'docker exec -i reparser-oracle-pangui bash -c "echo \'SELECT COUNT(*) AS TOTAL_TABLAS FROM USER_TABLES;\' | sqlplus -s SPF_USER/spf_password@//localhost:1521/FREEPDB1"'
        ),

        ("Paso 4: Iniciar la Aplicación Spring Boot",
         "En tu terminal (o en una pestaña separada), compila y arranca la app con el perfil local:",
         "mvn spring-boot:run -Dspring-boot.run.profiles=local\n\n"
         "# Espera a ver en el log:\n"
         "# Jarvis Pangui Transformer Started. Version 0.0.1"
        ),

        ("Paso 5: Disparar la Prueba de Segmento de Clientes (RUTs)",
         "Abre otra pestaña de la Terminal en tu Mac e inyecta la promoción de prueba vía curl:",
         'curl -X POST "http://localhost:8080/api/test/promotion-from-file?filePath=payload-segmento.json"\n\n'
         '# Respuesta esperada:\n'
         '# {"file":"payload-segmento.json","eventId":"manual-file-...","status":"success"}'
        ),

        ("Paso 6: Consultar los 4 RUTs Guardados en PostgreSQL (FACL / Chile)",
         "Verifica que los RUTs resueltos desde WireMock hayan quedado grabados en la base de datos:",
         "# Consultar la tabla de listas asociadas (PRM_LISTCOND):\n"
         'docker exec -i reparser-postgres-db psql -U spf_user -d spf_db -c "SELECT prmcode, pliscode AS rut FROM PRM_LISTCOND;"\n\n'
         "# Consultar la cabecera de la promoción (PRM_PROMOCION):\n"
         'docker exec -i reparser-postgres-db psql -U spf_user -d spf_db -c "SELECT prmcode, prmnomb, prmestado FROM PRM_PROMOCION;"'
        ),

        ("Paso 7: Disparar la Prueba para Oracle (FACO / Colombia)",
         "Inyecta la promoción estándar sin segmento para validar la persistencia en Oracle:",
         'curl -X POST "http://localhost:8080/api/test/promotion-from-file?filePath=payload.json"'
        ),

        ("Paso 8: Consultar la Promoción Guardada en Oracle",
         "Consulta las tablas en Oracle Free:",
         '# Consultar la promoción creada (PRMCODE = 1000):\n'
         'docker exec -i reparser-oracle-pangui bash -c "echo \'SELECT PRMCODE, PRMNOMB, PRMESTADO, PRMFDESDE, PRMFHASTA FROM PRM_PROMOCION;\' | sqlplus -s SPF_USER/spf_password@//localhost:1521/FREEPDB1"\n\n'
         '# Consultar las condiciones creadas:\n'
         'docker exec -i reparser-oracle-pangui bash -c "echo \'SELECT PRMCODE, REGCORR, CONDVARIAB, CONDOPER, CONDVALOR FROM PRM_CONDICION;\' | sqlplus -s SPF_USER/spf_password@//localhost:1521/FREEPDB1"'
        ),

        ("Paso 9: Validar WireMock y Caché TTL",
         "1. Reenvía el comando del Paso 5. En el log verás:\n"
         "   [SEGMENT-TRACE] Retornando RUTs desde caché para segmento: lista Oscar (cantidad: 4)\n\n"
         "2. Abre tu navegador en Mac (Safari o Chrome) y entra a:\n"
         "   http://localhost:8089/__admin/requests\n"
         "   Verás el historial de peticiones HTTP interceptadas por WireMock.",
         ""
        )
    ]

    for title, desc, cmd in steps:
        add_header_styled(doc, title, level=2)
        doc.add_paragraph(desc)
        if cmd:
            add_code_block(doc, cmd)

    # --- SECCIÓN 5: TABLA DE CHEATSHEET ---
    add_header_styled(doc, "5. Cheatsheet de Servicios y Puertos en macOS", level=1)
    headers_cs = ["Servicio", "Puerto Local", "Contenedor Docker", "Credenciales / URL"]
    data_cs = [
        ["Oracle Free (Pangui)", "1521", "reparser-oracle-pangui", "SPF_USER / spf_password @ FREEPDB1"],
        ["PostgreSQL (Chile)", "5435", "reparser-postgres-db", "spf_user / spf_password @ spf_db"],
        ["WireMock (APIs Mock)", "8089", "reparser-mock-apis", "http://localhost:8089/__admin/requests"],
        ["Pub/Sub Emulator", "8086", "reparser-pubsub-emulator", "localhost:8086 (Topic: jarvis-promotions)"],
        ["Spring Boot App", "8080", "Local (Host)", "http://localhost:8080/actuator/health"]
    ]
    t_cs = doc.add_table(rows=1, cols=4)
    format_table(t_cs, [Inches(1.8), Inches(1.0), Inches(1.8), Inches(2.1)], headers_cs, data_cs)
    doc.add_paragraph().paragraph_format.space_after = Pt(15)

    doc.save("Guia_Paso_a_Paso_Pruebas_Local_MacBook.docx")
    print("Guia_Paso_a_Paso_Pruebas_Local_MacBook.docx created successfully!")

if __name__ == "__main__":
    build_mac_guide()
