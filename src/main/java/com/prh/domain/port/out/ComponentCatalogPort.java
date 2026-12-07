package com.prh.domain.port.out;

import com.prh.domain.model.CaseQuery;
import com.prh.domain.model.ProstheticComponent;
import java.util.List;

public interface ComponentCatalogPort {
    List<ProstheticComponent> find(CaseQuery query);
}
