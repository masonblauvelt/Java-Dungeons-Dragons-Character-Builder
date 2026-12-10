public class Dwarf extends Species{

    @Override
    public int getStrengthBonus(){
        return 10;
    } //removes strength bonus
    @Override
    public int getConstitutionBonus(){ //gets constitution bonus
        return 2;
    }
    @Override
    public String toString() { //txt description
        return """
                Dwarf
                Dwarves were raised from the earth in the elder days by a deity of the forge. Called by various names on different worlds—Moradin, Reorx, and others—that god gave dwarves an affinity for stone and metal and for living underground.
                The god also made them resilient like the mountains, with a life span of about 350 years.
                Bonus: -10 Strength and +2 Constitution.
                """;
    }
}
