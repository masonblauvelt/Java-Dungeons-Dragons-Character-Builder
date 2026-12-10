public class Elf extends Species{

    @Override
    public int getStrengthBonus(){
        return 10;
    } //strength bonus
    @Override
    public int getDexterityBonus(){ //dexterity bonus
        return 2;
    }
    @Override
    public String toString() { //txt description
        return """
                Elf
                Created by the god Corellon, the first elves could change their forms at will.
                They lost this ability when Corellon cursed them for plotting with the deity Lolth, who tried and failed to usurp Corellon’s dominion.
                When Lolth was cast into the Abyss, most elves renounced her and earned Corellon’s forgiveness,
                but that which Corellon had taken from them was lost forever.
                Bonus: -10 Strength and +2 Dexterity.
                """;
    }
}
