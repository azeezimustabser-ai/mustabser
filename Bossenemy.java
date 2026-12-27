import greenfoot.*; 
public class Bossenemy extends Animal
{
   boolean awake = false;
   public Bossenemy() 
   {
      getImage().scale(75, 75);
      //Passt die Größe des Bildes an
   }
   
   public void act()
   {
       //Sucht den Spieler in der aktuellen Welt
       player2 player = (player2)getWorld().getObjects(player2.class).get(0);
       //Aktiviert den Boss Enemy, sobald der Spieler in der Nähe ist
       if(player.getX() > 750) 
       {
          awake = true;
       }
       //Lässt den Boss Enemy den Spieler verfolgen
       if(awake == true)
       {
          if(getX() < player.getX())
          {
             moveAndCheck(2, 0);
          }
          
          if(getX() > player.getX())
          {
             moveAndCheck(-2, 0);
          }
          
          if(getY() < player.getY())
          {
             moveAndCheck(0, 2);
          }
          
          if(getY() > player.getY())
          {
             moveAndCheck(0, -2);
          }
       }
       //Überprüft, ob der Boss Enemy den Spieler berührt. Wenn ja, wird der Spieler gefreesen
       if(canSee(player2.class)==true )
       {
          eat(player2.class);
       }
   }
   
   public void moveAndCheck (int dx, int dy)
   {
      //Verhindert, dass der Boss Enemy durch Wände läuft
      setLocation(getX() + dx, getY() + dy);
      if (isTouching(wall2.class) || isTouching(wall3.class) )
      {
         setLocation(getX() - dx, getY() - dy);
      }
   }
}
