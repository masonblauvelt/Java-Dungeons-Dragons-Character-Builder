import java.util.Scanner;

public class CharacterBuilder {

    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in); //scanner for input
        System.out.println("---D&D Character Builder---");
        System.out.println("Enter character name: "); //gets name
        String name = scanner.next();

        System.out.println("Enter a Species: "); //gets species
        System.out.println("1) Human");
        System.out.println("2) Elf");
        System.out.println("3) Dwarf");
        System.out.println("4) Goliath");
        int speciesChoice = scanner.nextInt();

        Species species; //makes species

        if(speciesChoice==1){ //assigns species based of choice
            species = new Human();
        }
        else if(speciesChoice == 2){
            species = new Elf();
        }
        else if(speciesChoice == 3){
            species= new Dwarf();
        }
        else if(speciesChoice == 4){
            species = new Goliath();
        }
        else { //if invalid entry
            System.out.println("Invalid Choice. Human Selected By Default.");
            species= new Human();
        }

        System.out.println("Choose a class: "); //gets class
        System.out.println("1) Fighter");
        System.out.println("2) Wizard");
        int classChoice = scanner.nextInt();
//if its invalid
        if(classChoice!=1 && classChoice!=2){
            System.out.println("Invalid Choice. Fighter Selected By Default.");
            classChoice=1;
        }

        System.out.println("Choose a subclass: "); //gets subclass
        if(classChoice==1){//fighter
            System.out.println("1) Battle Master");
            System.out.println("2) Eldritch Knight");
        }
        else{//wizard
            System.out.println("1) Conjuration");
            System.out.println("2) Evocation");
        }
        int subClassChoice = scanner.nextInt();

        if(subClassChoice!=1 && subClassChoice!=2){ //if invalid
            System.out.println("Invalid Choice. Option 1 Selected.");
            subClassChoice =1;
        }

        Character character; //creates character


        if(classChoice==1 && subClassChoice==1){ //makes battle master
            character = new BattleMaster(name,100,species,30,10,10,10,10,10,10);
        }
        else if(classChoice==1 && subClassChoice==2){ //makes eldritch knight
            character = new EldritchKnight(name,100,species,30,10,10,10,10,10,10);
        }
        else if(classChoice==2 && subClassChoice==1){ //makes conjuration
            character = new Conjuration(name,75,species,30,10,10,10,10,10,10);
        }
        else{ //makes evocation and gets spell
            Evocation evocation = new Evocation(name,75,species,30,10,10,10,10,10,10);
            character = evocation;
            System.out.println("Known spells: "+evocation.getKnownSpells()); //shows known list of spells
            System.out.println("Cast a spell(1-"+evocation.getKnownSpells().size()+"): ");
            int spellChoice = scanner.nextInt();
            switch(spellChoice){ //casts spell of choice
                case 1:
                    evocation.fireBall();
                    break;
                case 2:
                    evocation.lightningBolt();
                    break;
                case 3:
                    evocation.iceStorm();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        if(speciesChoice==1){ //for human bonus
            character.increaseStrength(species.getStrengthBonus());
            character.increaseCharisma(species.getCharismaBonus());
        }
        else if(speciesChoice==2){ //for elf bonus
            character.decreaseStrength(species.getStrengthBonus());
            character.increaseDexterity(species.getDexterityBonus());
        }
        else if(speciesChoice==3){ //for dwarf bonus
            character.increaseConstitution(species.getConstitutionBonus());
            character.decreaseStrength(species.getStrengthBonus());
        }
        else if(speciesChoice==4){ //for goliath bonus
            character.increaseStrength(species.getStrengthBonus());
            character.decreaseCharisma(species.getCharismaBonus());
        }

        System.out.println("\n---Character Sheet---"); //prints off name species class and subclass
        System.out.println("Name: "+character.getName());
        System.out.println("Species: "+character.getSpecies().toString());
        System.out.println("Class: "+character.getClassName());
        System.out.println("Subclass: "+character.getSubClassName());

        System.out.println("\n---Stats---"); //prints off stats
        System.out.println("Health: "+character.getHealth());
        System.out.println("Speed: " + character.getSpeed());
        System.out.println("Strength: " + character.getStrength());
        System.out.println("Dexterity: " + character.getDexterity());
        System.out.println("Constitution: " + character.getConstitution());
        System.out.println("Intelligence: " + character.getIntelligence());
        System.out.println("Wisdom: " + character.getWisdom());
        System.out.println("Charisma: " + character.getCharisma());

        System.out.println("\n---Class Description---"); //character description
        System.out.println(character);

        System.out.println("\n---Core Power---"); //displays core power
        System.out.println(character.getCorePower());

        if(character.getSubClassName().equals("Eldritch Knight")){ //prints secondary for eldritch knight
            System.out.println("\n---Secondary Power---");
            System.out.println(character.getSecondaryPower());
        }
        else if(character.getSubClassName().equals("Battle Master")) { //prints secondary for battle master
            System.out.println("\n---Secondary Power---");
            System.out.println(character.getSecondaryPower());
        }
        else if(character.getSubClassName().equals("Conjuration")){ //prints secondary for conjuration
            System.out.println("\n---Secondary Power---");
            System.out.println(character.getSecondaryPower());
        }
        else{
            System.out.println("\n---Secondary Power---"); //prints secondary for evocation
            System.out.println(character.getSecondaryPower());
        }
    }
}
