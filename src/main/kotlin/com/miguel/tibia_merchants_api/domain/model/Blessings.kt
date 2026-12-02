package com.miguel.tibia_merchants_api.domain.model

data class Blessing(
    var description: String? = null,
    var blessings: ArrayList<Blessings>? = null
)
data class Blessings(
    var name: String? = null,
    var npc_location: String? = null,
    var img: String? = null,
    var store_price: String? = null,
    var aditional_info: String? = null,
    var premium: String? = null,
)