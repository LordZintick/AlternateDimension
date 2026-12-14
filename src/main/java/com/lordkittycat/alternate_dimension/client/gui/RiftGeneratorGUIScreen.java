package com.lordkittycat.alternate_dimension.client.gui;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import com.mojang.blaze3d.platform.InputConstants;

import com.lordkittycat.alternate_dimension.world.inventory.RiftGeneratorGUIMenu;
import com.lordkittycat.alternate_dimension.network.RiftGeneratorGUIButtonMessage;
import com.lordkittycat.alternate_dimension.init.AlternateDimensionModScreens;

public class RiftGeneratorGUIScreen extends AbstractContainerScreen<RiftGeneratorGUIMenu> implements AlternateDimensionModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_create_link;
	private Button button_openclose_rift;
	private static final Identifier BACKGROUND = Identifier.parse("alternate_dimension:textures/screens/rift_generator_gui.png");
	private static final Identifier IMAGE_0 = Identifier.parse("alternate_dimension:textures/screens/red_right_arrow.png");

	public RiftGeneratorGUIScreen(RiftGeneratorGUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text, 224, 166);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, this.leftPos + 71, this.topPos + 34, 0, 0, 16, 16, 16, 16);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = InputConstants.getKey(event).getValue();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
	}

	@Override
	public void init() {
		super.init();
		button_create_link = Button.builder(Component.translatable("gui.alternate_dimension.rift_generator_gui.button_create_link"), e -> {
			int x = RiftGeneratorGUIScreen.this.x;
			int y = RiftGeneratorGUIScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RiftGeneratorGUIButtonMessage(0, x, y, z));
				RiftGeneratorGUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 70, this.topPos + 56, 80, 20).build();
		this.addRenderableWidget(button_create_link);
		button_openclose_rift = Button.builder(Component.translatable("gui.alternate_dimension.rift_generator_gui.button_openclose_rift"), e -> {
			int x = RiftGeneratorGUIScreen.this.x;
			int y = RiftGeneratorGUIScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new RiftGeneratorGUIButtonMessage(1, x, y, z));
				RiftGeneratorGUIButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 116, this.topPos + 9, 100, 20).build();
		this.addRenderableWidget(button_openclose_rift);
	}
}