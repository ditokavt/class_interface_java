public class Operationlmpl implements Operation{

    @Override
    public int Sum(int number1, int number2) {
        return number1+number2;
    }

    @Override
    public int Difference(int number1, int number2) {
        return number1-number2;
    }

    @Override
    public double divide(int number1, int number2) {
        return number1/number2;
    }

    @Override
    public int multipy(int number1, int number2) {
        return number1*number2;
    }
}
