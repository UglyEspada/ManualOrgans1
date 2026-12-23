package com.manualorgans.client;
import com.manualorgans.data.OrganData;import com.manualorgans.organs.OrganType;import net.minecraft.client.gui.*;import net.minecraft.client.Minecraft;import net.minecraft.client.renderer.GlStateManager;import net.minecraft.util.ResourceLocation;import java.io.IOException;
public class GuiOrgan extends GuiScreen {
 private final net.minecraft.entity.player.EntityPlayer player; private final int id; private OrganType type; private long opened;
 public GuiOrgan(net.minecraft.entity.player.EntityPlayer p,int i){player=p;id=i;type=i<OrganType.values().length?OrganType.values()[i]:null;}
 public void initGui(){opened=System.currentTimeMillis();buttonList.clear();buttonList.add(new GuiButton(1,width/2-60,height/2+70,120,20,"Закрыть"));}
 public void drawScreen(int mx,int my,float partial){drawDefaultBackground();GlStateManager.pushMatrix();GlStateManager.translate(width/2,height/2-30,0);GlStateManager.scale(2.2,2.2,1);drawRect(-35,-35,35,35,0x55203040);if(type!=null){int c=type==OrganType.HEART?0xffcc3344:0xff4aa8cc;drawRect(-24,-24,24,24,c);drawString(fontRenderer,type.ru,-45,45,0xffffffff);}GlStateManager.popMatrix();String title=type==null?"Сканер организма":type.ru+" — ручное управление";drawCenteredString(fontRenderer,title,width/2,20,0xff55ddff);if(type!=null){OrganData d=OrganData.get(player);float st=d==null?100:d.getStability(type);drawCenteredString(fontRenderer,String.format("Стабильность %.1f%%",st),width/2,45,st<20?0xffff3333:0xff66ff99);drawCenteredString(fontRenderer,"Нажимайте кнопку в ритм для восстановления",width/2,65,0xffcccccc);}super.drawScreen(mx,my,partial);}
 protected void actionPerformed(GuiButton b)throws IOException{if(b.id==1)mc.displayGuiScreen(null);}
 protected void mouseClicked(int x,int y,int btn)throws IOException{super.mouseClicked(x,y,btn);if(type!=null&&btn==0){OrganData d=OrganData.get(player);if(d!=null){d.setStability(type,d.getStability(type)+3);if(type==OrganType.LUNGS)d.setOxygen(100);}}}
 public boolean doesGuiPauseGame(){return false;}
}
