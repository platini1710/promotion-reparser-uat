//
// Este archivo ha sido generado por Eclipse Implementation of JAXB v2.3.7 
// Visite https://eclipse-ee4j.github.io/jaxb-ri 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2026.12.11 a las 07:11:32 PM CLST 
//


package com.falabella.spf.soap.gen;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="generaParcialWSReturn" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "generaParcialWSReturn"
})
@XmlRootElement(name = "generaParcialWSResponse")
public class GeneraParcialWSResponse {

    @XmlElement(required = true)
    protected String generaParcialWSReturn;

    /**
     * Obtiene el valor de la propiedad generaParcialWSReturn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeneraParcialWSReturn() {
        return generaParcialWSReturn;
    }

    /**
     * Define el valor de la propiedad generaParcialWSReturn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeneraParcialWSReturn(String value) {
        this.generaParcialWSReturn = value;
    }

}
