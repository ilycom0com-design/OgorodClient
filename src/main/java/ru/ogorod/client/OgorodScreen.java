package ru.ogorod.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.text.StringTextComponent;

public class OgorodScreen extends Screen {
    public OgorodScreen() { super(new StringTextComponent("OGOROD CLIENT")); }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = this.height / 2 - 82;
        addButton(new Button(cx - 100, y, 200, 20, snowLabel(),
                b -> { ClientConfig.snow = !ClientConfig.snow; b.setMessage(snowLabel()); ClientConfig.save(); }));
        y += 25;
        addButton(new Button(cx - 100, y, 200, 20, playersLabel(),
                b -> { ClientConfig.espPlayers = !ClientConfig.espPlayers; b.setMessage(playersLabel()); ClientConfig.save(); }));
        y += 25;
        addButton(new Button(cx - 100, y, 200, 20, mobsLabel(),
                b -> { ClientConfig.espMobs = !ClientConfig.espMobs; b.setMessage(mobsLabel()); ClientConfig.save(); }));
        y += 25;
        addButton(new Button(cx - 100, y, 200, 20, hudLabel(),
                b -> { ClientConfig.hud = !ClientConfig.hud; b.setMessage(hudLabel()); ClientConfig.save(); }));
        y += 25;
        addButton(new Button(cx - 100, y, 200, 20, handLabel(),
                b -> { ClientConfig.handOffset += 0.05F; if (ClientConfig.handOffset > 0.25F) ClientConfig.handOffset = -0.25F; b.setMessage(handLabel()); ClientConfig.save(); }));
        y += 25;
        addButton(new Button(cx - 100, y, 200, 20,
                new StringTextComponent("Закрыть"),
                b -> { ClientConfig.save(); this.minecraft.setScreen(null); }));
    }

    private StringTextComponent snowLabel() { return label("Снег", ClientConfig.snow); }
    private StringTextComponent playersLabel() { return label("ESP игроков", ClientConfig.espPlayers); }
    private StringTextComponent mobsLabel() { return label("ESP мобов", ClientConfig.espMobs); }
    private StringTextComponent hudLabel() { return label("HUD", ClientConfig.hud); }
    private StringTextComponent handLabel() {
        return new StringTextComponent("Положение руки: " + String.format("%.2f", ClientConfig.handOffset));
    }
    private StringTextComponent label(String name, boolean enabled) {
        return new StringTextComponent(name + ": " + (enabled ? "§aВКЛ" : "§cВЫКЛ"));
    }

    @Override
    public void render(net.minecraft.client.gui.MatrixStack stack, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(stack);
        drawCenteredString(stack, this.font, "§aOGOROD CLIENT", this.width / 2, this.height / 2 - 112, 0xFFFFFF);
        super.render(stack, mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean isPauseScreen() { return false; }

    @Override
    public void onClose() {
        ClientConfig.save();
        super.onClose();
    }
}
