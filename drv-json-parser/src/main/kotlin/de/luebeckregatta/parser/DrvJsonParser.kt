package de.luebeckregatta.parser

import tools.jackson.databind.json.JsonMapper
import tools.jackson.module.kotlin.KotlinFeature
import tools.jackson.module.kotlin.KotlinModule
import de.luebeckregatta.drv.model.json.DrvRegatta

object DrvJsonParser {

    private val kotlinModule = KotlinModule.Builder().configure(KotlinFeature.NullToEmptyCollection, true)
        .build()

    private val jsonMapper = JsonMapper.builder()
        .addModule(kotlinModule)
        .build()

    fun parseDrvRegatta(jsonString: String): DrvRegatta {
        return jsonMapper.readValue(jsonString, DrvRegatta::class.java)
    }
}
