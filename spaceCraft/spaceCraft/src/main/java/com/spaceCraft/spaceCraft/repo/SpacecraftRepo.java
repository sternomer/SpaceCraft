package com.spaceCraft.spaceCraft.repo;

import com.spaceCraft.spaceCraft.domain.SpaceCraft;
import java.util.*;

public interface SpacecraftRepo {

    SpaceCraft save(SpaceCraft spacecraft);

    Optional<SpaceCraft> findById(String id);

    List<SpaceCraft> findAll();
}
