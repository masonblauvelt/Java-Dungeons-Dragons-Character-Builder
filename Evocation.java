import java.util.ArrayList;

public class Evocation extends Wizard implements Spells{ //uses spells and is subclass of wizard

    private ArrayList<String> knownSpells; //array list of known spells

    /**
     * constructor
     * @param Name
     * @param Health
     * @param species
     * @param Speed
     * @param Strength
     * @param Dexterity
     * @param Constitution
     * @param Intelligence
     * @param Wisdom
     * @param Charisma
     */
    public Evocation(String Name, int Health , Species species, int Speed, int Strength, int Dexterity, int Constitution, int Intelligence,int Wisdom, int Charisma){
        super(Name, Health, species, Speed, Strength, Dexterity, Constitution, Intelligence, Wisdom, Charisma); //gets fields from super class
        increaseConstitution(2); //increases constitution and wisdom
        increaseWisdom(1);

        knownSpells = new ArrayList<>(); //creates arraylist and adds the spells into it
        knownSpells.add("Fireball");
        knownSpells.add("Lightning Bolt");
        knownSpells.add("Ice Storm");
    }
    @Override
    public String getSubClassName(){
        return "Evocation";
    } //subclass name
    @Override
    public String getSecondaryPower(){ //gets second power
        return """
                Empowered Evocation
                Beginning at 10th level, you can add your Intelligence modifier (minimum of +1) to one damage roll of any wizard evocation spell that you cast.
                """;
    }
    @Override
    public String toString(){ //txt description
        return """
                Evocation
                You focus your study on magic that creates powerful elemental effects such as bitter cold, searing flame, rolling thunder, crackling lightning, and burning acid.
                Some evokers find employment in military forces, serving as artillery to blast enemy armies from afar.
                Others use their spectacular power to protect the weak, while some seek their own gain as bandits, adventurers, or aspiring tyrants.
                Subclass Bonus: +2 Constitution and +1 Wisdom.
                """;
    }

    @Override
    public void fireBall() { //for fireball spell
        System.out.println("Evocation casts fireball! Burns opponent.");
    }
    @Override
    public void lightningBolt(){ //for lightning bolt
        System.out.println("Evocation casts lightning bolt! Zaps opponent.");
    }
    @Override
    public void iceStorm(){ // for ice storm
        System.out.println("Evocation casts ice storm! Freezes opponent.");
    }
    @Override
    public void heal(){ //for heal
        System.out.println("Evocation casts heal! Heals teammate.");
    }
    @Override
    public void magicMissile(){ //for magic missile
        System.out.println("Evocation casts magic missile! Explodes opponent.");
    }
    public ArrayList<String> getKnownSpells(){ //gets known spells
        return new ArrayList<>(knownSpells);
    }

}
