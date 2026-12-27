import greenfoot.*;  
public class Level0 extends World
{
   int textTimer = 0;
   //Zähler für den zeitlichen Ablauf der Texte
   public Level0()
   {    
      super(880, 880, 1); 
   }
    
   public void act()
   {
       // Erhöht den Timer kontinuierlich
       textTimer++;
       // Zeigt die Story-Texte nacheinander an
       if(textTimer > 80)
       {
          showText("THE PRINCESS HAS BEEN KIDNAPPED", 440, 300);
       }
    
       if (textTimer > 380)
       {
          showText("Find her and rescue her", 440, 330);
       }
    
       if (textTimer > 680)
       {
          showText("Avoid enemies at all costs", 440, 360);
       }
    
       if(textTimer > 980)
       {
          showText("Do not let them touch you", 440, 390);
       }

       if(textTimer > 1280)
       {
          showText("And remember...", 440, 420);
       }

       if(textTimer > 1580)
       {
          showText("THE SWORD IS CURSED!", 440, 450);
       }
       // Lässt den Text langsam blinken
       if(textTimer > 1780)
       {
          if(textTimer % 120 < 50)
          {
             showText("Press Space to start", 440, 750);
          }
          else
          {
             showText("", 440, 750);
          }
       }
       //Wechselt zu level 1, wenn die Leertaste gedrückt wird
       if (textTimer > 1280 && Greenfoot.isKeyDown("space"))
       {
          Greenfoot.setWorld(new Level1());
       }
   }
}
