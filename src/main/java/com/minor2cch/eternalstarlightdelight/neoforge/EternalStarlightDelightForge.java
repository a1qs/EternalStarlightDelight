package com.minor2cch.eternalstarlightdelight.neoforge;

import com.minor2cch.eternalstarlightdelight.EternalStarlightDelight;
import com.minor2cch.eternalstarlightdelight.neoforge.platform.ForgePlatform;
import com.minor2cch.eternalstarlightdelight.neoforge.registry.ESDBlockEntityTypesNeoForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;


@Mod(EternalStarlightDelight.MOD_ID)
public final class EternalStarlightDelightForge {
    public EternalStarlightDelightForge(IEventBus modEventBus) {
        modEventBus.addListener(ForgePlatform::init);
        // Run our common setup.
        EternalStarlightDelight.init();
        ESDBlockEntityTypesNeoForge.init();
        ForgePlatform.registryInit(modEventBus);
    }
}
