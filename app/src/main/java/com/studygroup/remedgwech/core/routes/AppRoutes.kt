package com.studygroup.remedgwech.core.routes

import kotlinx.serialization.Serializable

@Serializable
object Login

@Serializable
data class Register(val username: String)

@Serializable
object Home