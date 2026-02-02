public class Greenhouse {
    public String name;
    public boolean sprinklersOn;
    public int numberOfFlowers;
    public static void main(String[] args) {
        Greenhouse greenhouse = new Greenhouse();
        Plant kimPlant = new Plant(3, "Orange", true);
        kimPlant.printInfo();
        Plant myPlant = new Plant(67, "sad green", false);
        myPlant.printInfo();
    }
    public Greenhouse(){
        System.out.println("Hello World! Good luck on your exams!");
        name = "Planting Parameters at the CSG";
        sprinklersOn = true;
        numberOfFlowers = 31;
        System.out.println("Welcome to " +name+ "! It is " +sprinklersOn+ " that we are watering plants right now. We have "+numberOfFlowers+ " flowers!");
        numberOfFlowers = 67;
        System.out.println("Welcome to " +name+ "! It is " +sprinklersOn+ " that we are watering plants right now. We have "+numberOfFlowers+ " flowers!");
        randomReplant();
        veggieOfTheDay("eggplant");
        countFlowers();
        changeTemperature();
        starTriangle(5);
        perimeterTriangle(7);
    }
    public void randomReplant(){
        int randomInt = (int) (Math.random() *15);
        System.out.println("We are replanting "+randomInt+ " vegetables today!");
    }
    public void veggieOfTheDay(String veggie){
        System.out.println("Today's chosen veggie is " +veggie+ ".");
    }
    public void countFlowers(){
        System.out.println();
        for(int x =2; x < 7; x = x+1){
            System.out.println(x);
        }
        System.out.println();
        for(int x= 20; x < 111; x = x +30){
            System.out.println(x);
        }
        System.out.println();
        for(int x = 8; x >= 0; x = x -1){
            System.out.print(" "+x+",");
        }

    }
    public void changeTemperature(){
        System.out.println();
        double randomNum;
        randomNum = Math.random();
        if (randomNum < 0.25){
            System.out.println("The temperature has decreased by 2 degrees");
        } else if (randomNum < 0.5) {
            System.out.println("The temperature has decreased by 1 degree");
        } else if (randomNum < 0.75) {
            System.out.println("The temperature has increased by 1 degree");
        }
        else {
            System.out.println("The temperature has increased by 2 degrees");
        }
    }
    public void starTriangle(int size){
        System.out.println();
         if (size <= 5){
             System.out.println("*");
             System.out.println("* *");
             System.out.println("* * *");
             System.out.println("* * * *");
             System.out.println("* * * * *");
             System.out.println();
         } else if (size <= 3) {
             System.out.println("*");
             System.out.println("* *");
             System.out.println("* * *");
             System.out.println();
         }
         else {
             System.out.println("*");
             System.out.println("* *");
             System.out.println("* * *");
             System.out.println("* * * *");
             System.out.println("* * * * *");
             System.out.println("* * * * * *");
             System.out.println("* * * * * * *");
             System.out.println();
         }
    }
    public void perimeterTriangle(int size){
        if (size <= 5){
            System.out.println();
            System.out.println("-");
            System.out.println("- -");
            System.out.println("- * -");
            System.out.println("- * * -");
            System.out.println("- - - - -");
            System.out.println();
        }
        else if (size <= 3) {
            System.out.println();
            System.out.println("-");
            System.out.println("- -");
            System.out.println("- - -");
            System.out.println();
        }
        else{
            System.out.println();
            System.out.println("-");
            System.out.println("- -");
            System.out.println("- * -");
            System.out.println("- * * -");
            System.out.println("- * * * -");
            System.out.println("- * * * * -");
            System.out.println("- - - - - - -");
            System.out.println();
        }
    }
}
