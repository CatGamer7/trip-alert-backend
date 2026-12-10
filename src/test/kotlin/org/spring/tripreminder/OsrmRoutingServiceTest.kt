package org.spring.tripreminder

import org.junit.jupiter.api.Test
import org.locationtech.jts.geom.Coordinate
import org.locationtech.jts.geom.GeometryFactory
import org.spring.tripreminder.serivices.OsrmRoutingService
import org.springframework.web.reactive.function.client.WebClient

class OsrmRoutingServiceTest{

    private val geometryFactory = GeometryFactory()

    private val service = OsrmRoutingService(
        webClient = WebClient.builder(),
        baseUrl = "https://router.project-osrm.org"
    )

    @Test
    fun `test calc`(){
        val origin = geometryFactory.createPoint(Coordinate(
                37.621202, 55.753544
            ))
        val destination = geometryFactory.createPoint(Coordinate(
            37.604065, 55.729876
        ))

        val duration1 = service.calculateDuration(
            origin,
            destination,
            OsrmTransportType.WALK
        )

        val duration2 = service.calculateDuration(
            origin,
            destination,
            OsrmTransportType.CAR
        )

        val duration3 = service.calculateDuration(
            origin,
            destination,
            OsrmTransportType.BIKE
        )


        println(duration1)
        println(duration2)
        println(duration3)
    }
}