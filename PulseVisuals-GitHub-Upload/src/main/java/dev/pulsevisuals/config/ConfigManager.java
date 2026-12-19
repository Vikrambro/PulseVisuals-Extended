package dev.pulsevisuals.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public final class ConfigManager {
    private static final Gson GSON=new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE=FabricLoader.getInstance().getConfigDir().resolve("pulsevisuals.json");
    private static Data data=new Data();
    private ConfigManager(){}
    public static synchronized void load(){
        try { if(Files.exists(FILE)) try(Reader r=Files.newBufferedReader(FILE)){Data loaded=GSON.fromJson(r,Data.class);if(loaded!=null)data=loaded;} }
        catch(Exception e){System.err.println("[PulseVisuals] Config load failed: "+e.getMessage());}
    }
    public static synchronized void save(){
        try {Files.createDirectories(FILE.getParent());try(Writer w=Files.newBufferedWriter(FILE)){GSON.toJson(data,w);}}
        catch(Exception e){System.err.println("[PulseVisuals] Config save failed: "+e.getMessage());}
    }
    public static boolean enabled(String id){return data.modules.getOrDefault(id,false);}
    public static void setEnabled(String id,boolean v){data.modules.put(id,v);save();}
    public static Data data(){return data;}
    public static final class Data {
        public Map<String,Boolean> modules=new LinkedHashMap<>();
        public Map<String,Integer> colors=new LinkedHashMap<>();
        public Map<String,Float> values=new LinkedHashMap<>();
        public Map<String,Integer> keybinds=new LinkedHashMap<>();
    }
}
