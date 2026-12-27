import greenfoot.*;  
public class Level5 extends World
{
   int textTimer = 0;
   //Zähler für den zeitlichen Ablauf der Texte
   public Level5()
   {         
        super(880, 880, 1); 
   }
    
   public void act()
   {
      // Erhöht den Timer kontinuierlich
      textTimer++;
      // Zeigt die Story-Texte nacheinander an
      if(textTimer > 120)
      {
         showText("The Princess has been rescued!", 440, 300);
      }
    
      if (textTimer > 380)
      {
         showText("The boss enemy was defeated", 440, 330);
      }
    
      if (textTimer > 780)
      {
         showText("Peace returned to the kingdom", 440, 360);
      }
    
      if(textTimer > 1080)
      {
         showText("The hero and the princess", 440, 390);
      }

      if(textTimer > 1380)
      {
         showText("lived a long and happy life together", 440, 420);
      }

      if(textTimer > 1680)
      {
         showText("THE END!", 440, 450);
      }
      //Entfert den vorherigen Text
      if(textTimer > 1980)
      {
         showText("", 440, 300);
      }
    
      if (textTimer > 1980)
      {
         showText("", 440, 330);
      }
    
      if (textTimer > 1980)
      {
         showText("", 440, 360);
      }
    
      if(textTimer > 1980)
      {
         showText("", 440, 390);
      }

      if(textTimer > 1980)
      {
         showText("", 440, 420);
      }

      if(textTimer > 1980)
      {
         showText("", 440, 450);
      }
   }
}
