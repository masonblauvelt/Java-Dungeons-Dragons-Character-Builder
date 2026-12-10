public class BattleMaster extends Fighter{//extends fighter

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
    public BattleMaster(String Name, int Health , Species species, int Speed, int Strength, int Dexterity, int Constitution, int Intelligence,int Wisdom, int Charisma){
        super(Name, Health, species, Speed, Strength, Dexterity, Constitution, Intelligence, Wisdom, Charisma); //gets fields from super class
        increaseIntelligence(2);
        increaseStrength(3);
    }

    @Override
    public String getSubClassName(){
        return "BattleMaster";
    }//subclass name

    @Override
    public String getSecondaryPower(){ //secondary power
        return """
                Student of War
                At 3rd level, you gain proficiency with one type of artisan's tools of your choice.
                """;
    }
    @Override
    public String toString() { //txt description
        return """
                Battle Master
                Those who emulate the archetypal Battle Master employ martial techniques passed down through generations.
                To a Battle Master, combat is an academic field, sometimes including subjects beyond battle such as weaponsmithing and calligraphy.
                Not every fighter absorbs the lessons of history, theory, and artistry that are reflected in the Battle Master archetype,
                but those who do are well-rounded fighters of great skill and knowledge.
                Subclass Bonus: +2 Intelligence and +3 Strength.
                """;
    }
}
