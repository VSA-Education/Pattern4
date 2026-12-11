//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {
        // 1. Создаем обычный объект
        Calc rawCalculator = new Calculator();

        // 2. Оборачиваем его в наш декоратор
        Calc calculator = LoggingDecorator.wrap(rawCalculator, Calc.class);

        // 3. Вызываем методы
        calculator.add(5, 10);       // Сработает логгер
        calculator.subtract(10, 3);  // Выполнится тихо, без логов
    }
}