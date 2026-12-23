package com.sah.noflamesmoke.ui;

import com.sah.noflamesmoke.config.NFSConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.network.chat.Component;


import java.util.List;

public class NFSListWidget extends ContainerObjectSelectionList<NFSListWidget.Entry> {

    public NFSListWidget(
            Minecraft minecraft,
            int width,
            int height,
            int y,
            int itemHeight
    ) {
        super(minecraft, width, height, y, itemHeight);
    }

    public void addEntry(EntryData data) {this.addEntry(new Entry(data), 24);
    }

    @Override
    public int getRowWidth() {
        return Math.min(500, this.getWidth() - 16);
    }

    @Override
    protected int scrollBarX() {
        return this.getX() + Math.min(this.getWidth() / 2 + 190, this.getWidth() - 8);
    }

    public static class EntryData {

        public final String key;
        public final Component label;

        public final NFSConfig.Toggle toggle;

        public EntryData(
                String key,
                NFSConfig.Toggle toggle
        ) {
            this.key = key;
            this.label = Component.translatable("nfs.block." + key);
            this.toggle = toggle;
        }
    }

    public static class Entry extends ContainerObjectSelectionList.Entry<Entry> {

        private final EntryData data;
        private final net.minecraft.client.gui.components.Button flameButton;
        private final net.minecraft.client.gui.components.Button smokeButton;

        public Entry(EntryData data) {

            this.data = data;

            this.flameButton =
                    net.minecraft.client.gui.components.Button.builder(
                            NFSConfigScreen.toggleLabel("nfs.toggle.flame", data.toggle.flame),
                            b -> {

                                data.toggle.flame = !data.toggle.flame;

                                b.setMessage(
                                        NFSConfigScreen.toggleLabel("nfs.toggle.flame", data.toggle.flame)
                                );
                            }
                    ).bounds(0, 0, 90, 20).build();

            this.smokeButton =
                    net.minecraft.client.gui.components.Button.builder(
                            NFSConfigScreen.toggleLabel("nfs.toggle.smoke", data.toggle.smoke),
                            b -> {

                                data.toggle.smoke = !data.toggle.smoke;

                                b.setMessage(
                                        NFSConfigScreen.toggleLabel("nfs.toggle.smoke", data.toggle.smoke)
                                );
                            }
                    ).bounds(0, 0, 90, 20).build();
        }

        @Override
        public void extractContent(GuiGraphicsExtractor graphics, boolean hovered) {

            int panelCenter = this.getX() + this.getWidth() / 2;
            int labelColumn = Math.max(this.getContentX(), panelCenter - 180);
            int flameColumn = Math.min(panelCenter + 1, this.getX() + this.getWidth() - 181);
            int smokeColumn = flameColumn + 91;

            Font font = Minecraft.getInstance().font;
            int labelWidth = flameColumn - labelColumn - 6;
            Component label = data.label;
            if (font.width(label) > labelWidth) {
                String shortened = font.plainSubstrByWidth(label.getString(), labelWidth - font.width("…"));
                label = Component.literal(shortened + "…");
            }

            graphics.text(
                    font,
                    label.getVisualOrderText(),
                    labelColumn,
                    this.getContentY() + 6,
                    0xFFFFFFFF,
                    true
            );


            this.flameButton.setPosition(
                    flameColumn,
                    this.getContentY()
            );

            this.smokeButton.setPosition(
                    smokeColumn,
                    this.getContentY()
            );

            this.flameButton.extractRenderState(graphics);
            this.smokeButton.extractRenderState(graphics);
        }

        public List<? extends NarratableEntry> narratables() {
            return java.util.List.of(
                    this.flameButton,
                    this.smokeButton
            );
        }
        @Override
        public java.util.List<? extends net.minecraft.client.gui.components.events.GuiEventListener> children() {
            return java.util.List.of(
                    this.flameButton,
                    this.smokeButton
            );
        }
    }

}