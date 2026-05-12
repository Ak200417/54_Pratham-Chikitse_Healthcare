package com.example.project54

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun emergencyGuide_hasTwentyOfflineProtocols() {
        assertEquals(20, EmergencyData.emergencies.size)
        assertTrue(EmergencyData.emergencies.all { it.steps.size == 4 })
        assertTrue(EmergencyData.emergencies.all { it.titleEn.isNotBlank() && it.titleKn.isNotBlank() })
        assertTrue(EmergencyData.emergencies.all { it.dosEn.isNotEmpty() && it.dontsEn.isNotEmpty() })
    }

    @Test
    fun supportData_hasOfflineHospitalsAndKitItems() {
        assertEquals(3, EmergencyData.hospitals.size)
        assertTrue(EmergencyData.hospitals.all { it.phone.isNotBlank() && it.etaMinutes > 0 })
        assertTrue(EmergencyData.kitItems.size >= 10)
        assertTrue(EmergencyData.kitItems.all { it.nameEn.isNotBlank() && it.nameKn.isNotBlank() })
    }
}
