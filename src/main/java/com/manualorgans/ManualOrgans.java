package com.manualorgans;
import com.manualorgans.commands.OrganCommand;import com.manualorgans.data.OrganData;import com.manualorgans.systems.OrganSystem;import net.minecraftforge.common.MinecraftForge;import net.minecraftforge.fml.common.Mod;import net.minecraftforge.fml.common.SidedProxy;import net.minecraftforge.fml.common.event.*;import net.minecraftforge.fml.common.network.NetworkRegistry;import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
@Mod(modid=ManualOrgans.MODID,name="Manual Organs",version=ManualOrgans.VERSION,acceptedMinecraftVersions="[1.12.2]")
public class ManualOrgans {
 public static final String MODID="manualorgans",VERSION="1.0.0"; public static final SimpleNetworkWrapper NETWORK=NetworkRegistry.INSTANCE.newSimpleChannel(MODID); @Mod.Instance public static ManualOrgans INSTANCE;
 @SidedProxy(clientSide="com.manualorgans.client.ClientProxy",serverSide="com.manualorgans.ManualOrgans$CommonProxy") public static CommonProxy PROXY;
 @Mod.EventHandler public void preInit(FMLPreInitializationEvent e){MinecraftForge.EVENT_BUS.register(new OrganSystem());MinecraftForge.EVENT_BUS.register(new OrganData.Events());NetworkRegistry.INSTANCE.registerGuiHandler(this,PROXY);}
 @Mod.EventHandler public void serverStarting(FMLServerStartingEvent e){e.registerServerCommand(new OrganCommand());}
 public static class CommonProxy implements NetworkRegistry.IGuiHandler {public Object getServerGuiElement(int id,net.minecraft.entity.player.EntityPlayer p,net.minecraft.world.World w,int x,int y,int z){return null;}public Object getClientGuiElement(int id,net.minecraft.entity.player.EntityPlayer p,net.minecraft.world.World w,int x,int y,int z){return null;}}
}
