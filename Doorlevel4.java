import greenfoot.*; 
public class Doorlevel4 extends Actor
{
   public void act()
   {
      //Überprüft,ob der Spieler die Tür berührt
      if (isTouching(player2.class))
      {
         //Wechselt von level 4 zu level 5
         Greenfoot.setWorld(new Level5());
         Greenfoot.playSound("after3.mp3");
         //Spielt den Soundeffekt für den levelwechsel ab
      }
   }
}
