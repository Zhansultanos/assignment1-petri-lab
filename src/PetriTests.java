public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;;

    private static void check(String name, boolean condition) {
        if (condition == true) {
            passed = passed + 1;
            System.out.println("PASS " + name);
        } else {
            failed = failed + 1;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Microbe full = new Microbe("Boyy", "E.coli", 95, 1.0);
        full.eat(50);
        check("energy max at hunred", full.getEnergy() == 100);


        PetriDish dish = new PetriDish("Test", 5);
        boolean result = dish.add(null);

        check("add(null) return false", result == false);
        check("count still 0", dish.getCount() == 0);

        PetriDish d = new PetriDish("Lab", 5);
        d.add(new Microbe("Big", "virus", 5, 3.0));
        d.add(new Microbe("Small", "E.coli", 50, 1.0));
        d.tick();

        int removed = d.removeDead();

        check("removeDead removes 1", removed == 1);
        check("survivor moved to slwot 0", d.get(0).getName().equals("Small"));
        check("old slot is now empty", d.get(1) == null);

        Microbe smallboyy = new Microbe("smallboyy", "virus", 50, 0.5);
        check("size 0.5 is not giving error", smallboyy.getSize() == 0.5);

        Microbe veryenergetic = new Microbe("energetic", "E.coli", 500, 1.0);
        check("energy 500 becomes 50", veryenergetic.getEnergy() == 50);
        Microbe Division = new Microbe("VeryDivisive", "virus", 80, 0.5);
        check("can divide", Division.canDivide()==true);
        Microbe nantest = new Microbe("testaburger", "virus", 85, 0.5);
        boolean nanRes = nantest.setSize(Double.NaN);
        check("setSize Nan is false", nanRes==false);



        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}
