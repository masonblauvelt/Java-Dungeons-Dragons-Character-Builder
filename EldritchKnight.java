
public class EldritchKnight extends Fighter{ //subclass of fighter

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
    public EldritchKnight(String Name, int Health , Species species, int Speed, int Strength, int Dexterity, int Constitution, int Intelligence,int Wisdom, int Charisma){
        super(Name, Health, species, Speed, Strength, Dexterity, Constitution, Intelligence, Wisdom, Charisma); //gets fields from fighter
        increaseWisdom(1);
        increaseConstitution(2);
    }

    @Override
    public String getSubClassName(){
        return "Eldritch Knight";
    } //subclass name

    @Override
    public String getSecondaryPower(){ //gets second power
        return """
                Arcane Charge
                At 15th level, you gain the ability to teleport up to 30 feet to an unoccupied space you can see when you use your Action Surge.
                You can teleport before or after the additional action.
                """;
    }
    @Override
    public String toString(){ //txt description
        return """
                Eldritch Knight
                The archetypal Eldritch Knight combines the martial mastery common to all fighters with a careful study of magic.
                Eldritch Knights use magical techniques similar to those practiced by wizards.
                They focus their study on two of the eight schools of magic: abjuration and evocation.
                Abjuration spells grant an Eldritch Knight additional protection in battle, and evocation spells deal damage to many foes at once, extending the fighter's reach in combat.
                These knights learn a comparatively small number of spells, committing them to memory instead of keeping them in a spellbook.
                Subclass Bonus: +1 Wisdom and +2 Constitution.
                """;

    }

}
