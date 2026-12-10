
package com.prh.adapter.out.catalog;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prh.domain.model.CaseQuery;
import com.prh.domain.model.ProstheticComponent;

import java.lang.reflect.Field;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InMemoryComponentCatalogTest {

    private InMemoryComponentCatalog catalog;

    @BeforeEach
    void setUp() throws Exception {
        catalog = new InMemoryComponentCatalog(new ObjectMapper());

        Field field = InMemoryComponentCatalog.class
                .getDeclaredField("components");

        field.setAccessible(true);

        List<ProstheticComponent> components = List.of();
    }

    @Test
    void shouldFindOpenTrayImpressionTransfer() {
        var query = new CaseQuery(
                true, "TISSUE_LEVEL_RN", null, null, null
        );

        List<ProstheticComponent> results = catalog.find(query);

        assertTrue(
                results.stream().anyMatch(c -> c.code().equals("048.090"))
        );
    }

    @Test
    void shouldNotRestrictSearchToAbutments() {
        var query = new CaseQuery(
                true, null, null, null, null
        );

        List<ProstheticComponent> results = catalog.find(query);

        assertTrue(
                results.stream().anyMatch(c -> "IMPRESSION".equals(c.category()))
        );
    }
}
