package de.luebeckregatta.csv.parser

import tools.jackson.dataformat.csv.CsvMapper
import tools.jackson.dataformat.csv.CsvSchema
import tools.jackson.module.kotlin.KotlinModule
import de.luebeckregatta.drv.model.csv.ActiveAthlet

object DrvCsvParser {

    private val csvMapper = CsvMapper.builder()
        .addModule(KotlinModule.Builder().build())
        .build()

    fun parseDrvActiveAthlets(csvString: String): List<ActiveAthlet> {
        return csvMapper.readerFor(ActiveAthlet::class.java)
            .with(CsvSchema.emptySchema().withColumnSeparator(';').withHeader())
            .readValues<ActiveAthlet>(csvString)
            .readAll()
    }
}
