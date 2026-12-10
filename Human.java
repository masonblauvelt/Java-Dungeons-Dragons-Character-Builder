public class Human extends Species{

    @Override
    public int getStrengthBonus(){
        return 1;
    } //gets strength bonus

    @Override
    public int getCharismaBonus(){ //gets charisma bonus
        return 1;
    }

    public String toString(){ //txt description
        return """
                Human
                Found throughout the multiverse, humans are as varied as they are numerous,
                and they endeavor to achieve as much as they can in the years they are given.
                Their ambition and resourcefulness are commended, respected, and feared on many worlds.
                Bonus: +1 Strength and +1 Charisma.
                """;
    }
}
