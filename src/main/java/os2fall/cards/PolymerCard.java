package os2fall.cards;

import eu.pb4.polymer.core.api.item.PolymerItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import xyz.nucleoid.packettweaker.PacketContext;

public class PolymerCard extends Item implements PolymerItem {
    private final Identifier modelId;

    public PolymerCard(Settings settings, String modelName) {
        super(settings); // Тепер це не впаде, бо settings містить ключ
        // Замініть "borukva-cards" на ваш реальний Mod ID
        this.modelId = Identifier.of("borukva-cards", "item/" + modelName);
    }

    @Override
    public Item getPolymerItem(ItemStack stack, PacketContext context) {
        return Items.PAPER;
    }

    @Override
    public Identifier getPolymerItemModel(ItemStack stack, PacketContext context) {
        return this.modelId;
    }
}