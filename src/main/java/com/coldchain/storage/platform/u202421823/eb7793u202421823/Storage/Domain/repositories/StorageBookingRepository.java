package com.coldchain.storage.platform.u202421823.eb7793u202421823.Storage.Domain.repositories;

import com.coldchain.storage.platform.u202421823.eb7793u202421823.Storage.Domain.model.aggregates.StorageBooking;

import java.util.List;
import java.util.Optional;

public interface StorageBookingRepository {
    Optional<StorageBooking> findById(Long id);
    List<StorageBooking> findAll();
    StorageBooking save(StorageBooking storageBooking);
    long count();
}
