import greenfoot.*;  
public class NPC2 extends Actor
{
   boolean talked =false;
   int textTimer = 0;
    public NPC2()
   {
      getImage().scale(70, 70);
      //Größe des bildes anpassen
   }
   
   public void act()
   {
      //Startet den Dialog, soblad der Spielr den npc anfasst
      if(isTouching(player2.class))
      {
         talked = true;
      }
      //Zeigt das Gespräch nacheinander an
      if(talked == true)
      {
         textTimer++; 
         
         if(textTimer > 0)
         {
            getWorld().showText("Yo", 794, 527);
         }
         //Entfert den vorherigen Text
         if(textTimer > 200)
         {
            getWorld().showText("", 794, 527);
         }
         
         if(textTimer > 200)
         {
            getWorld().showText("You see", 790, 497);
         }
         
         if(textTimer > 500)
         {
            getWorld().showText("", 790, 497);
         }
         
         if(textTimer > 200)
         {
            getWorld().showText("that sword?", 790, 527);
         }
         
         if(textTimer > 500)
         {
            getWorld().showText("", 790, 527);
         }
         
         if(textTimer > 500 )
         {
            getWorld().showText("Go pick it up!", 795, 527);
         }
         
         if(textTimer > 800 )
         {
            getWorld().showText("", 795, 527);
         }
         
         if(textTimer > 800)
         {
            getWorld().showText("You'll be able", 790, 467);
         }
         
         if(textTimer > 1200)
         {
            getWorld().showText("", 790, 467);
         }
         
         if(textTimer > 800)
         {
            getWorld().showText("to kill those", 790, 497);
         }
         
         if(textTimer > 1200)
         {
            getWorld().showText("", 790, 497);
         }
         
         if(textTimer > 800)
         {
            getWorld().showText("Monsters!", 790, 527);
         }
         
         if(textTimer > 1200)
         {
            getWorld().showText("", 790, 527);
         }
      }  
   }  
}
