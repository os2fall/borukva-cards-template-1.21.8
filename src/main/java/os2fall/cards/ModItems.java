package os2fall.cards; // Перевірте ваш package!

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class ModItems {

    public static final List<Item> CARDS = new ArrayList<>();

    public static void registerAll() {
        String[] suits = {"hearts", "diamonds", "clubs", "spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "jack", "queen", "king", "ace"};

        // 1. Реєстрація 52 карт
        for (String suit : suits) {
            for (String rank : ranks) {
                String name = "card_" + rank + "_" + suit;
                registerCard(name);
            }
        }

        // 2. Реєстрація Джокерів
        registerCard("card_joker_red");
        registerCard("card_joker_black");
    }

    private static void registerCard(String name) {
        // 1. Створюємо Ідентифікатор (ID)
        // Замініть "borukvacards" на ваш MOD_ID (з Borukvacards.MOD_ID)
        Identifier id = Identifier.of("borukva-cards", name);

        // 2. Створюємо Реєстраційний Ключ (RegistryKey) - це вимога 1.21.2+
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);

        // 3. Створюємо налаштування і ВСТАНОВЛЮЄМО КЛЮЧ
        Item.Settings settings = new Item.Settings()
                .registryKey(key)
                .maxCount(64); // Тут можна додати інші налаштування

        // 4. Створюємо карту, передаючи їй "правильні" налаштування
        PolymerCard card = new PolymerCard(settings, name);

        // 5. Реєструємо
        Registry.register(Registries.ITEM, key, card);

        // Додаємо в список
        CARDS.add(card);
    }
}