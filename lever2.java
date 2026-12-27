import greenfoot.*;  
public class lever2 extends Actor
{
   public lever2() 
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
            //getWorld().addObject(new lever(), 31, 189);
            getWorld().addObject(new Spike2(), 436, 367);
            getWorld().addObject(new Spike2(), 472, 367);
            getWorld().addObject(new Spike(), 437, 710);
            getWorld().addObject(new Spike(), 471, 710);
            getWorld().addObject(new Spike2(), 297, 367);
            getWorld().addObject(new Spike2(), 318, 367);
         }
         //Ändert das Bild des Hebels auf die aktivierte Version
         setImage("Leveron.png");
         getImage().scale(35, 35);
         //Passt die Größe des Bildes an
      }
   }
}
