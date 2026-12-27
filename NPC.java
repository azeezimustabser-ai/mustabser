import greenfoot.*;  
public class NPC extends Actor
{
   boolean talked =false;
   int textTimer = 0;
   public NPC()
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
            getWorld().showText("Hello there", 163, 525);
         }
      
         if(textTimer > 180)
         {
            getWorld().showText("Want a tip?", 163, 525);
         }
         
         if(textTimer > 400)
         {
            getWorld().showText("Open that chest", 163, 525);
         }
         
         if(textTimer > 650)
         {
            getWorld().showText("Inside, you'll find a potion", 163, 525);
         }
         
         if(textTimer > 950)
         {
            getWorld().showText("An instant kill potion", 163, 525);
         }
         
         if(textTimer > 1250)
         {
            getWorld().showText("Use it on the Boss Enemy", 163, 525);
         }
         
         if(textTimer > 1550)
         {
            getWorld().showText("But be careful!", 163, 525);
         }
         
         if(textTimer > 1850)
         {
            getWorld().showText("You only get ONE potion!", 163, 525);
         }
         
         if(textTimer > 2150)
         {
            getWorld().showText("Use it wisely", 163, 525);
         }
         
         if(textTimer > 2450)
         {
            getWorld().showText("", 163, 525);
         }
         
         if(textTimer > 2450)
         {
            getWorld().showText("To be able to throw the potion press m", 220, 525);
         }
         //Entfert den vorherigen Text
         if(textTimer > 2850)
         {
            getWorld().showText("", 220, 525);
         }
         
         if(textTimer > 2950)
         {
            getWorld().showText("And one more thing", 163, 525);
         }
         
         if(textTimer > 3250)
         {
            getWorld().showText("To defeat the Boss Enemy", 163, 525);
         }
         
         if(textTimer > 3550)
         {
            getWorld().showText("", 163, 525);
         }
         
         if(textTimer > 3550)
         {
            getWorld().showText("you must be close enough to hit him", 210, 525);
         }
         
         if(textTimer > 3850)
         {
            getWorld().showText("", 210, 525);
         }
         
         if(textTimer > 3850)
         {
            getWorld().showText("And stand in line with him!", 180, 525);
         }
         
         if(textTimer > 4150)
         {
            getWorld().showText("Remember you only have 3 lives", 180, 525);
         }
         
         if(textTimer > 4450)
         {
            getWorld().showText("", 180, 525);
         }
         
         if(textTimer > 4650)
         {
            getWorld().showText("And one more thing", 180, 525);
         }
         
         if(textTimer > 4950)
         {
            getWorld().showText("Do not talk to the other guy!", 180, 525);
         }
         
         if(textTimer > 5250)
         {
            getWorld().showText("", 180, 525);
         }
      }
   }
}
