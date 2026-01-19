package com.undsf.yggdrasil.api.schemas

class Profile(
    val name: String,
    val id: String,
) {
    override fun toString() = "$id | $name"
}