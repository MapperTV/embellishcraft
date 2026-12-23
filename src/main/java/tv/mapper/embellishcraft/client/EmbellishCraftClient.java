package tv.mapper.embellishcraft.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.NoopRenderer;
import tv.mapper.embellishcraft.furniture.entity.InitFurnitureEntities;
import tv.mapper.embellishcraft.furniture.menu.CrateMenu;

public class EmbellishCraftClient implements ClientModInitializer
{
    @Override
    public void onInitializeClient()
    {
        EntityRenderers.register(InitFurnitureEntities.SIT_ENTITY, NoopRenderer::new);
        MenuScreens.register(CrateMenu.TYPE, CrateScreen::new);
    }
}
