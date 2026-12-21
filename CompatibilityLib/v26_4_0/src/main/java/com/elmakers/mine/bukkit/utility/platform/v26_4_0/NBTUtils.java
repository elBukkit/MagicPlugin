package com.elmakers.mine.bukkit.utility.platform.v26_4_0;

import org.bukkit.craftbukkit.entity.CraftEntityType;
import org.bukkit.inventory.ItemStack;

import com.elmakers.mine.bukkit.utility.platform.Platform;
import com.elmakers.mine.bukkit.utility.platform.base_v26_1.NBTUtilsBase;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.component.TypedEntityData;

public class NBTUtils extends NBTUtilsBase {
    protected NBTUtils(final Platform platform) {
        super(platform);
    }

    @Override
    public org.bukkit.entity.EntityType getSpawnEggEntityType(ItemStack spawnEgg) {
        Object handle = platform.getItemUtils().getHandle(spawnEgg);
        if (handle == null) return null;
        net.minecraft.world.item.ItemStack itemStack = (net.minecraft.world.item.ItemStack)handle;
        TypedEntityData<EntityType<?>> typedEntityData = itemStack.get(DataComponents.ENTITY_DATA);
        return typedEntityData == null ? null : CraftEntityType.minecraftToBukkit(typedEntityData.type());
    }
}
