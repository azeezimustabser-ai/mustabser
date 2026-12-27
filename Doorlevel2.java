import greenfoot.*;  
public class Doorlevel2 extends Actor
{
   public void act()
   {
      //Überprüft,ob der Spieler die Tür berührt
      if (isTouching(player2.class))
      {
         //Wechselt von level 2 zu level 3
         Greenfoot.setWorld(new Level3());
         //Greenfoot.playSound("nextlevelsound.mp3");
         //Spielt den Soundeffekt für den levelwechsel ab
      } 
   }
}
