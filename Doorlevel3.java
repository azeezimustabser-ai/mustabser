import greenfoot.*;  
public class Doorlevel3 extends Actor
{
   public void act()
   {
      //Überprüft,ob der Spieler die Tür berührt
      if (isTouching(player2.class))
      {
         //Wechselt von level 3 zu level 4
         Greenfoot.setWorld(new Level4());
         //Greenfoot.playSound("nextlevelsound.mp3");
         //Spielt den Soundeffekt für den levelwechsel ab
      } 
   }
}
