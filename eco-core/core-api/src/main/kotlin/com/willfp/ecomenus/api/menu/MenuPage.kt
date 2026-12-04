package com.willfp.ecomenus.api.menu

/** One page of a menu. */
data class MenuPage(
    val page: Int,

    /** Item lookup strings for the mask, numbered from 1 in [maskPattern]. */
    val maskItems: List<String>,

    /** One string per row, nine characters each. */
    val maskPattern: List<String>
)
