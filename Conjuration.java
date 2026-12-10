public class Conjuration extends Wizard{ //subclass of wizard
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
    public Conjuration(String Name, int Health , Species species, int Speed, int Strength, int Dexterity, int Constitution, int Intelligence,int Wisdom, int Charisma){
        super(Name, Health, species, Speed, Strength, Dexterity, Constitution, Intelligence, Wisdom, Charisma); //gets from super class
        increaseDexterity(2); //increases dexterity and constitution
        increaseConstitution(3);
    }
    @Override
    public String getSubClassName(){ //gets subclass name thet overrides
        return "Conjuration";
    }
    @Override
    public String getSecondaryPower(){ //overrides for secondary
        return """
                Focused Conjuration
                Beginning at 10th level, while you are concentrating on a conjuration spell,
                your concentration can't be broken as a result of taking damage.
                """;
    }
    @Override
    public String toString(){ //txt description
        return """ 
                Conjuration
                As a conjurer, you favor spells that produce objects and creatures out of thin air.
                You can conjure billowing clouds of killing fog or summon creatures from elsewhere to fight on your behalf.
                As your mastery grows, you learn spells of transportation and can teleport yourself across vast distances, even to other planes of existence, in an instant.
                Subclass Bonus: +2 Dexterity and +3 Constitution.
                """;
    }
}
