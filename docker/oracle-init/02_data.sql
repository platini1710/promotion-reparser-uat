-- =====================================================================
-- Datos Iniciales Oracle para Pangui / SPF (Simulación Local)
-- =====================================================================

-- Campañas iniciales (coincidentes con application.yaml / env)
INSERT INTO PRM_CAMPANIA (CAMPCODE, CAMPNOMB, CAMPDESC, CAMPTIPO, CAMPFDESDE, CAMPFHASTA, UACODE, CAMPESTADO, CAMPPADRE, CAMPTIPDUR)
VALUES (88, 'TEST-JARVIS-TO-SPF', 'Campania Test', 'P', SYSDATE - 10, SYSDATE + 365, 'tienda', 'V', NULL, 'P');

INSERT INTO PRM_CAMPANIA (CAMPCODE, CAMPNOMB, CAMPDESC, CAMPTIPO, CAMPFDESDE, CAMPFHASTA, UACODE, CAMPESTADO, CAMPPADRE, CAMPTIPDUR)
VALUES (10803, 'TEST-TOPE', 'Campania TOPE', 'P', SYSDATE - 10, SYSDATE + 365, 'tienda', 'V', NULL, 'P');

INSERT INTO PRM_CAMPANIA (CAMPCODE, CAMPNOMB, CAMPDESC, CAMPTIPO, CAMPFDESDE, CAMPFHASTA, UACODE, CAMPESTADO, CAMPPADRE, CAMPTIPDUR)
VALUES (214, 'TEST-FAPE', 'Campania FAPE', 'P', SYSDATE - 10, SYSDATE + 365, 'tienda', 'V', NULL, 'P');

INSERT INTO PRM_CAMPANIA (CAMPCODE, CAMPNOMB, CAMPDESC, CAMPTIPO, CAMPFDESDE, CAMPFHASTA, UACODE, CAMPESTADO, CAMPPADRE, CAMPTIPDUR)
VALUES (1315, 'TEST-FACL', 'Campania FACL', 'P', SYSDATE - 10, SYSDATE + 365, 'tienda', 'V', NULL, 'P');

-- Unidad de Acceso / Puntos de Venta
INSERT INTO PRM_ACCUNIDAD (UACODE, ACPCODE) VALUES ('tienda', '1');
INSERT INTO PRM_ACCUNIDAD (UACODE, ACPCODE) VALUES ('1', '1');

-- Acciones y Reglas soportadas
INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('SiClienteCumpleQue', 'Si Cliente Cumple Que', 'Validacion de cliente');
INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('SiGrupoCliCumpleQue', 'Si Grupo Cliente Cumple Que', 'Validacion de grupo de clientes');
INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('SiPagoCumpleQue', 'Si Pago Cumple Que', 'Validacion medio de pago');
INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('SiExisteItem', 'Si Existe Item', 'Condicion de existencia de item');
INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('ParaTodoItem', 'Para Todo Item', 'Condicion para todo item');
INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('SiCumpleQue', 'Si Cumple Que', 'Condicion generica');
INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('ItemMasBaratoGratis', 'Item Mas Barato Gratis', 'Accion item gratis');
INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('DescuentoACondicion', 'Descuento a Condicion', 'Descuento condicional');
INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('DescAlTotal', 'Descuento Al Total', 'Descuento sobre total');
INSERT INTO MOD_ACCION (ACCCODE, ACCDISPLAY, ACCDESC) VALUES ('AplicaCombo', 'Aplica Combo', 'Combo de promociones');

-- Atributos SPF de Negocio
INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE)
VALUES ('cliente', 'RUT o Identificacion del Cliente', 'Cliente', '1', 'S', 'Cliente', '3');

INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE)
VALUES ('sku', 'Codigo SKU de Producto', 'SKU', '1', 'S', 'Producto', '1');

INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE)
VALUES ('marca', 'Codigo de Marca', 'Marca', '1', 'S', 'Producto', '1');

INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE)
VALUES ('monto', 'Monto de Transaccion', 'Monto', '1', 'N', 'Transaccion', '2');

INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE)
VALUES ('cant', 'Cantidad de Items', 'Cantidad', '1', 'N', 'Transaccion', '2');

INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE)
VALUES ('estilo', 'Estilo de Producto', 'Estilo', '1', 'S', 'Producto', '1');

INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE)
VALUES ('fpago', 'Forma de Pago', 'Forma Pago', '1', 'S', 'Pago', '4');

INSERT INTO PRM_ATRIBUTO (ATRCODE, ATRDESC, ATRDISPLAY, ATRTIPO, ATRTIPDAT, ENTNOMB, ENTCODE)
VALUES ('banco', 'Banco Emisor', 'Banco', '1', 'S', 'Pago', '4');

-- Parámetros Generales
INSERT INTO PRM_PARAMETRO (PARCODE, PARNOMB, PARTIPO, PARDISTR, PARTIPDAT, PARVALOR)
VALUES ('adm.archivos.promo.dirGeneracion', 'Directorio generacion', 'G', 'L', 'S', '/tmp');

INSERT INTO PRM_PARAMETRO (PARCODE, PARNOMB, PARTIPO, PARDISTR, PARTIPDAT, PARVALOR)
VALUES ('adm.archivos.cliente.dirGeneracion', 'Directorio clientes', 'G', 'L', 'S', '/tmp');

COMMIT;
