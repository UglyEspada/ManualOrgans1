package com.manualorgans.items;
import com.manualorgans.ManualOrgans;
import com.manualorgans.organs.OrganType;
import net.minecraft.item.*;import net.minecraft.creativetab.CreativeTabs;import net.minecraft.util.*;import net.minecraft.entity.player.EntityPlayer;import net.minecraft.world.World;import net.minecraftforge.event.RegistryEvent;import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.*;
@net.minecraftforge.fml.common.Mod.EventBusSubscriber(modid=ManualOrgans.MODID)
public class ModItems {
 public static final Map<OrganType,ItemOrgan> ORGANS=new EnumMap<>(OrganType.class); public static ItemChronograph CHRONOGRAPH; public static ItemScanner SCANNER;
 @SubscribeEvent public static void register(RegistryEvent.Register<Item> e){
  CHRONOGRAPH=new ItemChronograph();reg(e,CHRONOGRAPH,"chronograph"); SCANNER=new ItemScanner();reg(e,SCANNER,"scanner");
  for(OrganType t:OrganType.values()){ItemOrgan i=new ItemOrgan(t);ORGANS.put(t,i);reg(e,i,t.id);}
 }
 private static void reg(RegistryEvent.Register<Item> e,Item i,String id){i.setRegistryName(ManualOrgans.MODID,id).setTranslationKey(ManualOrgans.MODID+"."+id);e.getRegistry().register(i);}
 public static class ItemOrgan extends Item {public final OrganType type; public ItemOrgan(OrganType t){type=t;setMaxStackSize(1);setCreativeTab(CreativeTabs.MISC);}public ActionResult<ItemStack> onItemRightClick(World w,EntityPlayer p,EnumHand h){if(w.isRemote)p.openGui(ManualOrgans.INSTANCE,type.ordinal(),w,0,0,0);return new ActionResult<>(EnumActionResult.SUCCESS,p.getHeldItem(h));}}
 public static class ItemChronograph extends Item {public ItemChronograph(){setMaxStackSize(1);setCreativeTab(CreativeTabs.MISC);}public ActionResult<ItemStack> onItemRightClick(World w,EntityPlayer p,EnumHand h){if(w.isRemote)p.openGui(ManualOrgans.INSTANCE,100,w,0,0,0);return new ActionResult<>(EnumActionResult.SUCCESS,p.getHeldItem(h));}}
 public static class ItemScanner extends Item {public ItemScanner(){setMaxStackSize(1);setCreativeTab(CreativeTabs.MISC);}public ActionResult<ItemStack> onItemRightClick(World w,EntityPlayer p,EnumHand h){if(w.isRemote)p.openGui(ManualOrgans.INSTANCE,101,w,0,0,0);return new ActionResult<>(EnumActionResult.SUCCESS,p.getHeldItem(h));}}
}
