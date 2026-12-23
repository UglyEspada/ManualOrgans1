package com.manualorgans.data;
import com.manualorgans.organs.OrganType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.capabilities.*;
import net.minecraft.util.ResourceLocation;
import java.util.*;

public class OrganData implements ICapabilitySerializable<NBTTagCompound> {
 public static final ResourceLocation KEY=new ResourceLocation("manualorgans","organ_data");
 private final EnumMap<OrganType,Float> stability=new EnumMap<>(OrganType.class);
 private final Set<OrganType> active=EnumSet.noneOf(OrganType.class);
 private long nextTick=12000L; private boolean running=true; private int difficulty=1; private float oxygen=100, toxins=0;
 public OrganData(){for(OrganType t:OrganType.values())stability.put(t,100f);}
 public Set<OrganType> getActive(){return active;} public float getStability(OrganType t){return stability.get(t);} public void setStability(OrganType t,float v){stability.put(t,Math.max(0,Math.min(100,v)));}
 public long getNextTick(){return nextTick;} public void setNextTick(long t){nextTick=t;} public boolean isRunning(){return running;} public void setRunning(boolean b){running=b;} public int getDifficulty(){return difficulty;} public void setDifficulty(int d){difficulty=Math.max(0,Math.min(3,d));}
 public float getOxygen(){return oxygen;} public float getToxins(){return toxins;} public void setOxygen(float v){oxygen=Math.max(0,Math.min(100,v));} public void setToxins(float v){toxins=Math.max(0,Math.min(100,v));}
 public void activate(OrganType t){active.add(t);setStability(t,100);}
 public void copyFrom(OrganData o){active.clear();active.addAll(o.active);stability.putAll(o.stability);nextTick=o.nextTick;running=o.running;difficulty=o.difficulty;oxygen=o.oxygen;toxins=o.toxins;}
 public NBTTagCompound serializeNBT(){NBTTagCompound n=new NBTTagCompound(); n.setLong("next",nextTick);n.setBoolean("running",running);n.setInteger("difficulty",difficulty);n.setFloat("oxygen",oxygen);n.setFloat("toxins",toxins);for(OrganType t:OrganType.values()){n.setFloat("s_"+t.id,getStability(t));n.setBoolean("a_"+t.id,active.contains(t));}return n;}
 public void deserializeNBT(NBTTagCompound n){nextTick=n.getLong("next");running=n.getBoolean("running");difficulty=n.getInteger("difficulty");oxygen=n.getFloat("oxygen");toxins=n.getFloat("toxins");for(OrganType t:OrganType.values()){setStability(t,n.getFloat("s_"+t.id));if(n.getBoolean("a_"+t.id))active.add(t);}}
 public boolean hasCapability(Capability<?> c, net.minecraft.util.EnumFacing f){return c==CAP;} public <T>T getCapability(Capability<T> c,net.minecraft.util.EnumFacing f){return c==CAP?CAP.cast(this):null;}
 public static final Capability<OrganData> CAP=CapabilityManager.INSTANCE.register(OrganData.class,new Capability.IStorage<OrganData>(){public NBTTagCompound writeNBT(Capability<OrganData> c,OrganData i,net.minecraft.util.EnumFacing f){return i.serializeNBT();}public void readNBT(Capability<OrganData> c,OrganData i,net.minecraft.util.EnumFacing f,NBTTagCompound n){i.deserializeNBT(n);}},OrganData::new);
 public static OrganData get(EntityPlayer p){return p.getCapability(CAP,null);}
 public static class Provider implements ICapabilityProvider,ICapabilitySerializable<NBTTagCompound>{final OrganData d=new OrganData();public boolean hasCapability(Capability<?> c,net.minecraft.util.EnumFacing f){return c==CAP;}public <T>T getCapability(Capability<T> c,net.minecraft.util.EnumFacing f){return c==CAP?CAP.cast(d):null;}public NBTTagCompound serializeNBT(){return d.serializeNBT();}public void deserializeNBT(NBTTagCompound n){d.deserializeNBT(n);}}
 public static class Events { @SubscribeEvent public void attach(AttachCapabilitiesEvent<Entity> e){if(e.getObject() instanceof EntityPlayer)e.addCapability(KEY,new Provider());} @SubscribeEvent public void clone(PlayerEvent.Clone e){OrganData n=get(e.getEntity()),o=get(e.getOriginal());if(n!=null&&o!=null)n.copyFrom(o);} }
}
