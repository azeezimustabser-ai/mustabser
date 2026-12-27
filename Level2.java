import greenfoot.*;  
public class Level2 extends World
{
    public Level2()
    {    
        super(880, 880, 1); 
        //Fügt den Spieler hinzu
        addObject(new player2(), 65, 242);
        //Fügt Gegner hinzu
        addObject(new Gegner(), 60, 475);
        //addObject(new Gegner(), 60, 570);
        addObject(new Gegner(), 650, 790);
        addObject(new Gegner(), 626, 300);
        addObject(new Gegner(), 425, 337);
        addObject(new Gegner(), 287, 769);
        addObject(new Gegner(), 439, 649);
        
        addObject(new Gegner2(), 432, 101);
        addObject(new Gegner2(), 150, 475);
        
        addObject(new Gegner2(), 412, 489);
        addObject(new Gegner2(), 658, 95);
        
        addObject(new Gegner2(), 627, 437);
        addObject(new Gegner2(), 855, 110);
        addObject(new Gegner2(), 351, 649);
        addObject(new Gegner2(), 190, 722);
        addObject(new Gegner2(), 517, 824);
        //Tür zum nächsten level
        addObject(new Doorlevel2(), 850, 805);
        //Unsichtbare Türwand, die den Weg blockiert
        addObject(new doorwall(), 63, 283);
        addObject(new NPC3(), 68, 390);
        addObject(new wall4(), 76, 397);
        
        //Fügt vertikale Wände hinzu
        addObject(new wall2(), 24, 240);
        addObject(new wall2(), 80, 171);
        addObject(new wall2(), 80, 100);
        addObject(new wall2(), 164, 164);
        addObject(new wall2(), 164, 250);
        addObject(new wall2(), 164, 311);
        
        addObject(new wall2(), 290, 100);
        addObject(new wall2(), 290, 180);
        addObject(new wall2(), 290, 260);
        addObject(new wall2(), 290, 340);
        addObject(new wall2(), 290, 394);
        
        addObject(new wall2(), 388, 171);
        addObject(new wall2(), 388, 250);
        addObject(new wall2(), 388, 330);
        addObject(new wall2(), 388, 410);
        addObject(new wall2(), 388, 480);
        
        addObject(new wall2(), 486, 100);
        addObject(new wall2(), 486, 180);
        addObject(new wall2(), 486, 260);
        addObject(new wall2(), 486, 340);
        addObject(new wall2(), 486, 409);
        
        addObject(new wall2(), 584, 171);
        addObject(new wall2(), 584, 250);
        addObject(new wall2(), 584, 330);
        addObject(new wall2(), 584, 410);
        addObject(new wall2(), 584, 480);
        
        addObject(new wall2(), 682, 100);
        addObject(new wall2(), 682, 180);
        addObject(new wall2(), 682, 260);
        addObject(new wall2(), 682, 340);
        addObject(new wall2(), 682, 353);
        
        addObject(new wall2(), 780, 171);
        addObject(new wall2(), 780, 250);
        addObject(new wall2(), 780, 330);
        addObject(new wall2(), 780, 410);
        addObject(new wall2(), 780, 507);
        
        addObject(new wall2(), 880, 100);
        addObject(new wall2(), 880, 180);
        addObject(new wall2(), 880, 260);
        addObject(new wall2(), 880, 340);
        addObject(new wall2(), 880, 420);
        addObject(new wall2(), 880, 500);
        addObject(new wall2(), 880, 580);
        
        addObject(new wall2(), 24, 387);
        addObject(new wall2(), 24, 480);
        addObject(new wall2(), 24, 560);
        addObject(new wall2(), 24, 640);
        addObject(new wall2(), 24, 720);
        addObject(new wall2(), 24, 800);
        
        addObject(new wall2(), 122, 654);
        addObject(new wall2(), 122, 738);
        
        addObject(new wall2(), 220, 731);
        addObject(new wall2(), 220, 810);
        
        addObject(new wall2(), 318, 654);
        addObject(new wall2(), 318, 738);
        
        addObject(new wall2(), 416, 731);
        addObject(new wall2(), 416, 810);
        
        addObject(new wall2(), 514, 654);
        addObject(new wall2(), 514, 738);
        
        addObject(new wall2(), 612, 731);
        addObject(new wall2(), 612, 810);
        
        addObject(new wall2(), 710, 654);
        addObject(new wall2(), 710, 717);
        
        addObject(new wall2(), 682, 577);
        
        addObject(new wall2(), 842, 730);
        
        addObject(new wall2(), 842, 880);
        
        //Wall horizontal
        //Fügt horizontale Wände hinzu
        addObject(new wall3(), 120, 59);
        addObject(new wall3(), 190, 59);
        addObject(new wall3(), 260, 59);
        addObject(new wall3(), 330, 59);
        addObject(new wall3(), 400, 59);
        addObject(new wall3(), 470, 59);
        addObject(new wall3(), 540, 59);
        addObject(new wall3(), 610, 59);
        addObject(new wall3(), 680, 59);
        addObject(new wall3(), 750, 59);
        addObject(new wall3(), 820, 59);
        
        addObject(new wall3(), 136, 276);
        
        addObject(new wall3(), 136, 346);
        addObject(new wall3(), 70, 346);
        
        addObject(new wall3(), 50, 206);
        
        addObject(new wall3(), 157, 430);
        addObject(new wall3(), 80, 430);
        
        addObject(new wall3(), 60, 521);
        addObject(new wall3(), 130, 521);
        addObject(new wall3(), 200, 521);
        addObject(new wall3(), 270, 521);
        addObject(new wall3(), 340, 521);
        addObject(new wall3(), 410, 521);
        addObject(new wall3(), 480, 521);
        addObject(new wall3(), 550, 521);
        
        addObject(new wall3(), 620, 465);
        addObject(new wall3(), 690, 465);
        addObject(new wall3(), 750, 465);
        
        addObject(new wall3(), 150, 619);
        addObject(new wall3(), 220, 619);
        addObject(new wall3(), 290, 619);
        addObject(new wall3(), 360, 619);
        addObject(new wall3(), 430, 619);
        addObject(new wall3(), 500, 619);
        addObject(new wall3(), 570, 619);
        addObject(new wall3(), 640, 619);
        addObject(new wall3(), 710, 619);
        addObject(new wall3(), 780, 619);
        addObject(new wall3(), 850, 619);
        
        addObject(new wall3(), 60, 857);
        addObject(new wall3(), 130, 857);
        addObject(new wall3(), 200, 857);
        addObject(new wall3(), 270, 857);
        addObject(new wall3(), 340, 857);
        addObject(new wall3(), 410, 857);
        addObject(new wall3(), 480, 857);
        addObject(new wall3(), 550, 857);
        addObject(new wall3(), 620, 857);
        addObject(new wall3(), 690, 857);
        addObject(new wall3(), 760, 857);
        addObject(new wall3(), 830, 857);
        
        addObject(new wall3(), 740, 752);
        addObject(new wall3(), 810, 752);
        addObject(new wall3(), 850, 752);
    }
}
