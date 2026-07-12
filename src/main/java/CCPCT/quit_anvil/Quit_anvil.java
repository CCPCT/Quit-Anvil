package CCPCT.quit_anvil;

import CCPCT.quit_anvil.modConfig.ModConfig;
import net.fabricmc.api.ClientModInitializer;

public class Quit_anvil implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModConfig.load();
        
    }
}
