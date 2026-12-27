import greenfoot.*;
public class lever extends Actor
{
   public lever() 
   {
      getImage().scale(35, 35);
      //Passt die Größe des Bildes an
   }
   boolean activated = false;
   //Überprüft, ob der Hebel bereits aktiviert wurde
   public void act()
   {
      //Überprüft, ob der Spieler den Hebel berührt
      if (isTouching(player2.class))
      {
         //Der Hebel kann nur einmal aktiviert werden
         if(activated == false)
         {
            //Entfernt alle Stacheln aus der Welt, damit der Weg frei wird
            activated = true;
            getWorld().removeObjects(getWorld().getObjects(Spike.class));
            getWorld().removeObjects(getWorld().getObjects(Spike2.class));
         }
         //Ändert das Bild des Hebels auf die aktivierte Version
         setImage("Leveron.png");
         getImage().scale(35, 35);
         //Passt die Größe des Bildes an
      }
   }
}
