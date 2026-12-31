package com.example.bloodmace;

import net.fabricmc.api.ModInitializer;

public class BloodmaceMod implements ModInitializer {
    public static final String MOD_ID = "bloodmace";

    @Override
    public void onInitialize() {
        ModItems.init();
    }
}
