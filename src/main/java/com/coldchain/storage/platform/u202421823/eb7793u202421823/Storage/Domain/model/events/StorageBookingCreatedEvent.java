package com.coldchain.storage.platform.u202421823.eb7793u202421823.Storage.Domain.model.events;

import com.coldchain.storage.platform.u202421823.eb7793u202421823.Shared.Domain.model.valueobjects.StorageCapacity;

import java.time.LocalDateTime;

public record StorageBookingCreatedEvent(
        Long roomId,
        Long bookingId,
        StorageCapacity requestedCapacity,
        LocalDateTime requestedAt) {
}
