package CreationalDesignPattern.FactoryPattern.CalculatorFactoryPattern;

class Multiplication extends Calculator {
    @Override
    public int calculate(int a, int b) {
        return a * b;
    }
}
