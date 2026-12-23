package com.elmakers.mine.bukkit.utility.platform.base_v26_4;

import java.util.logging.Level;

import org.bukkit.craftbukkit.entity.CraftEntity;
import org.bukkit.entity.Entity;

import com.elmakers.mine.bukkit.utility.platform.Platform;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.ValueInput;

public class CompatibilityUtilsBase extends com.elmakers.mine.bukkit.utility.platform.base_v26_3.CompatibilityUtilsBase {

    protected CompatibilityUtilsBase(Platform platform) {
        super(platform);
    }

    @Override
    public boolean setEntityData(Entity entity, Object tag) {
        if (entity == null) return false;
        try {
            net.minecraft.world.entity.Entity nms = ((CraftEntity) entity).getHandle();
            ValueInput valueInput = TagValueInput.create(ProblemReporter.DISCARDING, nms.level().registryAccess(), (CompoundTag)tag);
            nms.load(valueInput);
        } catch (Exception ex) {
            platform.getLogger().log(Level.WARNING, "Could not load entity data for: " + entity.getType());
            return false;
        }
        return true;
    }
}
