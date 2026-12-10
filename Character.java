
public abstract class Character {
    private String Name;
    private int Health;
    private Species species;
    private int Speed; //fields
    private int Strength;
    private int Dexterity;
    private int Constitution;
    private int Intelligence;
    private int Wisdom;
    private int Charisma;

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
    public Character(String Name, int Health , Species species, int Speed, int Strength, int Dexterity, int Constitution, int Intelligence,
int Wisdom, int Charisma){
    this.Name=Name;
    this.Health=Health;
    this.species=species;
    this.Speed=Speed;
    this.Strength=Strength;
    this.Dexterity=Dexterity;
    this.Constitution=Constitution;
    this.Intelligence=Intelligence;
    this.Wisdom=Wisdom;
    this.Charisma=Charisma;
}
//getters and setters
    public String getName() {
            return Name;
    }

    public int getHealth() {
        return Health;
    }

    public Species getSpecies(){
        return species;
    }

    public int getSpeed() {
        return Speed;
    }

    public int getStrength(){
        return Strength;
    }

    public int getDexterity() {
        return Dexterity;
    }

    public int getConstitution() {
        return Constitution;
    }

    public int getIntelligence() {
        return Intelligence;
    }

    public int getWisdom() {
        return Wisdom;
    }

    public int getCharisma() {
        return Charisma;
    }
    //for increasing stats
    public void increaseStrength(int amount){
        Strength+=amount;
    }
    public void increaseDexterity(int amount){
        Dexterity+=amount;
    }
    public void increaseConstitution(int amount){
        Constitution+=amount;
    }
    public void increaseIntelligence(int amount){
        Intelligence+=amount;
    }
    public void increaseWisdom(int amount){
        Wisdom+=amount;
    }
    public void increaseCharisma(int amount){
        Charisma+=amount;
    }
    //for decreasing stats
    public void decreaseStrength(int amount){
        Strength-=amount;
    }
    public void decreaseDexterity(int amount){
        Dexterity-=amount;
    }
    public void decreaseConstitution(int amount){
        Constitution-=amount;
    }
    public void decreaseIntelligence(int amount){
        Intelligence-=amount;
    }
    public void decreaseWisdom(int amount){
        Wisdom-=amount;
    }
    public void decreaseCharisma(int amount){
        Charisma-=amount;
    }
//abstract methods
    public abstract String getClassName();

    public abstract String getSubClassName();

    public abstract String getCorePower();

    public abstract String getSecondaryPower();

    public abstract String toString();

}
