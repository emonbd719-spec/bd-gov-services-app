package com.example

import com.example.data.ServiceCatalog
import com.example.data.ServiceCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun catalog_has_over_30_services_and_all_categories() {
    assertTrue(ServiceCatalog.services.size >= 30)
    val expectedCategories = ServiceCategory.entries.filter {
      it != ServiceCategory.ALL && it != ServiceCategory.FAVORITES
    }
    expectedCategories.forEach { category ->
      assertTrue(
        "Category ${category.id} should contain services",
        ServiceCatalog.services.any { it.category == category }
      )
    }
    val ids = ServiceCatalog.services.map { it.id }.toSet()
    assertEquals(ServiceCatalog.services.size, ids.size)
  }
}
