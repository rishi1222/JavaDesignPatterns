package CreationalDesignPattern.FactoryPattern.CalculatorFactoryPattern;

class CalculatorFactory {

    public enum Type {ADD,
        SUBTRACT,
        MULTIPLY,
        DIVIDE
    }

    private CalculatorFactory() {
    }

    public static Calculator createCalculator(Type operation) {

        switch (operation) {
            case Type.ADD:
                Addition additionObject;
                additionObject = new Addition();
                return additionObject;
            case Type.SUBTRACT:
                Subtraction subtractionObject;
                subtractionObject = new Subtraction();
                return subtractionObject;
            case Type.MULTIPLY:
                Multiplication multiplicationObject;
                multiplicationObject = new Multiplication();
                return multiplicationObject;
            case Type.DIVIDE:
                Division divisionObject;
                divisionObject = new Division();
                return divisionObject;
            default:
                break;
        }

        return null;
    }

    public static void main(String[] args)
    {
        Calculator addition = CalculatorFactory.createCalculator(Type.ADD);
        IO.println(addition.calculate(3,4));
        Calculator subtraction = CalculatorFactory.createCalculator(Type.SUBTRACT);
        IO.println(subtraction.calculate(7,4));
        Calculator multiplication = CalculatorFactory.createCalculator(Type.MULTIPLY);
        IO.println(multiplication.calculate(2,5));
        Calculator division = CalculatorFactory.createCalculator(Type.DIVIDE);
        IO.println(division.calculate(6,3));
    }
}
