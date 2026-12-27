import greenfoot.*;  
public class Chest extends Actor
{
   int counter = 0;
   //Zähler, damit der Sound nur einmal abgespielt wird
   public void Chest() 
   {
      //Überprüft, ob der Spieler die Truhe berührt
      if(isTouching(player2.class))
      {
         setImage("chest1.png");
         //Das Bild der geschlossenen Truhe wird zur geöffneten Truhe geändert
      }
      //Verhindert, dass der Sound mehrmals abgepielt wird
      if(counter == 0)
      {
         //Soundeffekt beim öffnen der Truhe 
         Greenfoot.playSound("chest.mp3");
         counter++;
         //Zähler, erhöhen, damit der Sound nur einmal abgespielt wird
      }
   }    
}