package dev.pulsevisuals.gui;

import dev.pulsevisuals.module.*;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.*;

public final class ClickGuiScreen extends Screen {
    private EditBox search;
    private ModuleCategory category=ModuleCategory.HITBOXES;
    private int scroll;
    public ClickGuiScreen(){super(Component.literal("PulseVisuals Extended"));}
    @Override protected void init(){
        int left=width/2-190, top=height/2-125;
        search=new EditBox(font,left+8,top+8,220,20,Component.literal("Search"));
        search.setHint(Component.literal("Search modules...")); addRenderableWidget(search);
        int x=left+8;
        for(ModuleCategory c:ModuleCategory.values()){
            final ModuleCategory chosen=c;
            addRenderableWidget(Button.builder(Component.literal(c.name()),b->{category=chosen;rebuildWidgets();})
                    .bounds(x,top+36,104,20).build());
            x+=108;
            if(x>left+370)break;
        }
        addModuleButtons(left,top);
        addRenderableWidget(Button.builder(Component.literal("Done"),b->onClose()).bounds(width/2+110,height/2+98,70,20).build());
    }
    private void addModuleButtons(int left,int top){
        String q=search==null?"":search.getValue().toLowerCase(Locale.ROOT);
        int y=top+66;
        for(VisualModule m:ModuleManager.byCategory(category)){
            if(!m.name().toLowerCase(Locale.ROOT).contains(q))continue;
            VisualModule current=m;
            addRenderableWidget(Button.builder(Component.literal((m.enabled()?"[ON] ":"[OFF] ")+m.name()),b->{
                ModuleManager.set(current.id(),!current.enabled());
                b.setMessage(Component.literal((current.enabled()?"[ON] ":"[OFF] ")+current.name()));
            }).bounds(left+8,y,210,20).build());
            y+=23;if(y>top+210)break;
        }
    }
    private void rebuildWidgets(){clearWidgets();init();}
    @Override public void render(GuiGraphics g,int mouseX,int mouseY,float delta){
        renderBackground(g,mouseX,mouseY,delta);
        int l=width/2-190,t=height/2-125;
        g.fill(l,t,l+380,t+250,0xE91A1D29);
        g.drawString(font,"PULSEVISUALS EXTENDED",l+8,t-14,0xFF75DFFF,false);
        g.drawString(font,"F7  |  Client visual settings",l+240,t+12,0xFFB8C5D8,false);
        g.drawString(font,"Category: "+category.name(),l+235,t+68,0xFFFFFFFF,false);
        super.render(g,mouseX,mouseY,delta);
    }
    @Override public boolean isPauseScreen(){return false;}
}
