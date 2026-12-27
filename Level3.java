import greenfoot.*;  
public class Level3 extends World
{
    public Level3()
    {    
        super(860, 860, 1); 
        //Fügt den Spieler hinzu
        addObject(new player2(), 397, 93);
        //Stacheln blockieren den Weg
        addObject(new Spike(), 164, 346);
        addObject(new Spike(), 143, 346);
        addObject(new Spike(), 122, 346);
        //Fügt den Schlüssel hinzu
        addObject(new GoldenKey(), 156, 476);
        //Der Hebel entfernt die Stacheln, damit der Spieler weitergehen kann
        addObject(new lever(), 451, 708);
        //Unsichtbare Türwand, die den Weg blockiert
        addObject(new doorwall2(), 392, 45);
        //Tür zum nächsten level
        addObject(new Doorlevel3(), 469, 830);
        
        //Wallhorizontil
        //Fügt horizontale Wände hinzu
        addObject(new wall3(), 50, 52);//1
        addObject(new wall3(), 120, 52);
        addObject(new wall3(), 190, 52);
        addObject(new wall3(), 260, 52);
        addObject(new wall3(), 322, 52);
        addObject(new wall3(), 460, 52);
        addObject(new wall3(), 530, 52);
        addObject(new wall3(), 600, 52);
        addObject(new wall3(), 670, 52);
        addObject(new wall3(), 740, 52);
        addObject(new wall3(), 810, 52);
        
        addObject(new wall3(), 129, 129);//2
        addObject(new wall3(), 150, 129);
        addObject(new wall3(), 465, 129);
        addObject(new wall3(), 486, 129);
        addObject(new wall3(), 710, 129);
        addObject(new wall3(), 738, 129);
        
        addObject(new wall3(), 66, 206);//3
        addObject(new wall3(), 220, 206);
        addObject(new wall3(), 290, 206);
        addObject(new wall3(), 360, 206);
        addObject(new wall3(), 430, 206);
        addObject(new wall3(), 500, 206);
        addObject(new wall3(), 570, 206);
        addObject(new wall3(), 710, 206);
        addObject(new wall3(), 738, 206);
        
        addObject(new wall3(), 129, 283);//4
        addObject(new wall3(), 200, 283);
        addObject(new wall3(), 230, 283);
        addObject(new wall3(), 374, 283);
        addObject(new wall3(), 400, 283);
        addObject(new wall3(), 545, 283);
        addObject(new wall3(), 615, 283);
        addObject(new wall3(), 650, 283);
        
        addObject(new wall3(), 213, 360);//5
        addObject(new wall3(), 280, 360);
        addObject(new wall3(), 310, 360);
        addObject(new wall3(), 626, 360);
        addObject(new wall3(), 650, 360);
        addObject(new wall3(), 810, 360);
        
        addObject(new wall3(), 140, 437);//6
        addObject(new wall3(), 213, 437);
        addObject(new wall3(), 234, 437);
        addObject(new wall3(), 460, 437);
        addObject(new wall3(), 530, 437);
        addObject(new wall3(), 570, 437);
        addObject(new wall3(), 710, 437);
        addObject(new wall3(), 730, 437);
        
        addObject(new wall3(), 140, 514);//7
        addObject(new wall3(), 213, 514);
        addObject(new wall3(), 280, 514);
        addObject(new wall3(), 310, 514);
        addObject(new wall3(), 560, 514);
        
        addObject(new wall3(), 70, 591);//8
        addObject(new wall3(), 140, 591);
        addObject(new wall3(), 210, 591);
        addObject(new wall3(), 374, 591);
        addObject(new wall3(), 400, 591);
        addObject(new wall3(), 626, 591);
        addObject(new wall3(), 650, 591);
        
        addObject(new wall3(), 220, 668);//9
        addObject(new wall3(), 290, 668);
        addObject(new wall3(), 460, 668);
        
        addObject(new wall3(), 60, 738);//10
        addObject(new wall3(), 460, 745);
        addObject(new wall3(), 710, 745);
        addObject(new wall3(), 730, 745);
        
        addObject(new wall3(), 50, 822);//11
        addObject(new wall3(), 120, 822);
        addObject(new wall3(), 190, 822);
        addObject(new wall3(), 260, 822);
        addObject(new wall3(), 330, 822);
        addObject(new wall3(), 400, 822);
        addObject(new wall3(), 545, 822);
        addObject(new wall3(), 610, 822);
        addObject(new wall3(), 680, 822);
        addObject(new wall3(), 750, 822);
        addObject(new wall3(), 820, 822);
        
        //wall vertical
        //Fügt vertikale Wände hinzu
        addObject(new wall2(), 17, 100);//1
        addObject(new wall2(), 17, 180);
        addObject(new wall2(), 17, 260);
        addObject(new wall2(), 17, 340);
        addObject(new wall2(), 17, 420);
        addObject(new wall2(), 17, 500);
        addObject(new wall2(), 17, 580);
        addObject(new wall2(), 17, 660);
        addObject(new wall2(), 17, 740);
        addObject(new wall2(), 17, 810);
        
        addObject(new wall2(), 101, 395);//2
        addObject(new wall2(), 101, 479);
        addObject(new wall2(), 101, 703);
        
        addObject(new wall2(), 178, 171);//3
        addObject(new wall2(), 185, 703);
        
        addObject(new wall2(), 262, 164);//4
        addObject(new wall2(), 262, 240);
        addObject(new wall2(), 262, 320);
        addObject(new wall2(), 262, 556);
        addObject(new wall2(), 276, 773);
        
        addObject(new wall2(), 346, 94);//5
        addObject(new wall2(), 346, 395);
        addObject(new wall2(), 346, 479);
        addObject(new wall2(), 346, 633);
        
        addObject(new wall2(), 437, 165);//6
        addObject(new wall2(), 430, 318);
        addObject(new wall2(), 430, 380);
        addObject(new wall2(), 430, 460);
        addObject(new wall2(), 430, 540);
        addObject(new wall2(), 430, 620);
        addObject(new wall2(), 430, 690);
        addObject(new wall2(), 430, 710);
        
        addObject(new wall2(), 514, 245);//7
        addObject(new wall2(), 514, 325);
        addObject(new wall2(), 514, 549);
        addObject(new wall2(), 514, 633);
        addObject(new wall2(), 514, 780);
        
        addObject(new wall2(), 598, 164);//8
        addObject(new wall2(), 598, 549);
        addObject(new wall2(), 598, 780);
        addObject(new wall2(), 598, 703);
        
        addObject(new wall2(), 682, 245);//9
        addObject(new wall2(), 682, 325);
        addObject(new wall2(), 682, 405);
        addObject(new wall2(), 682, 479);
        addObject(new wall2(), 682, 626);
        addObject(new wall2(), 682, 633);
        
        addObject(new wall2(), 766, 164);//10
        addObject(new wall2(), 766, 318);
        addObject(new wall2(), 766, 325);
        addObject(new wall2(), 766, 472);
        addObject(new wall2(), 766, 550);
        addObject(new wall2(), 766, 630);
        addObject(new wall2(), 766, 710);
        
        addObject(new wall2(), 850, 100);//11
        addObject(new wall2(), 850, 180);
        addObject(new wall2(), 850, 260);
        addObject(new wall2(), 850, 340);
        addObject(new wall2(), 850, 420);
        addObject(new wall2(), 850, 500);
        addObject(new wall2(), 850, 580);
        addObject(new wall2(), 850, 640);
        addObject(new wall2(), 850, 720);
        addObject(new wall2(), 850, 780);
    }
}
