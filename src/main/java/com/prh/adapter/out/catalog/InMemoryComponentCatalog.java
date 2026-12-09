package com.prh.adapter.out.catalog;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.prh.domain.model.CaseQuery;
import com.prh.domain.model.ProsthesisType;
import com.prh.domain.model.ProstheticComponent;
import com.prh.domain.port.out.ComponentCatalogPort;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

/** Temporary adapter. Replace with a database adapter (JPA, JDBC...) implementing the same port. */
@Component
public class InMemoryComponentCatalog implements ComponentCatalogPort {

    private static final Logger log = LoggerFactory.getLogger(InMemoryComponentCatalog.class);
    private static final Path LOCAL_FILE = Path.of("local-data", "rn-catalog-v2-draft.json");

    private final List<ProstheticComponent> components;

    public InMemoryComponentCatalog(ObjectMapper mapper) throws IOException {
        ObjectMapper lenient = mapper.copy().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        this.components = load(lenient);
    }

    private static List<ProstheticComponent> load(ObjectMapper mapper) throws IOException {
        if (Files.exists(LOCAL_FILE)) {
            log.info("Catalog loaded from local-data");
            try (InputStream in = Files.newInputStream(LOCAL_FILE)) {
                return read(mapper, in);
            }
        }
        log.info("Catalog loaded from the public sample");
        try (InputStream in = new ClassPathResource("catalog-sample.json").getInputStream()) {
            return read(mapper, in);
        }
    }

    /** Accepts either a plain list or an object with a "components" list. */
    private static List<ProstheticComponent> read(ObjectMapper mapper, InputStream in) throws IOException {
        JsonNode root = mapper.readTree(in);
        JsonNode array = root.isArray() ? root : root.path("components");
        return mapper.readerForListOf(ProstheticComponent.class).readValue(array);
    }

    @Override
    public List<ProstheticComponent> find(CaseQuery q) {
        // Gingival height is not used: the catalog states no height range per component.
        return components.stream()
                .filter(c -> "ABUTMENT".equals(c.category()))
                .filter(c -> q.implantSystem() == null || matchesPlatform(c, q.implantSystem()))
                .filter(c -> matchesRestoration(c, q.prosthesisType()))
                .toList();
    }

    private static boolean matchesPlatform(ProstheticComponent c, String implantSystem) {
        return c.platform() != null && implantSystem.toUpperCase(Locale.ROOT).endsWith(c.platform());
    }

    private static boolean matchesRestoration(ProstheticComponent c, ProsthesisType type) {
        if (c.restoration() == null || type == null) return false;
        return c.restoration().equals(type.name()) || c.restoration().equals("SCREW_OR_CEMENTED");
    }
}