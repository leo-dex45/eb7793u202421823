package com.coldchain.storage.platform.u202421823.eb7793u202421823.Storage.Domain.repositories;

import com.coldchain.storage.platform.u202421823.eb7793u202421823.Storage.Domain.model.aggregates.ColdRoom;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface ColdRoomRepository {
    ColdRoom save(ColdRoom coldRoom);
    Optional<ColdRoom> findById(Long id);
}
