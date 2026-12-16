public class PetriTests {
    private static int passed=0, failed=0;
    private static void check(String name, boolean condition) {
        if (condition) {passed++; System.out.println("PASS " + name);}
        else {failed++; System.out.println("FAIL " + name);}
    }
    public static void main(String[] args) {
        Microbe m1 =new Microbe("Alpha", "E.coli", 60, 1.5);
        check("normal constructor fields", "Alpha".equals(m1.getName()) && "E.coli".equals(m1.getSpecies()) && m1.getEnergy() == 60 && m1.getSize() == 1.5 && m1.getGeneration() == 1 && m1.isAlive());
        m1.eat(25);
        check("normal eat and canDivide", m1.getEnergy() == 85 && m1.canDivide());
        Microbe d1 =m1.divide();
        check("normal divide parent and daughter", d1 != null && m1.getEnergy() == 42 && d1.getEnergy() == 42 && d1.getGeneration() == 2 && "Alpha-g2".equals(d1.getName()));
        PetriDish dish = new PetriDish("Lab", 5);
        dish.add(m1);
        dish.add(d1);
        dish.tick();
        check("normal dish tick and metabolism", dish.getTickNumber() == 1 && m1.getEnergy() == 37 && d1.getEnergy() == 37 && dish.countAlive() == 2);

        Microbe mZero = new Microbe("Zero", "Bacillus", 0, 0.5);
        check("boundary energy 0 alive on creation", mZero.isAlive() && mZero.getEnergy() == 0 && mZero.getSize() == 0.5);
        mZero.live();
        check("boundary live dies at 0", !mZero.isAlive() && mZero.getEnergy() == 0);
        Microbe mMax = new Microbe("Max", "Coccus", 80, 10.0);
        check("boundary canDivide at 80 and max size 10.0", mMax.canDivide() && mMax.metabolism() == 30);
        mMax.eat(50);
        check("boundary energy capped at 100", mMax.getEnergy() == 100);

        Microbe mBad = new Microbe("   ", null, -10, Double.NaN);
        check("invalid constructor defaults", "microbe".equals(mBad.getName()) && "unknown".equals(mBad.getSpecies()) && mBad.getEnergy() == 50 && mBad.getSize() == 1.0);
        check("invalid setters rejected", !mBad.setName("") && !mBad.setSize(10.1) && "microbe".equals(mBad.getName()) && mBad.getSize() == 1.0);
        check("invalid eat negative and overflow", !mBad.eat(-5) && mBad.eat(Integer.MAX_VALUE) && mBad.getEnergy() == 100);
        PetriDish badDish = new PetriDish("", 0);
        check("invalid dish defaults and null add", "dish".equals(badDish.getLabel()) && badDish.getCapacity() == 10 && !badDish.add(null) && badDish.get(0) == null);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}