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
 *         &lt;element name="usucode" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="prmcodusr" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
    "usucode",
    "prmcodusr"
})
@XmlRootElement(name = "generaParcialWS")
public class GeneraParcialWS {

    @XmlElement(required = true)
    protected String usucode;
    @XmlElement(required = true)
    protected String prmcodusr;

    /**
     * Obtiene el valor de la propiedad usucode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUsucode() {
        return usucode;
    }

    /**
     * Define el valor de la propiedad usucode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUsucode(String value) {
        this.usucode = value;
    }

    /**
     * Obtiene el valor de la propiedad prmcodusr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrmcodusr() {
        return prmcodusr;
    }

    /**
     * Define el valor de la propiedad prmcodusr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrmcodusr(String value) {
        this.prmcodusr = value;
    }

}
