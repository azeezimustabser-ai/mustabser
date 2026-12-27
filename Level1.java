import greenfoot.*;  
public class Level1 extends World
{
    public Level1() 
    {
        super(880, 880, 1);
        //Setzt da Schwert zurück, wenn das Spiel neu gestartet wird
        player2.hasSword = false;
        //Fügt den Spieler hinzu
        addObject(new player2(), 183, 815);
        //Fügt wichtige Spielobjekte hinzu
        addObject(new Chest(), 325, 150);
        addObject(new BronzeKey(), 730, 780);
        addObject(new Sword(), 725, 368);
        //Fügt Gegner hinzu
        addObject(new Gegner(), 750, 400);
        addObject(new Gegner(), 400, 400);
        addObject(new Gegner(), 550, 800);
        addObject(new Gegner(), 250, 150);
        addObject(new Gegner(), 700, 150);
        //Tür zum nächsten level
        addObject(new Doorlevel1(), 720, 87);
        //Unsichtbare Türwand, die den Weg blockiert
        addObject(new doorwall(), 175, 857);
        //addObject(new doorwallhor(), 765, 133);
        //Stacheln blockieren den Weg
        addObject(new Spike(), 565, 668);
        addObject(new Spike(), 585, 668);
        addObject(new Spike(), 605, 668);
        addObject(new Spike(), 625, 668);
        //Der Hebel entfernt die Stacheln, damit der Spieler weitergehen kann
        addObject(new lever(), 144, 468);
        //Fügt die npcs hinzu
        addObject(new NPC(), 180, 584);
        addObject(new NPC2(), 779, 593);
        
        addObject(new wall4(), 190, 593);
        addObject(new wall4(), 161, 623);
        addObject(new wall4(), 190, 623);
        addObject(new wall4(), 775, 588);
        addObject(new wall4(), 775, 625);
        addObject(new wall4(), 795, 625);
        
        //Fügt vertikale Wände hinzu
        addObject(new wall2(), 822, 330);
        addObject(new wall2(), 822, 410);
        addObject(new wall2(), 822, 590);
        addObject(new wall2(), 822, 670);
        addObject(new wall2(), 822, 750);//5
        addObject(new wall2(), 822, 830);
        addObject(new wall2(), 717, 490);
        addObject(new wall2(), 717, 510);
        addObject(new wall2(), 136, 810);/////
        addObject(new wall2(), 136, 850);//10
        addObject(new wall2(), 136, 730);
        addObject(new wall2(), 136, 650);
        addObject(new wall2(), 136, 570);
        addObject(new wall2(), 122, 465);
        addObject(new wall2(), 122, 430);//15
        addObject(new wall2(), 192, 365);
        addObject(new wall2(), 192, 315);
        addObject(new wall2(), 108, 240);
        addObject(new wall2(), 192, 162);
        addObject(new wall2(), 647, 675);//20
        addObject(new wall2(), 647, 745);
        addObject(new wall2(), 521, 255);
        addObject(new wall2(), 521, 395);
        addObject(new wall2(), 626, 330);
        addObject(new wall2(), 626, 395);//25
        addObject(new wall2(), 276, 465);
        addObject(new wall2(), 276, 451);
        addObject(new wall2(), 451, 717);
        addObject(new wall2(), 451, 795);
        addObject(new wall2(), 367, 759);//30
        addObject(new wall2(), 367, 809);
        addObject(new wall2(), 353, 346);
        addObject(new wall2(), 353, 430);
        addObject(new wall2(), 395, 178);
        addObject(new wall2(), 395, 100);//35
        addObject(new wall2(), 437, 528);
        addObject(new wall2(), 332, 605);
        addObject(new wall2(), 276, 605);
        addObject(new wall2(), 759, 210);
        addObject(new wall2(), 820, 140);
        
        addObject(new wall2(), 759, 130);
        addObject(new wall2(), 765, 130);
        addObject(new wall2(), 771, 130);
        addObject(new wall2(), 777, 130);
        
        
        //Fügt horizontale Wände hinzu
        addObject(new wall3(), 789, 451);
        addObject(new wall3(), 745, 451);
        addObject(new wall3(), 550, 290);
        addObject(new wall3(), 615, 290);
        addObject(new wall3(), 680, 290);//5
        addObject(new wall3(), 745, 290);
        addObject(new wall3(), 790, 850);
        addObject(new wall3(), 725, 850);
        addObject(new wall3(), 725, 850);
        addObject(new wall3(), 660, 850);//10
        addObject(new wall3(), 595, 850);
        addObject(new wall3(), 530, 850);
        addObject(new wall3(), 465, 850);
        addObject(new wall3(), 400, 850);
        addObject(new wall3(), 335, 850);//15
        addObject(new wall3(), 270, 850);
        addObject(new wall3(), 250, 850);
        addObject(new wall3(), 514, 682);
        addObject(new wall3(), 255, 724);
        addObject(new wall3(), 190, 724);//20
        addObject(new wall3(), 780, 696);
        addObject(new wall3(), 700, 696);
        addObject(new wall3(), 675, 549);
        addObject(new wall3(), 740, 549);
        addObject(new wall3(), 800, 549);//25
        addObject(new wall3(), 409, 570);
        addObject(new wall3(), 390, 486);
        addObject(new wall3(), 455, 486);
        addObject(new wall3(), 493, 486);
        addObject(new wall3(), 360, 570);//30
        addObject(new wall3(), 304, 647);
        addObject(new wall3(), 315, 416);
        addObject(new wall3(), 240, 542);
        addObject(new wall3(), 170, 542);
        addObject(new wall3(), 240, 507);//35
        addObject(new wall3(), 170, 507);
        addObject(new wall3(), 160, 199);
        addObject(new wall3(), 160, 276);
        addObject(new wall3(), 160, 402);
        addObject(new wall3(), 430, 150);//40
        addObject(new wall3(), 490, 150);
        addObject(new wall3(), 360, 87);
        addObject(new wall3(), 295, 87);
        addObject(new wall3(), 230, 87);
        addObject(new wall3(), 555, 94);//45
        addObject(new wall3(), 620, 94);
        //addObject(new wall3(), 685, 94);
        //addObject(new wall3(), 750, 94);
        addObject(new wall3(), 360, 213);
        addObject(new wall3(), 311, 213);//50
    }
}