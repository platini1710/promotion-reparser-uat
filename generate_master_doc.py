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

def add_header(doc, text, level):
    p = doc.add_heading(text, level=level)
    p.paragraph_format.space_before = Pt(14)
    p.paragraph_format.space_after = Pt(6)
    p.paragraph_format.keep_with_next = True
    for run in p.runs:
        if level == 1:
            run.font.size = Pt(17)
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
    cell.width = Inches(6.8)
    set_cell_background(cell, "252526") # VS Code dark theme
    set_cell_margins(cell, top=100, bottom=100, left=140, right=140)
    p = cell.paragraphs[0]
    p.paragraph_format.space_before = Pt(0)
    p.paragraph_format.space_after = Pt(0)
    run = p.add_run(code_text)
    run.font.name = "Consolas"
    run.font.size = Pt(8.0)
    run.font.color.rgb = RGBColor(220, 235, 220)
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

    for row in table.rows:
        for idx, width in enumerate(col_widths):
            row.cells[idx].width = width

def build_complete_master_doc():
    doc = docx.Document()

    for section in doc.sections:
        section.top_margin = Inches(0.8)
        section.bottom_margin = Inches(0.8)
        section.left_margin = Inches(0.8)
        section.right_margin = Inches(0.8)

    # --- PORTADA ---
    title_p = doc.add_paragraph()
    title_p.paragraph_format.space_before = Pt(25)
    title_p.paragraph_format.space_after = Pt(4)
    run_sub = title_p.add_run("FALABELLA TECH · CORE COMMERCE · POS DCS\n")
    run_sub.font.size = Pt(11)
    run_sub.font.bold = True
    run_sub.font.color.rgb = RGBColor(100, 150, 50)

    run_title = title_p.add_run("MANUAL MAESTRO DE PRUEBAS LOCALES DESDE CERO EN MACBOOK\nModelamiento de Datos, Scripts SQL DDL/DML, YAMLs y Ejecución")
    run_title.font.size = Pt(22)
    run_title.font.bold = True
    run_title.font.color.rgb = RGBColor(0, 51, 102)

    meta_p = doc.add_paragraph()
    meta_p.paragraph_format.space_before = Pt(8)
    meta_p.paragraph_format.space_after = Pt(20)
    run_meta = meta_p.add_run("Proyecto: APP02269-promotion-reparser-uat · Entorno: macOS (Apple Silicon / Intel) · Diciembre 2026")
    run_meta.font.size = Pt(9.5)
    run_meta.font.italic = True
    run_meta.font.color.rgb = RGBColor(100, 100, 100)

    doc.add_paragraph("―" * 62).paragraph_format.space_after = Pt(15)

    # --- SECCIÓN 1: INTRODUCCIÓN ---
    add_header(doc, "1. Introducción y Propósito de esta Guía", level=1)
    doc.add_paragraph(
        "Este manual está diseñado para permitir a cualquier desarrollador o ingeniero de QA clonar o "
        "reconstruir desde cero el entorno de pruebas local del microservicio Jarvis Pangui Transformer "
        "en una computadora MacBook (macOS). "
        "Incluye el diseño conceptual y físico del modelo de datos de Pangui (SPF) para Oracle y PostgreSQL, "
        "los scripts completos de creación de tablas e inserts de datos maestros, todos los archivos de "
        "configuración (Docker Compose, YAML de Spring Boot, mocks JSON de WireMock), la resolución del bug de "
        "NullPointer en Java y la secuencia exacta de comandos en terminal zsh para validar la inyección de RUTs y promociones."
    )

    # --- SECCIÓN 2: REQUISITOS EN MACBOOK ---
    add_header(doc, "2. Instalación de Herramientas en macOS (Apple Silicon & Intel)", level=1)
    doc.add_paragraph(
        "Ejecuta en tu terminal zsh en Mac los comandos para instalar Homebrew, Java 21, Maven y verificar Docker:"
    )
    add_code_block(doc,
        "# 1. Instalar Homebrew (gestor de paquetes en Mac)\n"
        '/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"\n\n'
        "# 2. Instalar OpenJDK 21 y Apache Maven\n"
        "brew install openjdk@21 maven\n\n"
        "# 3. Exportar variables de entorno en ~/.zshrc\n"
        'echo \'export JAVA_HOME="$(brew --prefix openjdk@21)"\' >> ~/.zshrc\n'
        'echo \'export PATH="$JAVA_HOME/bin:$PATH"\' >> ~/.zshrc\n'
        "source ~/.zshrc\n\n"
        "# 4. Verificar versiones instaladas\n"
        "java -version          # Debe indicar openjdk 21\n"
        "mvn -version           # Debe indicar Maven 3.9+\n"
        "docker --version       # Docker Desktop corriendo\n"
        "docker compose version"
    )
    doc.add_paragraph(
        "💡 Nota importante para chips M1/M2/M3/M4: En Docker Desktop -> Settings -> General, "
        "habilita 'Use Rosetta for x86/amd64 emulation on Apple Silicon'. "
        "Esto asegura compatibilidad de alto rendimiento con el contenedor de Oracle Free."
    )

    # --- SECCIÓN 3: MODELAMIENTO DE DATOS ---
    add_header(doc, "3. Modelamiento de Datos (Oracle y PostgreSQL)", level=1)
    doc.add_paragraph(
        "El motor legacy Pangui (SPF) comparte el mismo esquema relacional en ambos motores de base de datos. "
        "En Chile (FACL) opera sobre PostgreSQL, mientras que en Colombia (FACO) y Perú (TOPE, FAPE) opera sobre Oracle."
    )

    headers_mod = ["Entidad / Tabla", "Rol / Propósito Funcional", "Columnas Críticas", "Relaciones"]
    data_mod = [
        ["PRM_PROMOCION", "Cabecera principal de la promoción", "PRMCODE (PK), CAMPCODE, PRMNOMB, PRMFDESDE, PRMFHASTA, PRMESTADO, USUCODE", "Hija de PRM_CAMPANIA; Padre de PRM_REGLA y PRM_HORARIO"],
        ["PRM_REGLA", "Agrupación lógica de reglas", "PRMCODE (PK/FK), REGCORR (PK), REGLOGIC, ACCCODE", "Hija de PRM_PROMOCION; Padre de PRM_CONDICION"],
        ["PRM_CONDICION", "Evaluación de variables y operadores", "PRMCODE, REGCORR, CONDCORR (PK), CONDVARIAB, CONDOPER, CONDVALOR", "Hija de PRM_REGLA; Enlaza con PRM_LISTCOND"],
        ["PRM_LISTCOND", "Listas asociadas (Donde se inyectan RUTs y SKUs)", "PRMCODE, REGCORR, CONDCORR, PLISCODE (RUT/SKU), PLISDESC", "Relacionada a la condición específica evaluada"],
        ["PRM_CAMPANIA", "Maestro de Campañas", "CAMPCODE (PK), CAMPNOMB, CAMPTIPO, CAMPFDESDE, CAMPFHASTA, UACODE", "Padre de PRM_PROMOCION"],
        ["PRM_LISTA_VAL", "Cabecera de Listas Dinámicas", "LISCORR (PK), LISTIPO, JARVISID, LISESTADO", "Padre de PRM_LISTA_DET"],
        ["PRM_LISTA_DET", "Detalle de Clientes y SKUs en Listas", "LISCORR (FK), DLISCODE (RUT o SKU individual), DLISVALOR", "Hija de PRM_LISTA_VAL"],
        ["MOD_ACCION", "Catálogo de acciones y reglas de descuento", "ACCCODE (PK), ACCDISPLAY, ACCDESC", "Referenciada por PRM_REGLA"],
        ["PRM_ATRIBUTO", "Catálogo de atributos de negocio", "ATRCODE (PK), ATRDESC, ATRTIPO, ENTNOMB", "Valida las variables en PRM_CONDICION"],
        ["PRM_PARAMETRO", "Parámetros globales de generación XML", "PARCODE (PK), PARNOMB, PARVALOR", "Configuración de rutas de directorios"]
    ]
    t_m = doc.add_table(rows=1, cols=4)
    format_table(t_m, [Inches(1.5), Inches(2.2), Inches(1.8), Inches(1.3)], headers_mod, data_mod)
    doc.add_paragraph().paragraph_format.space_after = Pt(10)

    # --- SECCIÓN 4: SCRIPTS SQL DDL/DML ---
    add_header(doc, "4. Scripts SQL Completos (DDL y DML)", level=1)

    add_header(doc, "4.1. Oracle DDL: docker/oracle-init/01_schema.sql", level=2)
    doc.add_paragraph("Secuencias y definición de las 17 tablas en Oracle (ejecutado en FREEPDB1 con SPF_USER):")
    add_code_block(doc,
        "-- Secuencias\n"
        "CREATE SEQUENCE seq_promocion START WITH 1000 INCREMENT BY 1;\n"
        "CREATE SEQUENCE seq_promocion_usr START WITH 1000 INCREMENT BY 1;\n"
        "CREATE SEQUENCE SEQ_LISTA_VAL START WITH 100 INCREMENT BY 1;\n"
        "CREATE SEQUENCE seq_campania START WITH 100 INCREMENT BY 1;\n"
        "CREATE SEQUENCE seq_auditoria START WITH 1 INCREMENT BY 1;\n"
        "CREATE SEQUENCE SEQ_FILE_PROM START WITH 1 INCREMENT BY 1;\n"
        "CREATE SEQUENCE SEQ_ENVIO_PROM START WITH 1 INCREMENT BY 1;\n\n"
        "-- 1. PRM_PROMOCION\n"
        "CREATE TABLE PRM_PROMOCION (\n"
        "    PRMCODE        NUMBER(10) PRIMARY KEY,\n"
        "    CAMPCODE       NUMBER(10),\n"
        "    CTLCODE        NUMBER(10),\n"
        "    TPRMCODE       VARCHAR2(50),\n"
        "    PRMNOMB        VARCHAR2(100),\n"
        "    PRMFDESDE      DATE,\n"
        "    PRMFHASTA      DATE,\n"
        "    PRMTIPDESC     VARCHAR2(50),\n"
        "    PRMTIPORIG     VARCHAR2(10),\n"
        "    PRMACUM        VARCHAR2(10),\n"
        "    PRMPRIOR       NUMBER(5),\n"
        "    PRMREPITE      NUMBER(5),\n"
        "    PRMTIPEJEC     VARCHAR2(10),\n"
        "    PRMEVALOBJ     VARCHAR2(10),\n"
        "    PRMESTADO      VARCHAR2(10),\n"
        "    PRMDESCRIP     VARCHAR2(255),\n"
        "    PRMOBJETIVO    VARCHAR2(255),\n"
        "    USUCODE        VARCHAR2(50),\n"
        "    PRMFECHACREA   DATE,\n"
        "    PRMFECHAMOD    DATE,\n"
        "    PRMCODUSR      NUMBER(10),\n"
        "    PRMAREA        VARCHAR2(10),\n"
        "    UACODE         VARCHAR2(50),\n"
        "    PRMTIPDUR      VARCHAR2(10),\n"
        "    PRMFECGEN      DATE,\n"
        "    PRMREDOND      VARCHAR2(10),\n"
        "    PRMOPCONBEN    VARCHAR2(10),\n"
        "    PRMUSUMOD      VARCHAR2(50),\n"
        "    PRMPREAFEC     VARCHAR2(10),\n"
        "    PRMSIMULA      VARCHAR2(10)\n"
        ");\n\n"
        "-- 2. PRM_REGLA\n"
        "CREATE TABLE PRM_REGLA (\n"
        "    PRMCODE        NUMBER(10),\n"
        "    REGCORR        NUMBER(5),\n"
        "    REGTIPO        VARCHAR2(10),\n"
        "    REGOPCION      NUMBER(5),\n"
        "    REGLOGIC       VARCHAR2(10),\n"
        "    REGPAREINI     NUMBER(5),\n"
        "    ACCCODE        VARCHAR2(50),\n"
        "    REGPAREFIN     NUMBER(5),\n"
        "    PRIMARY KEY (PRMCODE, REGCORR)\n"
        ");\n\n"
        "-- 3. PRM_CONDICION\n"
        "CREATE TABLE PRM_CONDICION (\n"
        "    PRMCODE        NUMBER(10),\n"
        "    REGCORR        NUMBER(5),\n"
        "    CONDCORR       NUMBER(5),\n"
        "    CONDLOGIC      VARCHAR2(10),\n"
        "    CONDPAREINI    NUMBER(5),\n"
        "    CONDTIPVAR     VARCHAR2(50),\n"
        "    CONDVARIAB     VARCHAR2(50),\n"
        "    CONDOPER       VARCHAR2(20),\n"
        "    CONDTIPVAL     VARCHAR2(10),\n"
        "    CONDVALOR      VARCHAR2(255),\n"
        "    CONDVALDESC    VARCHAR2(255),\n"
        "    CONDPAREFIN    NUMBER(5),\n"
        "    PRIMARY KEY (PRMCODE, REGCORR, CONDCORR)\n"
        ");\n\n"
        "-- 4. PRM_LISTCOND (RUTs y SKUs)\n"
        "CREATE TABLE PRM_LISTCOND (\n"
        "    PRMCODE        NUMBER(10),\n"
        "    REGCORR        NUMBER(5),\n"
        "    CONDCORR       NUMBER(5),\n"
        "    PLISCODE       VARCHAR2(50),\n"
        "    PLISDESC       VARCHAR2(255)\n"
        ");\n\n"
        "-- 5. PRM_CAMPANIA\n"
        "CREATE TABLE PRM_CAMPANIA (\n"
        "    CAMPCODE       NUMBER(10) PRIMARY KEY,\n"
        "    CAMPNOMB       VARCHAR2(100),\n"
        "    CAMPDESC       VARCHAR2(255),\n"
        "    CAMPTIPO       VARCHAR2(50),\n"
        "    CAMPFDESDE     DATE,\n"
        "    CAMPFHASTA     DATE,\n"
        "    UACODE         VARCHAR2(50),\n"
        "    CAMPESTADO     VARCHAR2(10),\n"
        "    CAMPPADRE      VARCHAR2(50),\n"
        "    CAMPTIPDUR     VARCHAR2(10)\n"
        ");\n\n"
        "-- 6. PRM_HORARIO\n"
        "CREATE TABLE PRM_HORARIO (\n"
        "    PRMCODE        NUMBER(10),\n"
        "    DHORCORR       NUMBER(5),\n"
        "    DHORTIPO       VARCHAR2(10),\n"
        "    DHORPER        VARCHAR2(10),\n"
        "    DHORDIA        NUMBER(5),\n"
        "    DHORDESDE      DATE,\n"
        "    DHORHASTA      DATE,\n"
        "    PRIMARY KEY (PRMCODE, DHORCORR)\n"
        ");\n\n"
        "-- 7 a 13. Catalogos y Listas\n"
        "CREATE TABLE PRM_ACCUNIDAD ( UACODE VARCHAR2(50), ACPCODE VARCHAR2(50) );\n"
        "CREATE TABLE MOD_ACCION ( ACCCODE VARCHAR2(50) PRIMARY KEY, ACCDISPLAY VARCHAR2(100), ACCDESC VARCHAR2(255) );\n"
        "CREATE TABLE PRM_ATRIBUTO ( ATRCODE VARCHAR2(50) PRIMARY KEY, ATRDESC VARCHAR2(255), ATRDISPLAY VARCHAR2(100), ATRTIPO VARCHAR2(50), ATRTIPDAT VARCHAR2(50), VALCODE VARCHAR2(50), ENTNOMB VARCHAR2(50), ENTCODE VARCHAR2(50), ATRCOND VARCHAR2(10), ATRBENEF VARCHAR2(10), ATRPERM VARCHAR2(10), ATREVOBJ VARCHAR2(10), ATRINFOR VARCHAR2(10), ATRHAYDEFAULT VARCHAR2(10), ATRDEFAULT VARCHAR2(50), ATRSEPMIL VARCHAR2(10), ATRCODWS VARCHAR2(50) );\n"
        "CREATE TABLE PRM_PARAMETRO ( PARCODE VARCHAR2(100) PRIMARY KEY, PARNOMB VARCHAR2(100), PARTIPO VARCHAR2(50), PARDISTR VARCHAR2(50), PARTIPDAT VARCHAR2(50), PARVALCODE VARCHAR2(50), PARDEFAULT VARCHAR2(100), PARVALOR VARCHAR2(255), PARHELP VARCHAR2(255) );\n"
        "CREATE TABLE PRM_LISTA_VAL ( LISCORR NUMBER(10) PRIMARY KEY, LISTIPO VARCHAR2(10), LISVARCOD VARCHAR2(50), LISVARVALUN VARCHAR2(10), LISVARVALOR VARCHAR2(50), JARVISID VARCHAR2(100), LISESTADO VARCHAR2(10) );\n"
        "CREATE TABLE PRM_LISTA_DET ( LISCORR NUMBER(10), DLISCODE VARCHAR2(50), DLISVALOR NUMBER(10,2) );\n"
        "CREATE TABLE PRM_PRORATEO ( PRMCODE NUMBER(10), PRTCORR NUMBER(5), PRTCODVAR VARCHAR2(50), PRIMARY KEY (PRMCODE, PRTCORR) );\n"
        "CREATE TABLE PRM_PRORATEO_DET ( PRMCODE NUMBER(10), PRTCORR NUMBER(5), PRTCODVAR VARCHAR2(50) );\n"
        "CREATE TABLE PRM_AUDIT ( AUDCORR NUMBER(10) PRIMARY KEY, AUDUSER VARCHAR2(50), AUDFECHA DATE, AUDACCION VARCHAR2(50), AUDTABLA VARCHAR2(50), AUDREGISTRO VARCHAR2(255) );\n"
        "CREATE TABLE SIS_VALIDACION ( VALCODE NUMBER(10) PRIMARY KEY, VALNOMB VARCHAR2(100), VALTIPO VARCHAR2(50), VALMODUSU VARCHAR2(50), VALORDEN NUMBER(5) );\n"
        "CREATE TABLE PRDMRCEF ( CMARCA VARCHAR2(50) PRIMARY KEY, XDESC_MARCA VARCHAR2(255) );\n"
        "EXIT;"
    )

    add_header(doc, "4.2. Oracle DML: docker/oracle-init/02_data.sql", level=2)
    doc.add_paragraph("Datos maestros requeridos para el procesamiento de promociones:")
    add_code_block(doc,
        "-- Campañas iniciales (asociadas al alias del seller)\n"
        "INSERT INTO PRM_CAMPANIA (CAMPCODE, CAMPNOMB, CAMPDESC, CAMPTIPO, CAMPFDESDE, CAMPFHASTA, UACODE, CAMPESTADO, CAMPTIPDUR) VALUES (88, 'TEST-JARVIS-TO-SPF', 'Campania Test', 'P', SYSDATE - 10, SYSDATE + 365, 'tienda', 'V', 'P');\n"
        "INSERT INTO PRM_CAMPANIA (CAMPCODE, CAMPNOMB, CAMPDESC, CAMPTIPO, CAMPFDESDE, CAMPFHASTA, UACODE, CAMPESTADO, CAMPTIPDUR) VALUES (10803, 'TEST-TOPE', 'Campania TOPE', 'P', SYSDATE - 10, SYSDATE + 365, 'tienda', 'V', 'P');\n"
        "INSERT INTO PRM_CAMPANIA (CAMPCODE, CAMPNOMB, CAMPDESC, CAMPTIPO, CAMPFDESDE, CAMPFHASTA, UACODE, CAMPESTADO, CAMPTIPDUR) VALUES (214, 'TEST-FAPE', 'Campania FAPE', 'P', SYSDATE - 10, SYSDATE + 365, 'tienda', 'V', 'P');\n"
        "INSERT INTO PRM_CAMPANIA (CAMPCODE, CAMPNOMB, CAMPDESC, CAMPTIPO, CAMPFDESDE, CAMPFHASTA, UACODE, CAMPESTADO, CAMPTIPDUR) VALUES (1315, 'TEST-FACL', 'Campania FACL', 'P', SYSDATE - 10, SYSDATE + 365, 'tienda', 'V', 'P');\n\n"
        "-- Puntos de venta / Unidades\n"
        "INSERT INTO PRM_ACCUNIDAD (UACODE, ACPCODE) VALUES ('tienda', '1');\n"
        "INSERT INTO PRM_ACCUNIDAD (UACODE, ACPCODE) VALUES ('1', '1');\n\n"
        "-- Acciones soportadas\n"
        "INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('SiClienteCumpleQue', 'Si Cliente Cumple Que', 'Validacion de cliente');\n"
        "INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('SiExisteItem', 'Si Existe Item', 'Condicion existencia item');\n"
        "INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('ParaTodoItem', 'Para Todo Item', 'Condicion para todo item');\n"
        "INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('ItemMasBaratoGratis', 'Item Mas Barato Gratis', 'Item gratis');\n"
        "INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('DescuentoACondicion', 'Descuento a Condicion', 'Descuento condicional');\n"
        "INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('DescAlTotal', 'Descuento Al Total', 'Descuento total');\n\n"
        "-- Atributos SPF\n"
        "INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE) VALUES ('cliente', 'RUT del Cliente', 'Cliente', '1', 'S', 'Cliente', '3');\n"
        "INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE) VALUES ('sku', 'Codigo SKU Producto', 'SKU', '1', 'S', 'Producto', '1');\n"
        "INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE) VALUES ('marca', 'Codigo Marca', 'Marca', '1', 'S', 'Producto', '1');\n"
        "INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE) VALUES ('monto', 'Monto Transaccion', 'Monto', '1', 'N', 'Transaccion', '2');\n"
        "INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE) VALUES ('cant', 'Cantidad Items', 'Cantidad', '1', 'N', 'Transaccion', '2');\n"
        "INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE) VALUES ('fpago', 'Forma de Pago', 'Forma Pago', '1', 'S', 'Pago', '4');\n\n"
        "-- Parámetros de directorio de generación\n"
        "INSERT INTO PRM_PARAMETRO (PARCODE, PARNOMB, PARTIPO, PARDISTR, PARTIPDAT, PARVALOR) VALUES ('adm.archivos.promo.dirGeneracion', 'Directorio generacion', 'G', 'L', 'S', '/tmp');\n"
        "COMMIT;\n"
        "EXIT;"
    )

    add_header(doc, "4.3. PostgreSQL DDL: docker/postgres-init/01_schema.sql", level=2)
    doc.add_paragraph("Secuencias y tablas en PostgreSQL (ejecutado automáticamente al iniciar el contenedor):")
    add_code_block(doc,
        "CREATE SEQUENCE IF NOT EXISTS seq_promocion START WITH 1000 INCREMENT BY 1;\n"
        "CREATE SEQUENCE IF NOT EXISTS seq_promocion_usr START WITH 1000 INCREMENT BY 1;\n"
        "CREATE SEQUENCE IF NOT EXISTS seq_lista_val START WITH 100 INCREMENT BY 1;\n"
        "CREATE SEQUENCE IF NOT EXISTS seq_campania START WITH 100 INCREMENT BY 1;\n"
        "CREATE SEQUENCE IF NOT EXISTS seq_auditoria START WITH 1 INCREMENT BY 1;\n"
        "CREATE SEQUENCE IF NOT EXISTS seq_file_prom START WITH 1 INCREMENT BY 1;\n"
        "CREATE SEQUENCE IF NOT EXISTS seq_envio_prom START WITH 1 INCREMENT BY 1;\n\n"
        "CREATE TABLE IF NOT EXISTS PRM_PROMOCION (\n"
        "    PRMCODE BIGINT PRIMARY KEY, CAMPCODE BIGINT, CTLCODE BIGINT, TPRMCODE VARCHAR(50),\n"
        "    PRMNOMB VARCHAR(100), PRMFDESDE TIMESTAMP, PRMFHASTA TIMESTAMP, PRMTIPDESC VARCHAR(50),\n"
        "    PRMTIPORIG VARCHAR(10), PRMACUM VARCHAR(10), PRMPRIOR INTEGER, PRMREPITE INTEGER,\n"
        "    PRMTIPEJEC VARCHAR(10), PRMEVALOBJ VARCHAR(10), PRMESTADO VARCHAR(10), PRMDESCRIP VARCHAR(255),\n"
        "    PRMOBJETIVO VARCHAR(255), USUCODE VARCHAR(50), PRMFECHACREA TIMESTAMP, PRMFECHAMOD TIMESTAMP,\n"
        "    PRMCODUSR BIGINT, PRMAREA VARCHAR(10), UACODE VARCHAR(50), PRMTIPDUR VARCHAR(10),\n"
        "    PRMFECGEN TIMESTAMP, PRMREDOND VARCHAR(10), PRMOPCONBEN VARCHAR(10), PRMUSUMOD VARCHAR(50),\n"
        "    PRMPREAFEC VARCHAR(10), PRMSIMULA VARCHAR(10)\n"
        ");\n\n"
        "CREATE TABLE IF NOT EXISTS PRM_REGLA ( PRMCODE BIGINT, REGCORR INTEGER, REGTIPO VARCHAR(10), REGOPCION INTEGER, REGLOGIC VARCHAR(10), REGPAREINI INTEGER, ACCCODE VARCHAR(50), REGPAREFIN INTEGER, PRIMARY KEY (PRMCODE, REGCORR) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_CONDICION ( PRMCODE BIGINT, REGCORR INTEGER, CONDCORR INTEGER, CONDLOGIC VARCHAR(10), CONDPAREINI INTEGER, CONDTIPVAR VARCHAR(50), CONDVARIAB VARCHAR(50), CONDOPER VARCHAR(20), CONDTIPVAL VARCHAR(10), CONDVALOR VARCHAR(255), CONDVALDESC VARCHAR(255), CONDPAREFIN INTEGER, PRIMARY KEY (PRMCODE, REGCORR, CONDCORR) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_LISTCOND ( PRMCODE BIGINT, REGCORR INTEGER, CONDCORR INTEGER, PLISCODE VARCHAR(50), PLISDESC VARCHAR(255) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_CAMPANIA ( CAMPCODE BIGINT PRIMARY KEY, CAMPNOMB VARCHAR(100), CAMPDESC VARCHAR(255), CAMPTIPO VARCHAR(50), CAMPFDESDE TIMESTAMP, CAMPFHASTA TIMESTAMP, UACODE VARCHAR(50), CAMPESTADO VARCHAR(10), CAMPPADRE VARCHAR(50), CAMPTIPDUR VARCHAR(10) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_HORARIO ( PRMCODE BIGINT, DHORCORR INTEGER, DHORTIPO VARCHAR(10), DHORPER VARCHAR(10), DHORDIA INTEGER, DHORDESDE TIMESTAMP, DHORHASTA TIMESTAMP, PRIMARY KEY (PRMCODE, DHORCORR) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_ACCUNIDAD ( UACODE VARCHAR(50), ACPCODE VARCHAR(50) );\n"
        "CREATE TABLE IF NOT EXISTS MOD_ACCION ( ACCCODE VARCHAR(50) PRIMARY KEY, ACCDISPLAY VARCHAR(100), ACCDESC VARCHAR(255) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_ATRIBUTO ( ATRCODE VARCHAR(50) PRIMARY KEY, ATRDESC VARCHAR(255), ATRDISPLAY VARCHAR(100), ATRTIPO VARCHAR(50), ATRTIPDAT VARCHAR(50), VALCODE VARCHAR(50), ENTNOMB VARCHAR(50), ENTCODE VARCHAR(50), ATRCOND VARCHAR(10), ATRBENEF VARCHAR(10), ATRPERM VARCHAR(10), ATREVOBJ VARCHAR(10), ATRINFOR VARCHAR(10), ATRHAYDEFAULT VARCHAR(10), ATRDEFAULT VARCHAR(50), ATRSEPMIL VARCHAR(10), ATRCODWS VARCHAR(50) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_PARAMETRO ( PARCODE VARCHAR(100) PRIMARY KEY, PARNOMB VARCHAR(100), PARTIPO VARCHAR(50), PARDISTR VARCHAR(50), PARTIPDAT VARCHAR(50), PARVALCODE VARCHAR(50), PARDEFAULT VARCHAR(100), PARVALOR VARCHAR(255), PARHELP VARCHAR(255) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_LISTA_VAL ( LISCORR BIGINT PRIMARY KEY, LISTIPO VARCHAR(10), LISVARCOD VARCHAR(50), LISVARVALUN VARCHAR(10), LISVARVALOR VARCHAR(50), JARVISID VARCHAR(100), LISESTADO VARCHAR(10) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_LISTA_DET ( LISCORR BIGINT, DLISCODE VARCHAR(50), DLISVALOR NUMERIC(10,2) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_PRORATEO ( PRMCODE BIGINT, PRTCORR INTEGER, PRTCODVAR VARCHAR(50), PRIMARY KEY (PRMCODE, PRTCORR) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_PRORATEO_DET ( PRMCODE BIGINT, PRTCORR INTEGER, PRTCODVAR VARCHAR(50) );\n"
        "CREATE TABLE IF NOT EXISTS PRM_AUDIT ( AUDCORR BIGINT PRIMARY KEY, AUDUSER VARCHAR(50), AUDFECHA TIMESTAMP, AUDACCION VARCHAR(50), AUDTABLA VARCHAR(50), AUDREGISTRO VARCHAR(255) );\n"
        "CREATE TABLE IF NOT EXISTS SIS_VALIDACION ( VALCODE BIGINT PRIMARY KEY, VALNOMB VARCHAR(100), VALTIPO VARCHAR(50), VALMODUSU VARCHAR(50), VALORDEN INTEGER );\n"
        "CREATE TABLE IF NOT EXISTS PRDMRCEF ( CMARCA VARCHAR(50) PRIMARY KEY, XDESC_MARCA VARCHAR(255) );"
    )

    # --- SECCIÓN 5: ARCHIVOS DE CONFIGURACIÓN ---
    add_header(doc, "5. Archivos de Configuración de Servicios y Mocks", level=1)

    add_header(doc, "5.1. docker-compose.yml", level=2)
    doc.add_paragraph("Definición de los 4 contenedores locales (Pub/Sub, Oracle, Postgres y WireMock):")
    add_code_block(doc,
        "version: '3.8'\n"
        "services:\n"
        "  pubsub-emulator:\n"
        "    image: gcr.io/google.com/cloudsdktool/google-cloud-cli:emulators\n"
        "    container_name: reparser-pubsub-emulator\n"
        "    ports: [\"8086:8085\"]\n"
        "    command: gcloud beta emulators pubsub start --project=core-commerce-prod --host-port=0.0.0.0:8085\n\n"
        "  oracle-pangui:\n"
        "    image: gvenzl/oracle-free:latest\n"
        "    container_name: reparser-oracle-pangui\n"
        "    ports: [\"1521:1521\"]\n"
        "    environment:\n"
        "      ORACLE_PASSWORD: admin_password\n"
        "      APP_USER: SPF_USER\n"
        "      APP_USER_PASSWORD: spf_password\n"
        "    volumes:\n"
        "      - ./docker/oracle-init:/docker-entrypoint-initdb.d\n\n"
        "  postgres-db:\n"
        "    image: postgres:15-alpine\n"
        "    container_name: reparser-postgres-db\n"
        "    ports: [\"5435:5432\"]\n"
        "    environment:\n"
        "      POSTGRES_DB: spf_db\n"
        "      POSTGRES_USER: spf_user\n"
        "      POSTGRES_PASSWORD: spf_password\n"
        "    volumes:\n"
        "      - ./docker/postgres-init:/docker-entrypoint-initdb.d\n\n"
        "  wiremock:\n"
        "    image: wiremock/wiremock:latest\n"
        "    container_name: reparser-mock-apis\n"
        "    ports: [\"8089:8080\"]\n"
        "    volumes:\n"
        "      - ./docker/wiremock/mappings:/home/wiremock/mappings\n"
        "    command: [\"--global-response-templating\", \"--verbose\"]"
    )

    add_header(doc, "5.2. docker/wiremock/mappings/segment-ruts.json", level=2)
    doc.add_paragraph("Mock de respuesta de la API de clientes con los 4 RUTs de prueba:")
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

    add_header(doc, "5.3. payload-segmento.json", level=2)
    doc.add_paragraph("Payload para disparar la prueba con condición de segmento de clientes:")
    add_code_block(doc,
        "{\n"
        '  "channel": { "anyOf": ["POS"], "noneOf": [] },\n'
        '  "stores": { "anyOf": ["99"], "noneOf": [] },\n'
        '  "data": {\n'
        '    "id": "promo-test-segmento-001",\n'
        '    "tenant": "falabella-cl",\n'
        '    "code": "999001",\n'
        '    "name": "[NO_SEND] Promo Test Segmento Cliente",\n'
        '    "description": "Prueba de RUTs inyectados por segmento",\n'
        '    "state": "PUBLISHED",\n'
        '    "startDate": "2026-11-30T00:00:00.000Z",\n'
        '    "endDate": "2026-12-31T00:00:00.000Z",\n'
        '    "conditions": {\n'
        '      "ruleset": {\n'
        '        "rules": [{\n'
        '          "key": "489b85e3-bd53-54a6-86d3-09a92f18fc2a",\n'
        '          "value": { "singleValue": "lista Oscar" },\n'
        '          "operator": "anyOf"\n'
        "        }],\n"
        '        "operator": "AND"\n'
        "      }\n"
        "    },\n"
        '    "actions": {\n'
        '      "offers": {\n'
        '        "rules": [{\n'
        '          "key": "73db1a21-432e-57ac-9e19-50bd7e22f75c",\n'
        '          "value": { "singleValue": "10" },\n'
        '          "operator": "="\n'
        "        }],\n"
        '        "operator": "AND"\n'
        "      }\n"
        "    },\n"
        '    "sellerId": { "value": { "multiValue": ["FALABELLA_CHILE"] } }\n'
        "  }\n"
        "}"
    )

    # --- SECCIÓN 6: SECUENCIA DE EJECUCIÓN PASO A PASO EN MAC ---
    add_header(doc, "6. Secuencia de Ejecución Paso a Paso en Terminal (macOS)", level=1)

    steps = [
        ("Paso 1: Iniciar Contenedores Docker",
         "Abre la Terminal en tu Mac (carpeta raíz del proyecto) y arranca todos los servicios:",
         "cd ~/falabella/APP02269-promotion-reparser-uat\n"
         "docker compose up -d\n"
         "docker compose ps"
        ),

        ("Paso 2: Inicializar Suscripciones en el Emulador Pub/Sub",
         "Ejecuta estos curls para registrar la suscripción antes de que la app se conecte:",
         'curl -s -X PUT http://localhost:8086/v1/projects/core-commerce-prod/subscriptions/promodef-promotion-pangui-subscription \\\n'
         '  -H "Content-Type: application/json" \\\n'
         '  -d \'{"topic":"projects/core-commerce-prod/topics/jarvis-promotions"}\'\n\n'
         'curl -s -X PUT http://localhost:8086/v1/projects/core-commerce-prod/subscriptions/promodef-discount-list-pangui-subscription \\\n'
         '  -H "Content-Type: application/json" \\\n'
         '  -d \'{"topic":"projects/core-commerce-prod/topics/jarvis-promotions"}\''
        ),

        ("Paso 3: Inicializar Tablas y Datos en Oracle (FREEPDB1)",
         "Crea el esquema y datos en el contenedor de Oracle:",
         '# 1. Crear las 17 tablas con SPF_USER en FREEPDB1:\n'
         'docker exec -i reparser-oracle-pangui bash -c "sqlplus -s SPF_USER/spf_password@//localhost:1521/FREEPDB1 @/docker-entrypoint-initdb.d/01_schema.sql <<EOF\nexit;\nEOF"\n\n'
         '# 2. Insertar los datos maestros (Campañas y Atributos):\n'
         'docker exec -i reparser-oracle-pangui bash -c "(cat /docker-entrypoint-initdb.d/02_data.sql; echo -e \'\\nCOMMIT;\\nEXIT;\') | sqlplus -s SPF_USER/spf_password@//localhost:1521/FREEPDB1"\n\n'
         '# 3. Confirmar que se crearon las 17 tablas:\n'
         'docker exec -i reparser-oracle-pangui bash -c "echo \'SELECT COUNT(*) AS TABLAS FROM USER_TABLES;\' | sqlplus -s SPF_USER/spf_password@//localhost:1521/FREEPDB1"'
        ),

        ("Paso 4: Iniciar la Aplicación Spring Boot",
         "En tu terminal arranca la app con el perfil local:",
         "mvn spring-boot:run -Dspring-boot.run.profiles=local\n\n"
         "# Espera hasta ver en la consola:\n"
         "# Tomcat started on port(s): 8080 (http)\n"
         "# Jarvis Pangui Transformer Started. Version 0.0.1"
        ),

        ("Paso 5: Inyectar la Promoción de Segmento de Clientes (RUTs)",
         "Abre otra pestaña en la Terminal de tu Mac y dispara la prueba:",
         'curl -X POST "http://localhost:8080/api/test/promotion-from-file?filePath=payload-segmento.json"'
        ),

        ("Paso 6: Validar los 4 RUTs Guardados en PostgreSQL (FACL)",
         "Verifica la persistencia de los 4 RUTs resueltos desde WireMock:",
         '# Consultar la tabla PRM_LISTCOND:\n'
         'docker exec -i reparser-postgres-db psql -U spf_user -d spf_db -c "SELECT prmcode, pliscode AS rut FROM PRM_LISTCOND;"\n\n'
         '# Consultar la condición en PRM_CONDICION:\n'
         'docker exec -i reparser-postgres-db psql -U spf_user -d spf_db -c "SELECT prmcode, condvariab, condoper, condvalor FROM PRM_CONDICION WHERE condvariab = \'cliente\';"'
        ),

        ("Paso 7: Inyectar Promoción para Oracle (FACO / Colombia)",
         "Inyecta el payload estándar para probar el motor Oracle:",
         'curl -X POST "http://localhost:8080/api/test/promotion-from-file?filePath=payload.json"'
        ),

        ("Paso 8: Validar en Oracle (FREEPDB1)",
         "Verifica la promoción creada con ID 1000 en Oracle:",
         'docker exec -i reparser-oracle-pangui bash -c "echo \'SELECT PRMCODE, PRMNOMB, PRMESTADO, PRMFDESDE, PRMFHASTA FROM PRM_PROMOCION;\' | sqlplus -s SPF_USER/spf_password@//localhost:1521/FREEPDB1"'
        ),

        ("Paso 9: Validar la Caché y las Llamadas en WireMock",
         "1. Reenvía el comando del Paso 5. Observarás en los logs que no vuelve a consultar la API externa:\n"
         "   [SEGMENT-TRACE] Retornando RUTs desde caché para segmento: lista Oscar (cantidad: 4)\n\n"
         "2. Abre en tu navegador de Mac: http://localhost:8089/__admin/requests para ver las trazas HTTP capturadas.",
         ""
        )
    ]

    for title, desc, cmd in steps:
        add_header(doc, title, level=2)
        doc.add_paragraph(desc)
        if cmd:
            add_code_block(doc, cmd)

    output_path = "Manual_Maestro_Pruebas_Local_MacBook_Modelamiento_y_Scripts.docx"
    doc.save(output_path)
    print(f"Document created successfully at: {output_path}")

if __name__ == "__main__":
    build_complete_master_doc()
