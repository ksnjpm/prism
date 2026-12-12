package dev.prism.mixin;

import dev.prism.PrismClient;
import dev.prism.screen.IntroScreen;
import dev.prism.screen.PrismMenuScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Minecraft.class)
public class MinecraftMixin {
	/** Swaps the vanilla title screen for our own, everywhere the game opens it. */
	@ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
	private Screen prism$replaceTitleScreen(Screen screen) {
		if (screen instanceof TitleScreen) {
			if (!PrismClient.introShown) {
				PrismClient.introShown = true;
				return new IntroScreen();
			}
			return new PrismMenuScreen();
		}
		return screen;
	}
}
