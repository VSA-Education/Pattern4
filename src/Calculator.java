public class Calculator implements Calc{
    @Loggable(message = "Сложение двух чисел") // Включаем декоратор-логгер
    public int add(int a, int b) {
        return a + b;
    }

    // Этот метод без аннотации, логироваться не будет
    public int subtract(int a, int b) {
        return a - b;
    }
}
