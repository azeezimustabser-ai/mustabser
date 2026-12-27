import greenfoot.*;  
public class Level4 extends World
{
    public Level4()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1070, 1000, 1);
        //Fügt den Spieler hinzu
        addObject(new player2(), 52, 193);
        addObject(new Xena2(), 854, 310);
        //Unsichtbare Türwand, die den Weg blockiert
        addObject(new doorwall(), 49, 241);
        //Tür zum nächsten level
        addObject(new Doorlevel4(), 17, 811);
        addObject(new Bossenemy(), 858, 525);
        //Stacheln blockieren den Weg
        addObject(new Spike(), 297, 337);
        addObject(new Spike(), 318, 337);
        addObject(new Spike(), 745, 437);
        addObject(new Spike(), 724, 437);
        addObject(new Spike(), 472, 479);
        addObject(new Spike(), 437, 479);
        addObject(new Spike(), 220, 829);
        addObject(new Spike2(), 220, 794);
        addObject(new Spike2(), 472, 584);
        addObject(new Spike2(), 437, 584);
        //Der Hebel entfernt die Stacheln, damit der Spieler weitergehen kann
        addObject(new lever2(), 157, 646);
        //Fügt vertikale Wände hinzu
        addObject(new wall3(), 270, 10);
        addObject(new wall3(), 340, 10);
        addObject(new wall3(), 410, 10);
        addObject(new wall3(), 480, 10);
        addObject(new wall3(), 550, 10);

        addObject(new wall3(), 206, 52);
        addObject(new wall3(), 633, 80);
        addObject(new wall3(), 700, 80);
        addObject(new wall3(), 770, 80);
        addObject(new wall3(), 840, 80);
        addObject(new wall3(), 910, 80);
        addObject(new wall3(), 980, 80);
        addObject(new wall3(), 1050, 80);

        addObject(new wall3(), 164, 94);
        addObject(new wall3(), 652, 157);
        addObject(new wall3(), 800, 157);
        addObject(new wall3(), 870, 157);
        addObject(new wall3(), 940, 157);
        addObject(new wall3(), 970, 157);

        addObject(new wall3(), 60, 136);
        addObject(new wall3(), 129, 136);

        //addObject(new wall3(), 60, 234);
        addObject(new wall3(), 129, 234);
        addObject(new wall3(), 820, 234);
        addObject(new wall3(), 900, 234);

        addObject(new wall3(), 164, 276);

        addObject(new wall3(), 206, 308);

        addObject(new wall3(), 248, 353);
        addObject(new wall3(), 375, 353);
        addObject(new wall3(), 540, 353);
        addObject(new wall3(), 797, 374);
        addObject(new wall3(), 930, 374);

        addObject(new wall3(), 801, 451);
        addObject(new wall3(), 913, 451);

        addObject(new wall3(), 522, 493);
        addObject(new wall3(), 590, 493);
        addObject(new wall3(), 660, 493);

        addObject(new wall3(), 523, 570);
        addObject(new wall3(), 590, 570);
        addObject(new wall3(), 660, 570);

        addObject(new wall3(), 174, 605);
        addObject(new wall3(), 240, 605);
        addObject(new wall3(), 370, 605);

        addObject(new wall3(), 174, 682);
        addObject(new wall3(), 240, 682);
        addObject(new wall3(), 318, 682);
        addObject(new wall3(), 388, 682);

        addObject(new wall3(), 63, 724);
        addObject(new wall3(), 130, 724);
        addObject(new wall3(), 270, 724);
        addObject(new wall3(), 340, 724);
        addObject(new wall3(), 388, 724);
        addObject(new wall3(), 530, 724);
        addObject(new wall3(), 610, 724);

        addObject(new wall3(), 202, 773);

        addObject(new wall3(), 202, 850);

        addObject(new wall3(), 741, 815);
        addObject(new wall3(), 810, 815);
        addObject(new wall3(), 880, 815);

        addObject(new wall3(), 59, 899);
        addObject(new wall3(), 130, 899);

        addObject(new wall3(), 663, 920);
        addObject(new wall3(), 730, 920);
        addObject(new wall3(), 800, 920);
        addObject(new wall3(), 880, 920);
        addObject(new wall3(), 960, 920);

        addObject(new wall3(), 266, 990);
        addObject(new wall3(), 340, 990);
        addObject(new wall3(), 420, 990);
        addObject(new wall3(), 500, 990);
        addObject(new wall3(), 580, 990);
        addObject(new wall3(), 660, 990);
        addObject(new wall3(), 740, 990);
        addObject(new wall3(), 820, 990);
        addObject(new wall3(), 900, 990);
        addObject(new wall3(), 980, 990);
        addObject(new wall3(), 1060, 990);
        
        //Fügt horizontale Wände hinzu
        addObject(new wall2(), 1068, 126);
        addObject(new wall2(), 1068, 240);
        addObject(new wall2(), 1068, 320);
        addObject(new wall2(), 1068, 420);
        addObject(new wall2(), 1068, 520);
        addObject(new wall2(), 1068, 620);
        addObject(new wall2(), 1068, 720);
        addObject(new wall2(), 1068, 820);
        addObject(new wall2(), 1068, 920);

        addObject(new wall2(), 1004, 192);
        addObject(new wall2(), 1004, 300);
        addObject(new wall2(), 1004, 400);
        addObject(new wall2(), 1004, 500);
        addObject(new wall2(), 1004, 600);
        addObject(new wall2(), 1004, 700);
        addObject(new wall2(), 1004, 800);
        addObject(new wall2(), 1004, 885);

        addObject(new wall2(), 927, 292);
        addObject(new wall2(), 787, 292);

        addObject(new wall2(), 885, 409);
        addObject(new wall2(), 829, 409);

        addObject(new wall2(), 927, 496);
        addObject(new wall2(), 927, 596);
        addObject(new wall2(), 927, 696);
        addObject(new wall2(), 927, 796);
        
        
        addObject(new wall2(), 766, 192);
        addObject(new wall2(), 766, 416);
        addObject(new wall2(), 766, 316);
        
        addObject(new wall2(), 703, 376);
        addObject(new wall2(), 703, 458);
        addObject(new wall2(), 703, 294);
        addObject(new wall2(), 703, 192);
        
        addObject(new wall2(), 605, 39);
        addObject(new wall2(), 605, 192);
        addObject(new wall2(), 605, 270);
        addObject(new wall2(), 605, 348);
        
        addObject(new wall2(), 703, 774);
        addObject(new wall2(), 703, 688);
        addObject(new wall2(), 703, 605);
        
        addObject(new wall2(), 493, 689);
        addObject(new wall2(), 493, 606);
        
        addObject(new wall2(), 416, 388);
        addObject(new wall2(), 416, 479);
        addObject(new wall2(), 416, 570);
        
        addObject(new wall2(), 339, 388);
        addObject(new wall2(), 339, 570);
        addObject(new wall2(), 339, 469);
        
        addObject(new wall2(), 276, 394);
        addObject(new wall2(), 276, 494);
        addObject(new wall2(), 276, 570);
        
        addObject(new wall2(), 493, 388);
        addObject(new wall2(), 493, 458);

        addObject(new wall2(), 633, 885);
        addObject(new wall2(), 633, 785);
        
        addObject(new wall2(), 24, 885);
        addObject(new wall2(), 24, 730);
        
        addObject(new wall2(), 234, 956);
        addObject(new wall2(), 234, 885);
        addObject(new wall2(), 241, 738);
        
        addObject(new wall2(), 164, 738);
        addObject(new wall2(), 234, 956);
        
        addObject(new wall2(), 164, 885);
        
        addObject(new wall2(), 136, 641);
        
        addObject(new wall2(), 10, 184);
    }
}
