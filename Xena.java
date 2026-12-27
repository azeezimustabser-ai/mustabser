import greenfoot.*;  
public class Xena extends Actor
{
   public void act() 
   {
        if(Greenfoot.isKeyDown("right"))
       {
          move(2,0);
          //Bewegung des Spielers
       }
        
       if(Greenfoot.isKeyDown("up"))
       {
          move(0, -2);
          //Hier auch
       }
        
       if(Greenfoot.isKeyDown("left"))
       { 
          move(-2, 0);
          //Und hier auch
       }
        
       if(Greenfoot.isKeyDown("down"))
       {
          move(0, 2);
          //Und auch hier =)
       }
   } 
   
   public void move(int dx, int dy)
    {
       setLocation(getX() + dx, getY() + dy);
    
       if (isTouching(wall2.class) || isTouching(wall3.class))
       { 
          setLocation(getX() - dx, getY() - dy);
          //Verhindert, dass der Spieler durch Wände läuft
       }
    }
}