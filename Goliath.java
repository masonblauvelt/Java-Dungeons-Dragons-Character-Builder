public class Goliath extends Species{

    @Override
    public int getStrengthBonus(){ //gets strength bonus
        return 15;
    }
    @Override
    public int getCharismaBonus(){ //gets charisma bonus
        return 2;

    }    @Override
    public String toString() { //txt description
    return """
            Goliath
            Towering over most folk, goliaths are distant descendants of giants.
            Each goliath bears the favors of the first giants—favors that manifest in various supernatural boons,
            including the ability to quickly grow and temporarily approach the height of goliaths’ gigantic kin.
            Bonus: +15 Strength and -2 Charisma.
            """;
    }
}
