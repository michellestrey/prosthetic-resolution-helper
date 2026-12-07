package com.prh.adapter.out.catalog;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.prh.domain.model.CaseQuery;
import com.prh.domain.model.ProstheticComponent;
import com.prh.domain.port.out.ComponentCatalogPort;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

/** Temporary adapter. Replace with a database adapter (JPA, JDBC...) implementing the same port. */
@Component
public class InMemoryComponentCatalog implements ComponentCatalogPort {

    private final List<ProstheticComponent> components;

    public InMemoryComponentCatalog(ObjectMapper mapper) throws IOException {
        try (InputStream in = new ClassPathResource("catalog-sample.json").getInputStream()) {
            this.components = mapper.readValue(in, new TypeReference<>() {});
        }
    }

    @Override
    public List<ProstheticComponent> find(CaseQuery q) {
        return components.stream()
                .filter(c -> q.implantSystem() == null || c.implantSystem().equalsIgnoreCase(q.implantSystem()))
                .filter(c -> c.prosthesisType() == q.prosthesisType())
                .filter(c -> q.gingivalHeightMm() >= c.minGingivalHeightMm()
                        && q.gingivalHeightMm() <= c.maxGingivalHeightMm())
                .toList();
    }
}
