package com.miguel.tibia_merchants_api.data.scraper.weapons

/**
 * Maps every weapon category to the TibiaWiki page that holds its table and to the
 * parser for it. Before the HTML was fetched through the MediaWiki API each parser
 * downloaded its own page; this keeps that knowledge in one place.
 */
enum class WeaponCategory(
    val page: String,
    private val aliases: Set<String>,
    val parse: (Weapons) -> Any?
) {
    AXE("Axe_Weapons", setOf("axe weapons"), Weapons::axesWeapons),
    CLUB("Club_Weapons", setOf("club weapons"), Weapons::clubWeapons),
    SWORD("Sword_Weapons", setOf("sword weapons"), Weapons::swordsWeapons),
    RODS("Rods", setOf("rods"), Weapons::rods),
    WANDS("Wands", setOf("wands"), Weapons::wands),
    OLD_WANDS("Old_Wands_and_Rods", setOf("old wands", "old wands (deprecated)"), Weapons::oldWands),
    THROWING("Distance_Weapons", setOf("throwing weapons"), Weapons::throwingWeapons),
    BOWS("Distance_Weapons", setOf("bows"), Weapons::bows),
    CROSSBOWS("Distance_Weapons", setOf("crossbows"), Weapons::crowBows),
    BOW_AMMUNITION("Bow_Ammunition", setOf("bow ammunition"), Weapons::arrows),
    CROSSBOW_AMMUNITION("Distance_Weapons", setOf("crossbow ammunition"), Weapons::bolts);

    companion object {
        fun fromName(name: String): WeaponCategory? = name.lowercase().let { key -> entries.firstOrNull { key in it.aliases } }

        /** Pages needed by GET /weapons (rods and old wands are not part of the aggregate). */
        val aggregatePages: Set<String> = (entries - setOf(RODS, OLD_WANDS)).map { it.page }.toSet()
    }
}
