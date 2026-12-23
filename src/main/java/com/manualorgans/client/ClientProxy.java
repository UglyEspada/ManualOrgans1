package com.manualorgans.client;
public class ClientProxy extends com.manualorgans.ManualOrgans.CommonProxy {public Object getClientGuiElement(int id,net.minecraft.entity.player.EntityPlayer p,net.minecraft.world.World w,int x,int y,int z){return new GuiOrgan(p,id);}}
