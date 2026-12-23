package com.elmakers.mine.bukkit.utility.platform.base_v26_4;

import com.elmakers.mine.bukkit.api.magic.MageController;

public abstract class PlatformBase extends com.elmakers.mine.bukkit.utility.platform.base_v26_3.PlatformBase {

    public PlatformBase(MageController controller) {
        super(controller);
    }

    @Override
    protected com.elmakers.mine.bukkit.utility.platform.NBTUtils createNBTUtils() {
        return new NBTUtilsBase(this);
    }

    @Override
    protected com.elmakers.mine.bukkit.utility.platform.CompatibilityUtils createCompatibilityUtils() {
        return new CompatibilityUtilsBase(this);
    }
}
