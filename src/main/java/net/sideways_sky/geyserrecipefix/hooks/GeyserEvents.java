package net.sideways_sky.geyserrecipefix.hooks;

import net.sideways_sky.geyserrecipefix.Geyser_Recipe_Fix;
import org.geysermc.event.subscribe.Subscribe;
import org.geysermc.geyser.api.event.EventBus;
import org.geysermc.geyser.api.event.EventRegistrar;
import org.geysermc.geyser.api.event.lifecycle.GeyserDefineCustomItemsEvent;
import org.geysermc.geyser.api.event.lifecycle.GeyserDefineResourcePacksEvent;
import org.geysermc.geyser.api.item.custom.CustomItemData;
import org.geysermc.geyser.api.item.custom.CustomItemOptions;

import org.geysermc.geyser.api.pack.PackCodec;
import org.geysermc.geyser.api.pack.ResourcePack;

import java.io.File;

public class GeyserEvents implements EventRegistrar {
    public GeyserEvents(GeyserHook hook){
        EventBus<EventRegistrar> bus = hook.api.eventBus();
        bus.register(this, this);
        bus.subscribe(this, GeyserDefineResourcePacksEvent.class, this::onGeyserDefineResourcePacks);
        bus.subscribe(this, GeyserDefineCustomItemsEvent.class, this::onGeyserDefineCustomItems);
    }
    @Subscribe
    public void onGeyserDefineCustomItems(GeyserDefineCustomItemsEvent e){
        e.register("minecraft:structure_void", CustomItemData.builder().customItemOptions(
                CustomItemOptions.builder().customModelData(593721).build()
        ).name("empty").displayName(" ").build());
    }
    @Subscribe
    public void onGeyserDefineResourcePacks(GeyserDefineResourcePacksEvent e){
        File rp = new File(Geyser_Recipe_Fix.instance.getDataFolder(), "GeyserRecipeFix-Pack.mcpack");
        if(!rp.exists()){
            Geyser_Recipe_Fix.instance.saveResource("GeyserRecipeFix-Pack.mcpack", true);
        }
        e.register(ResourcePack.create(PackCodec.path(rp.toPath())));
    }
}
