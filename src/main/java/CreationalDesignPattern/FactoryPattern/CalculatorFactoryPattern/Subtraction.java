package CreationalDesignPattern.FactoryPattern.CalculatorFactoryPattern;

class Subtraction extends Calculator {
    @Override
    public int calculate(int a, int b) {
        return a - b ;
    }
}