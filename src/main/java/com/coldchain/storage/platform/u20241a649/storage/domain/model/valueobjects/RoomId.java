package com.coldchain.storage.platform.u20241a649.storage.domain.model.valueobjects;

public record RoomId(Long id) {

    public RoomId {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("the id not be must cero,negative or null");
        }
    }
}
