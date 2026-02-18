package com.company.mvi_clean_architecture.domain.model

data class Joke(
    val id : Int? = null,
    val punchline : String? = null,
    val setup : String? = null,
    val type : String? = null,
)
