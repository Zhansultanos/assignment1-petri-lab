public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Test", 20);
        dish.add(new Microbe("Bobby", "E.coli", 90, 1.0));
        dish.add(new Microbe("Astana", "Hlopok", 5, 3.0));
        dish.add(new Microbe("Karaganda", "Virus", 55, 3.0));
        dish.add(new Microbe("Zhansultan", "Apex", 55, 10.0));
        dish.add(new Microbe("Baurzhan", "Apex", 55, 10.0));
        Microbe invalid = new Microbe("", "Apex", 505, -3);
        System.out.println("Invalid input -> " + invalid);
        dish.add(invalid);

        dish.tick();
        dish.printReport();
        dish.tick();
        dish.feedAll(25);
        dish.printReport();
        dish.tick();
        dish.printReport();
        dish.tick();
        dish.printReport();
        dish.removeDead();
        dish.tick();
        dish.printReport();
        dish.tick();
        dish.printReport();
        dish.tick();
        dish.removeDead();
        dish.printReport();
        dish.tick();
        dish.printReport();
        dish.tick();
        dish.printReport();
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + String.format("%.1f", dish.averageEnergy()));    }
}