import greenfoot.*;
public class Potion extends Actor
{
   public Potion() 
   {
      getImage().scale(35, 45); 
      //Passt die Größe des Bildes der Potion an
   }
   int timer = 0;
   //Timer für die Lebensdauer des Potions
   public void act()
   {
      //Bewegt den Potion nach vorne
      move(5);
      //Erhöht den Timer
      timer++;
      if(timer > 50)
      {
         //Entfernt den Potion nach einer bestimmten Zeit, wenn es kein Ziel trifft
         getWorld().removeObject(this);
         return;
      }
      //Überprüft, ob der Potion den Boss Enemy trifft
      if(isTouching(Bossenemy.class))
      {
         //Besiegt den Boss
         removeTouching(Bossenemy.class);
         //Entfernt den Potion nach dem Treffer
         getWorld().removeObject(this);
      }
   }
}
