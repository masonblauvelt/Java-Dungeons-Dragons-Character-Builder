public abstract class Wizard extends Character{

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
    public Wizard(String Name, int Health , Species species, int Speed, int Strength, int Dexterity, int Constitution, int Intelligence,int Wisdom, int Charisma){
        super(Name, Health, species, Speed, Strength, Dexterity, Constitution, Intelligence, Wisdom, Charisma); //gets fields from super class

        increaseIntelligence(1); //increases intelligence and wisdom
        increaseWisdom(2);

    }

    @Override
    public String getClassName(){
        return "Wizard";
    } //gets class name
    @Override
    public String getCorePower(){ //gets core power and description
        return """
                Arcane Recovery
                You have learned to regain some of your magical energy by studying your spellbook.
                Once per day when you finish a short rest, you can choose expended spell slots to recover.
                The spell slots can have a combined level that is equal to or less than half your wizard level (rounded up), and none of the slots can be 6th level or higher.
                """;
    }
    @Override
    public String toString() { //txt description
        return """
                Wizards are supreme magic-users, defined and united as a class by the spells they cast.
                Drawing on the subtle weave of magic that permeates the cosmos,
                wizards cast spells of explosive fire, arcing lightning, subtle deception, brute-force mind control, and much more.
                Gain +1 Intelligence & +2 Wisdom.
                """;
    }
}
