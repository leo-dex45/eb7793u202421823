package com.coldchain.storage.platform.u202421823.eb7793u202421823.Storage.Domain.model.aggregates;

import com.coldchain.storage.platform.u202421823.eb7793u202421823.Shared.Domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202421823.eb7793u202421823.Shared.Domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202421823.eb7793u202421823.Storage.Domain.model.valueobjects.RoomStatus;
import lombok.Getter;

import java.util.Objects;
import java.util.regex.Pattern;

@Getter
public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {

    private static final Pattern ROOM_CODE_PATTERN = Pattern.compile("^EM-\\d{6}$");
    private final Long id;
    private final String roomCode;
    private final String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeSessionId;
    private final Long version;

    public ColdRoom(String roomCode, String locationCode, StorageCapacity availableCapacity) {
            this(null, roomCode, locationCode, availableCapacity, null, null);
    }
    private ColdRoom(Long id, String roomCode, String locationCode, StorageCapacity availableCapacity, Long activeSessionId, Long version) {

        if(roomCode == null || !ROOM_CODE_PATTERN.matcher(roomCode).matches()) {
            throw new IllegalArgumentException("Invalid room code format. Expected format: CC-XXXXXX");
        }
        if(locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("Location code cannot be blank.");
        }
        if(availableCapacity == null) {
            throw new IllegalArgumentException("Available capacity must be a non-negative value.");
        }

        this.id  = id;
        this.roomCode = roomCode;
        this.locationCode = locationCode;
        this.availableCapacity = availableCapacity;
        this.activeSessionId = activeSessionId;
        this.version = version;
    }

    public static ColdRoom reconstitute(
            Long id,
            String roomCode,
            String locationCode,
            StorageCapacity availableCapacity,
            Long activeSessionId,
            Long version
    ) {
        return new ColdRoom(id, roomCode, locationCode, availableCapacity, activeSessionId, version);
    }
    public RoomStatus getRoomStatus(){
        return availableCapacity.isPositive() && activeSessionId == null
                ? RoomStatus.AVAILABLE
                : RoomStatus.UNAVAILABLE;
    }

    public boolean isEligibleForBooking() { return getRoomStatus() == RoomStatus.AVAILABLE;}

    public boolean hasProcessedSession(Long sessionId){
        return sessionId != null && Objects.equals(activeSessionId, sessionId);

        public void reserveStorageCapacity(Long sessionId, StorageCapacity requestedCapacity) {
            if(sessionId == null || requestedCapacity == null || !requestedCapacity.isPositive()) {
                throw new IllegalArgumentException("Session ID and requested storage capacity must be valid.");
            }
            if(requestedCapacity == null || !requestedCapacity.isPositive()) {
                throw new IllegalArgumentException("Requested storage capacity must be a positive value.");
            }
            if(!isEligibleForBooking()) {
                throw new IllegalStateException("Cold room is not eligible for booking.");
            }
            if(availableCapacity.hasSameUnit(requestedCapacity)) {
                throw new IllegalStateException("Requested storage capacity exceeds available capacity.");
            }
            if(!availableCapacity.isAtLeast(requestedCapacity)) {
                throw new IllegalStateException("Requested storage capacity exceeds available capacity.");
            }
            this.availableCapacity = this.availableCapacity.subtract(requestedCapacity);
            this.activeSessionId = sessionId;
        }
    }

}
