package com.coldchain.storage.platform.u202421823.eb7793u202421823.Shared.Domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public record StorageCapacity(BigDecimal amount, StorageCapacityUnit unit) {

    private static final BigDecimal MAX_DECIMAL_15_2 = new BigDecimal("9999999999999.99");

    public StorageCapacity {
        if (amount == null) {
            throw new IllegalArgumentException("validation.storage.capacity.amount.non-negative");
        }
        if (unit == null) {
            throw new IllegalArgumentException("validation.storage.capacity.unit.invalid");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("validation.storage.capacity.amount.non-negative");
        }
        BigDecimal normalized = amount.compareTo(BigDecimal.ZERO) == 0
                ? BigDecimal.ZERO
                : amount.stripTrailingZeros();
        if (normalized.scale() > 2 || amount.compareTo(MAX_DECIMAL_15_2) > 0) {
            throw new IllegalArgumentException("validation.storage.capacity.amount.scale");
        }
    }

    public StorageCapacity(BigDecimal amount, String unit) {
        this(amount, StorageCapacityUnit.from(unit));
    }


    public StorageCapacity subtract(StorageCapacity other) {
        if (other == null) {
            throw new IllegalArgumentException("validation.storage.capacity.amount.non-negative");
        }
        if (this.unit != other.unit) {
            throw new IllegalArgumentException("error.storage-capacity-unit-mismatch-business-rule.message");
        }
        BigDecimal remaining = this.amount.subtract(other.amount);
        if (remaining.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("error.insufficient-storage-capacity-business-rule.message");
        }
        return new StorageCapacity(remaining, this.unit);
    }


    public boolean isPositive() {
        return amount.compareTo(BigDecimal.ZERO) > 0;
    }


    public boolean hasSameUnit(StorageCapacity other) {
        return other != null && this.unit == other.unit;
    }


    public boolean isAtLeast(StorageCapacity other) {
        return hasSameUnit(other) && this.amount.compareTo(other.amount) >= 0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StorageCapacity other)) {
            return false;
        }
        return this.unit == other.unit && this.amount.compareTo(other.amount) == 0;
    }


    @Override
    public int hashCode() {
        BigDecimal normalized = amount.compareTo(BigDecimal.ZERO) == 0
                ? BigDecimal.ZERO
                : amount.stripTrailingZeros();
        return Objects.hash(normalized, unit);
    }
}
