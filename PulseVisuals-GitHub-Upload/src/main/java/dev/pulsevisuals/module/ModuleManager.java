package dev.pulsevisuals.module;

import dev.pulsevisuals.config.ConfigManager;
import java.util.*;

public final class ModuleManager {
    private static final Map<String, VisualModule> MODULES = new LinkedHashMap<>();
    private ModuleManager() {}
    public static void add(String id,String name,ModuleCategory category){
        MODULES.put(id,new VisualModule(id,name,category,ConfigManager.enabled(id)));
    }
    public static void registerDefaults() {
        add("hitboxes","Entity Hitboxes",ModuleCategory.HITBOXES);
        add("hitboxes_players","Players",ModuleCategory.HITBOXES);
        add("hitboxes_mobs","Mobs",ModuleCategory.HITBOXES);
        add("hitboxes_items","Dropped Items",ModuleCategory.HITBOXES);
        add("hitboxes_projectiles","Projectiles",ModuleCategory.HITBOXES);
        add("hitboxes_look","Look Direction",ModuleCategory.HITBOXES);
        add("target_hud","Target HUD",ModuleCategory.HUD);
        add("coordinates","Coordinates",ModuleCategory.HUD);
        add("fps","FPS Counter",ModuleCategory.HUD);
        add("keystrokes","Keystrokes",ModuleCategory.HUD);
        add("watermark","Watermark",ModuleCategory.HUD);
        add("hit_particles","Hit Particles",ModuleCategory.PARTICLES);
        add("ambient_particles","Ambient Particles",ModuleCategory.PARTICLES);
        add("trails","Trails",ModuleCategory.PARTICLES);
        add("world_tint","World Tint",ModuleCategory.WORLD);
        add("fullbright","Fullbright",ModuleCategory.WORLD);
        add("block_esp","Block Highlight",ModuleCategory.WORLD);
        add("chest_esp","Chest Highlight",ModuleCategory.WORLD);
        add("item_esp","Item Highlight",ModuleCategory.WORLD);
        add("friend_marks","Friend Marks",ModuleCategory.COSMETICS);
        add("target_info","Target Info",ModuleCategory.INFO);
        add("biome_info","Biome Info",ModuleCategory.INFO);
    }
    public static Collection<VisualModule> all(){return Collections.unmodifiableCollection(MODULES.values());}
    public static List<VisualModule> byCategory(ModuleCategory c){return MODULES.values().stream().filter(m->m.category()==c).toList();}
    public static VisualModule get(String id){return MODULES.get(id);}
    public static void set(String id,boolean enabled){VisualModule m=get(id);if(m!=null){m.setEnabled(enabled);ConfigManager.setEnabled(id,enabled);}}
}
