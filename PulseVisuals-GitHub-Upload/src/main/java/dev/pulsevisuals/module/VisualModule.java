package dev.pulsevisuals.module;

public class VisualModule {
    private final String id, name;
    private final ModuleCategory category;
    private boolean enabled;
    public VisualModule(String id, String name, ModuleCategory category, boolean enabled) {
        this.id=id; this.name=name; this.category=category; this.enabled=enabled;
    }
    public String id(){return id;} public String name(){return name;}
    public ModuleCategory category(){return category;} public boolean enabled(){return enabled;}
    public void setEnabled(boolean value){enabled=value;}
}
