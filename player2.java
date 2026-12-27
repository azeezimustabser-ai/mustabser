import greenfoot.*;  
public class player2 extends Actor
{   
    //Anzahl der Leben des Spielers
    int lives = 3;
    //Überprüft,ob der Bronzeschlüssel eingesammelt wurde
    boolean hasBronzeKey = false;
    //Überprüft,ob der Bronzeschlüssel eingesammelt wurde
    boolean hasGoldenKey = false;
    //Speichert, ob das Schwert eingesammelt wurde. Bleibt auch nach Level wechsel
    static boolean hasSword = false;
    
    static boolean hasPotion = false;
    public player2()
    { 
       //Passt die Größe des Bildes an den Spielers an
       getImage().scale(42, 60);
       //Falls der Spieler bereits das Schwert besitzt, wird das Bild des Spielers geändert
       if (hasSword == true)
       {
          setImage("Brandnewplayer.png");
          getImage().scale(70, 60);
       }
    }
    
    public void act()
    {
       if(isTouching(Bossenemy.class)==true )
       {
           Respawn();
           //Der Spieler wird zurückgesetzt, wenn er einen Bossenemy berührt
       }
        
       if(isTouching(Spike.class)==true ) 
       {
           Respawn();
           //Der Spieler wird zurückgesetzt, wenn er die Spikes berührt
       }
       
       if(isTouching(Spike2.class)==true ) 
       {
           Respawn();
           //Der Spieler wird zurückgesetzt, wenn er die Spikes berührt
       }
       
       if(isTouching(Gegner.class)==true )
       {
           Respawn();
           //Der Spieler wird zurückgesetzt, wenn er einen Gegner berührt
       }
       
       if(isTouching(Gegner2.class)==true )
       {
           Respawn();
           //Goldenen Key aufsammeln
       }
       
       if(isTouching(GoldenKey.class)==true)
       {
          hasGoldenKey = true;
          removeTouching(GoldenKey.class);
          //Goldenen Key aufsammeln
       } 
       
       if(isTouching(Xena2.class))
       {
          //Überprüft, ob der Spieler den Goldenen Schlüssel hat
          if(hasGoldenKey == true)    
          {
             //Speichert die beührte Prinzessin in einer Variable
             Xena2 princess = (Xena2)getOneIntersectingObject(Xena2.class);
             princess.setImage("Xena.png");
             //Ändert das Bild
          }
       }
       
       if(isTouching(BronzeKey.class))
       {   
          hasBronzeKey = true;
          removeTouching(BronzeKey.class);
          //Bronzenschüssel aufsammeln
       }
       
       if(isTouching(Chest.class))
       {
          if(hasBronzeKey == true)
          {
             Chest chest = (Chest)getOneIntersectingObject(Chest.class);
             chest.Chest();
             hasPotion = true;
             //Der Truhe kann nur geöffnet werden, wenn der Spieler den Bronzrenschüssel hat
          }
       }
       
       if(isTouching(Sword.class))
       {  
          hasSword = true;
          removeTouching(Sword.class);
          GreenfootImage img =new GreenfootImage("Brandnewplayer.png");
          img.scale(70,60);
          setImage(img);
          //Schwert aufsammeln und das Spielerbild ändern
       } 
        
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
       //Potion werfen
       if(Greenfoot.isKeyDown("m"))
       {
          if(hasPotion == true)
          {
             {
                getWorld().addObject(new Potion(), getX(), getY());
                //Verbraucht den Potion
                hasPotion = false;  
                //Soundeffekt abspielen
                Greenfoot.playSound("throw2.mp3");
             }
          }
       }
    }
    //Bewegungssystem mit Kollisionsabfrage
    public void move(int dx, int dy)
    {
       setLocation(getX() + dx, getY() + dy);
    
       if (isTouching(wall2.class) || isTouching(wall3.class))
       { 
          setLocation(getX() - dx, getY() - dy);
          //Verhindert, dass der Spieler durch Wände läuft
       }
       
       if (isTouching(wall4.class))
       {
          setLocation(getX() - dx, getY() - dy);
          //Verhindert, dass der Spieler durch dieser Wand läuft
       }
       
       if (isTouching(doorwall.class))
       {
          setLocation(getX() - dx, getY() - dy);
          //Verhindert, dass der Spieler durch Türen läuft
       }
       
       if (isTouching(doorwall2.class))
       {
          setLocation(getX() - dx, getY() - dy);
          //Hier auch
       }
       
       if (isTouching(doorwallhor.class))
       {   
          setLocation(getX() - dx, getY() - dy);
          //Und hier auch das gleiche :)
       }
    } 
    //Respawn system nach berührung mit Gegnern oder Fallen
    public void Respawn()
    {
       //Todes soundeffekt abspielen
       Greenfoot.playSound("mariodeath.mp3");
       //https://www.myinstants.com/en/search/?name=death
       //Ein leben wird abgezogen
       lives --;
       //Kurze Verzögerung vor dem Respawn
       Greenfoot.delay(150);
       //Spieler wird abhängig vom aktuellen Level an einen festen Punkt zurückgesetzt    
       if(lives > 0)
       { 
          if (getWorld() instanceof Level1)
          {
             setLocation(200, 810);
          } 
          else if (getWorld() instanceof Level2)
          {
             setLocation(65, 240);
          }
          else if (getWorld() instanceof Level3)
          {
             setLocation(399, 93);
          }
          else if (getWorld() instanceof Level4)
          {
             setLocation(52, 193);
          }
       }
       //Falls alle Leben verloren sind, startet das Spiel neu   
       else
       {
          lives = 3;
          hasSword = false;
          Greenfoot.setWorld(new Level1());
       }
    }
}



