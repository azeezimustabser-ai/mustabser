import greenfoot.*;  
public class Doorlevel1 extends Actor
{
   public void act()
   {
      //Überprüft,ob der Spieler die Tür berührt
      if (isTouching(player2.class))
      {
         //Spielt den Soundeffekt für den levelwechsel ab
         //Greenfoot.playSound("nextlevelsound.mp3");
         Greenfoot.setWorld(new Level2());
         //Wechselt von level 1 zu level 2
      }
   }
}
//infotmatikZentrale//Video "Level wechseln in Greenfoot"