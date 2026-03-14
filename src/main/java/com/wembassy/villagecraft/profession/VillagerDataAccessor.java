package com.wembassy.villagecraft.profession;

import net.minecraft.entity.passive.VillagerEntity;

/**
 * Mixin accessor interface to inject profession data into VillagerEntity.
 */
public interface VillagerDataAccessor {
    VillagerProfessionData villagecraft_getProfessionData();
    void villagecraft_setProfessionData(VillagerProfessionData data);
}
