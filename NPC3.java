import greenfoot.*;  
public class NPC3 extends Actor
{
   boolean talked =false;
   int textTimer = 0;
   public NPC3()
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
            getWorld().showText("Hello", 67, 309);
         }
         //Entfert den vorherigen Text
         if(textTimer > 200)
         {
            getWorld().showText("", 67, 309);
         }
         
         if(textTimer > 0)
         {
            getWorld().showText("there again", 67, 332);
         }
         
         if(textTimer > 200)
         {
            getWorld().showText("", 67, 333);
         }
         
         if(textTimer > 200)
         {
            getWorld().showText("I forgot to", 67, 302);
         }
         
         if(textTimer > 500)
         {
            getWorld().showText("", 67, 302);
         }
         
         if(textTimer > 200)
         {
            getWorld().showText("tell you", 67, 332);
         }
         
         if(textTimer > 500)
         {
            getWorld().showText("", 67, 332);
         }
         
         if(textTimer > 500)
         {
            getWorld().showText("Find the", 75, 309);
         }
         
         if(textTimer > 500)
         {
            getWorld().showText("golden key!", 77, 332);
         }
         
         if(textTimer > 800)
         {
            getWorld().showText("With the", 75, 309);
         }
         
         if(textTimer > 1100)
         {
            getWorld().showText("", 75, 309);
         }
         
         if(textTimer > 800)
         {
            getWorld().showText("golden key", 77, 332);
         }
         
         if(textTimer > 1100)
         {
            getWorld().showText("", 77, 332);
         }
         
         if(textTimer > 1100)
         {
            getWorld().showText("You can rescue", 80, 309);
         }
         
         if(textTimer > 1500)
         {
            getWorld().showText("", 80, 309);
         }
         
         if(textTimer > 1100)
         {
            getWorld().showText("the Princess", 80, 332);
         }
         
         if(textTimer > 1500)
         {
            getWorld().showText("", 80, 332);
         }
      }
   }
}
