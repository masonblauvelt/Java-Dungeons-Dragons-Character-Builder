public abstract class Species {//parent class

    public int getHealthBonus() {
        return 0;
    }
//all are override methods
    public int getSpeedBonus() {
        return 0;
    }

    public int getStrengthBonus() {
        return 0;
    }

    public int getDexterityBonus() {
        return 0;
    }

    public int getConstitutionBonus() {
        return 0;
    }

    public int getIntelligenceBonus() {
        return 0;
    }

    public int getWisdomBonus() {
        return 0;
    }

    public int getCharismaBonus() {
        return 0;
    }

    @Override
    public abstract String toString();

}
