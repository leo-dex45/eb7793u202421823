package com.coldchain.storage.platform.u202421823.eb7793u202421823.Storage.Domain.model.aggregates;

import com.coldchain.storage.platform.u202421823.eb7793u202421823.Shared.Domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202421823.eb7793u202421823.Shared.Domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202421823.eb7793u202421823.Storage.Domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u202421823.eb7793u202421823.Storage.Domain.model.valueobjects.BookingStatus;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;

public class StorageBooking {
    public static final ZoneId DEFAULT_ZONE_ID = ZoneId.of("UTC");
    private static final Pattern CUSTOMER_CODE_PATTERN = Pattern.compile("^[A-Z0-9]{5,10}$");
    private final Long id;
    private final Long roomId;
    private final String customerCode;
    private final StorageCapacity requestedCapacity;
    private final BookingStatus bookingStatus;
    private final LocalDateTime requestedAt;

    public StorageBooking(Long roomId, String customerCode, StorageCapacity requestedCapacity, LocalDateTime requestedAt) {
        if(roomId == null || roomId <=0){
            throw new IllegalArgumentException("Room ID must be a positive value.");
        }
        if(customerCode == null || !CUSTOMER_CODE_PATTERN.matcher(customerCode).matches()){
            throw new IllegalArgumentException("Customer code must be alphanumeric and between 5 to 10 characters.");
        }
        if(requestedCapacity == null || !requestedCapacity.isPositive()){
            throw new IllegalArgumentException("Requested capacity must be a positive value.");
        }
        if(requestedAt == null || requestedAt.isAfter(LocalDateTime.now(DEFAULT_ZONE_ID))){
            throw new IllegalArgumentException("Requested time must be in the past or present.");
        }
        this.id = null;
        this.roomId = roomId;
        this.customerCode = customerCode;
        this.requestedCapacity = requestedCapacity;
        this.bookingStatus = BookingStatus.PENDING;
        this.requestedAt = requestedAt;
    }

    private StorageBooking(Long id, Long roomId, String customerCode, StorageCapacity requestedCapacity, BookingStatus bookingStatus, LocalDateTime requestedAt) {
        this.id = id;
        this.roomId = roomId;
        this.customerCode = customerCode;
        this.requestedCapacity = requestedCapacity;
        this.bookingStatus = bookingStatus;
        this.requestedAt = requestedAt;
    }

    public static StorageBooking reconstitute(Long id, Long roomId, String customerCode, StorageCapacity requestedCapacity, BookingStatus bookingStatus, LocalDateTime requestedAt) {
        return new StorageBooking(id, roomId, customerCode, requestedCapacity, bookingStatus, requestedAt);
    }

    public void onCreated(){
        if(this.id == null){
            throw new IllegalStateException("Booking ID must be set before calling onCreated.");
        }
        registerDomainEvent(new StorageBookingCreatedEvent(this.id, this.roomId, this.customerCode, this.requestedCapacity, this.requestedAt));
    }


}
