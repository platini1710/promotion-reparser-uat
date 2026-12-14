package com.falabella.spf.services.brand;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Habilita el motor de scheduling de Spring exclusivamente para dar soporte
 * al refresco programado de la cache de marcas de FAPE
 * ({@link FapeBrandCacheService#refreshCache()}).
 * <p>
 * Nota: {@code @EnableScheduling} activa el procesamiento de anotaciones
 * {@code @Scheduled} a nivel de contexto. Actualmente la única tarea
 * programada del proyecto es la de FAPE, por lo que ninguna otra unidad de
 * negocio se ve afectada por esta configuración.
 */
@Configuration
@EnableScheduling
public class FapeBrandSchedulingConfig {
}

