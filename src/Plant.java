public class Plant {
    public int numWeeksOld;
    public String color;
    public boolean isEdible;
    public Plant(int pnumWeeksOld,String pcolor, boolean pIsEdible){
        numWeeksOld = pnumWeeksOld;
        color = pcolor;
        isEdible = pIsEdible;
    }
    public void printInfo(){
        System.out.println("This is a fun little plant that you should definitely buy, it is "+numWeeksOld+ " weeks old, is a strange "+color+ " color, and it is "+isEdible+ " that it is edible.");
    }
}
