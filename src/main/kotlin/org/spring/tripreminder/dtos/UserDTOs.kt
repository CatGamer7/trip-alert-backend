package org.spring.tripreminder.dtos

import org.spring.tripreminder.OsrmTransportType


data class CreateUserDTO(
    val username: String,
    val password: String,
    val timeOffset: Int = 10,
    val preferredTransport: OsrmTransportType,
)

data class UpdateUserDTO(
    val timeOffset: Int? = null,
    val preferredTransport: OsrmTransportType? = null
)

data class ResponseUserDTO(
    val id: Long,
    val username: String,
    val timeOffset: Int,
    val preferredTransport: OsrmTransportType
)
