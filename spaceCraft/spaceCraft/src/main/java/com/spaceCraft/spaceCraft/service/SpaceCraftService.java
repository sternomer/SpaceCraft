package com.spaceCraft.spaceCraft.service;

import com.spaceCraft.spaceCraft.domain.SpaceCraft;
import java.util.*;

public interface SpaceCraftService {

    SpaceCraft createSpacecraft(String id, String name);

    Optional<SpaceCraft> getById(String id);

    List<SpaceCraft> getAll();
}
