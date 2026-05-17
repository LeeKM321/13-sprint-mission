package com.sprint.mission.discodeit.service.jcf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public abstract class BaseJCFService<T> {
    protected final Map<UUID, T> data;

    public BaseJCFService() {
        this.data = new HashMap<>();
    }
}
