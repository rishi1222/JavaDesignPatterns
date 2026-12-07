package CreationalDesignPattern.FactoryPattern.CalculatorFactoryPattern;

class Division extends Calculator {
    @Override
    public int calculate(int a, int b) {
        return a/b;
    }
}
