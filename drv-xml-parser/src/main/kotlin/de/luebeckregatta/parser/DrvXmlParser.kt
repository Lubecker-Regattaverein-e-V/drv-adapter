package de.luebeckregatta.parser

import com.fasterxml.jackson.annotation.JsonInclude
import tools.jackson.databind.MapperFeature
import tools.jackson.databind.SerializationFeature
import tools.jackson.dataformat.xml.XmlMapper
import tools.jackson.module.jakarta.xmlbind.JakartaXmlBindAnnotationModule
import de.rudern.schemas.service.ausschreibung._2010.TAusschreibung
import de.rudern.schemas.service.meldungen._2010.RegattaMeldungen
import de.rudern.schemas.vereinsliste._2008.TVereine

object DrvXmlParser {

    private val xmlMapper = XmlMapper.builder()
        .defaultUseWrapper(false)
        .enable(SerializationFeature.INDENT_OUTPUT)
        .disable(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY)
        .changeDefaultPropertyInclusion { it.withValueInclusion(JsonInclude.Include.NON_EMPTY) }
        .addModule(JakartaXmlBindAnnotationModule())
        .build()

    fun parseMeldungen(xmlString: String): RegattaMeldungen {
        return xmlMapper.readValue(xmlString, RegattaMeldungen::class.java)
    }

    fun writeMeldungenAsXmlString(meldungen: RegattaMeldungen): String {
        return xmlMapper.writeValueAsString(meldungen)
    }

    fun parseVereine(xmlString: String): TVereine {
        return xmlMapper.readValue(xmlString, TVereine::class.java)
    }

    fun parseAusschreibung(xmlString: String): TAusschreibung {
        return xmlMapper.readValue(xmlString, TAusschreibung::class.java)
    }
}
