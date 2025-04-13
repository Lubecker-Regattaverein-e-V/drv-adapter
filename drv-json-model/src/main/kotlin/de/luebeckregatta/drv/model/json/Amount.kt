package de.luebeckregatta.drv.model.json

import com.fasterxml.jackson.annotation.JsonProperty

data class Amount(
    
	@field:JsonProperty("base")
	val base: Double? = null,

	@field:JsonProperty("including_vat")
	val including_vat: Double? = null,

	@field:JsonProperty("excluding_vat")
	val excluding_vat: Double? = null,

	@field:JsonProperty("vat")
	val vat: Double? = null,

	@field:JsonProperty("rate")
	val rate: Double? = null
)