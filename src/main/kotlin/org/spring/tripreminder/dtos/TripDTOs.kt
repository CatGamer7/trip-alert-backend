package org.spring.tripreminder.dtos

import org.locationtech.jts.geom.Point
import org.spring.tripreminder.OsrmTransportType
import java.time.LocalDateTime

data class CreateTripDTO(
    val userId: Long,
    val name: String,
    val origin: Point,
    val destination: Point,
    val plannedTime: LocalDateTime,
    val arrivalTime: LocalDateTime,
    val transportType: OsrmTransportType = OsrmTransportType.WALK,
    val reminderData: CreateReminderDTO,
)

data class UpdateTripDTO(
    val name: String? = null,
    val origin: Point? = null,
    val destination: Point? = null,
    val plannedTime: LocalDateTime? = null,
    val arrivalTime: LocalDateTime? = null,
    val transportType: OsrmTransportType? = null,
    val reminderData: UpdateReminderDTO? = null,
)

data class TripResponseDTO(
    val id: Long,
    val userId: Long,
    val name: String,
    val origin: Point,
    val destination: Point,
    val plannedTime: LocalDateTime,
    val arrivalTime: LocalDateTime,
    val transportType: OsrmTransportType,
    val reminder: ReminderResponseDTO?
)