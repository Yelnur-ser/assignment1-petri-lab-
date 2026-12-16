public class Main {
    public static void main(String[] args) {
      Microbe smple = new Microbe("", "E.coli", 500, -3);
      System.out.println(smple);
    PetriDish dish =new  PetriDish("dish a", 14);
    dish.add(new Microbe("Yelnur","E.coli", 70,  0.7));
    dish.add(new Microbe("Adam","secci",  40,  1.5));
    dish.add(new Microbe("Ben","secci", 50, 1));
    dish.add(new Microbe("Claude","secci", 50,  1.5));
    dish.add(new Microbe("Dean","E.coli", 70,  0.7));
    dish.printReport();
    for (int i =0 ; i<8;i++){
        if(i<3)
        dish.feedAll(30);
        else
            dish.tick();
        dish.printReport();
        dish.removeDead();
    }
    System.out.println(dish);
    System.out.println(dish.strongest());
    System.out.println(dish.averageEnergy());
    }
}
