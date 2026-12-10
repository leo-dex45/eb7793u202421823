package com.coldchain.storage.platform.u202421823.eb7793u202421823.Shared.Domain.model.valueobjects;

public enum StorageCapacityUnit {

    KG,

    TON;

    public static StorageCapacityUnit from(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("validation.storage.capacity.unit.invalid");
        }
        return switch (value) {
            case "KG" -> KG;
            case "TON" -> TON;
            default -> throw new IllegalArgumentException("validation.storage.capacity.unit.invalid");
        };
    }
}
