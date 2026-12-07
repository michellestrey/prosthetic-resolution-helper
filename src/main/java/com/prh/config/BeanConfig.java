package com.prh.config;

import com.prh.application.SuggestComponentsService;
import com.prh.domain.port.in.SuggestComponentsUseCase;
import com.prh.domain.port.out.ComponentCatalogPort;
import com.prh.domain.port.out.QueryInterpreterPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Wires the application core, keeping it free of Spring annotations. */
@Configuration
public class BeanConfig {

    @Bean
    SuggestComponentsUseCase suggestComponentsUseCase(QueryInterpreterPort interpreter, ComponentCatalogPort catalog) {
        return new SuggestComponentsService(interpreter, catalog);
    }
}
