
public abstract class Fighter extends Character{ //extends character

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
    public Fighter(String Name, int Health , Species species, int Speed, int Strength, int Dexterity, int Constitution, int Intelligence,int Wisdom, int Charisma){
        super(Name, Health, species, Speed, Strength, Dexterity, Constitution, Intelligence, Wisdom, Charisma); //gets super classes fields

        increaseStrength(2); //increases strength and constitution
        increaseConstitution(1);
    }
@Override
    public String getClassName(){ //gets class name
        return "Fighter";
    }
@Override
    public String getCorePower(){ //gets core power
        return """
                Action Surge
                Starting at 2nd level, you can push yourself beyond your normal limits for a moment.
                On your turn, you can take one additional action.
                """;
    }

    @Override
    public String toString() { //txt description
        return """
                Fighters share an unparalleled mastery with weapons and armor,
                and a thorough knowledge of the skills of combat.
                They are well acquainted with death, both meting it out and staring it defiantly in the face.
                Gain +2 Strength & +1 Constitution.
                """;
    }
}
