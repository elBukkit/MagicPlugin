package com.elmakers.mine.bukkit.utility.platform.v26_4_0;

import com.elmakers.mine.bukkit.api.magic.MageController;
import com.elmakers.mine.bukkit.utility.platform.NBTUtils;
import com.elmakers.mine.bukkit.utility.platform.base_v26_3.PlatformBase;

public class Platform extends PlatformBase {
    public Platform(MageController controller) {
        super(controller);
    }

    @Override
    protected NBTUtils createNBTUtils() {
        return new com.elmakers.mine.bukkit.utility.platform.v26_4_0.NBTUtils(this);
    }
}
