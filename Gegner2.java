import greenfoot.*;  
public class Gegner2 extends Animal
{
   public Gegner2() 
   {
      getImage().scale(45, 45); 
      //Größe des bildes anpassen
   }
   
   public void act() 
   {
      //Überprüft, ob der Gegner den Spieler berührt. Wenn ja, wird der Spieler gefreesen
      if(canSee(player2.class)==true )
      {
         eat(player2.class);
      }
      else
      {
         //Wenn der Spieler nicht berührt wird, bewegt sich der Gegner weiter
         moveAndCheck(2);
      }
   }   
   
   public void moveAndCheck (int speed)
   {
      //Verhindert, dass der Gegner durch Wände läuft
      move(speed);
      if (isTouching(wall2.class) || isTouching(wall3.class) )
      {
         move(-speed);
         turn(-90);
      }
      //Verhindert, dass der Gegner durch Türwand läuft 
      if (isTouching(doorwallhor.class))
      {
         move(-speed);
         turn(90);
      }
   }
}