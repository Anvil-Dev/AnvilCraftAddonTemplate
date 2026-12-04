package dev.anvilcraft.addon.template.init

import dev.anvilcraft.addon.template.AnvilCraftAddonTemplate
import dev.dubhe.anvilcraft.init.item.ModItemGroups
import net.minecraft.core.registries.Registries
import net.minecraft.world.item.CreativeModeTab
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.DeferredHolder
import net.neoforged.neoforge.registries.DeferredRegister
import java.util.function.Supplier

class AddonItemGroups {
    companion object {
        val DEFERRED_REGISTER: DeferredRegister<CreativeModeTab> = DeferredRegister.create(
            Registries.CREATIVE_MODE_TAB,
            AnvilCraftAddonTemplate.MOD_ID
        )

        val ADDON_ITEMS: DeferredHolder<CreativeModeTab, CreativeModeTab> =
            DEFERRED_REGISTER.register(
                "addon_items",
                Supplier {
                    CreativeModeTab.builder()
                        .icon { AddonItems.EXAMPLE_ITEM.asStack() }
                        .displayItems { _, _ -> }
                        .title(
                            AnvilCraftAddonTemplate.REGISTRUM.addLang(
                                "itemGroup",
                                AnvilCraftAddonTemplate.of("addon_items"),
                                "AnvilCraft: Addon Template"
                            )
                        )
                        .withTabsBefore(ModItemGroups.ANVILCRAFT_BUILDING_BLOCKS.id)
                        .build()
                }
            )

        fun register(modEventBus: IEventBus) {
            DEFERRED_REGISTER.register(modEventBus)
        }
    }
}
