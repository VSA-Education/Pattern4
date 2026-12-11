import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;

public class LoggingDecorator implements InvocationHandler {
    private final Object target; // Оригинальный объект, который мы декорируем

    private LoggingDecorator(Object target) {
        this.target = target;
    }

    // Удобный фабричный метод для оборачивания объекта в декоратор
    @SuppressWarnings("unchecked")
    public static <T> T wrap(T target, Class<T> interfaceType) {
        return (T) Proxy.newProxyInstance(
                interfaceType.getClassLoader(),
                new Class<?>[]{interfaceType},
                new LoggingDecorator(target)
        );
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        // Ищем реальный метод в целевом классе (а не в интерфейсе), чтобы считать с него аннотацию
        Method realMethod = target.getClass().getMethod(method.getName(), method.getParameterTypes());

        // Проверяем, помечен ли метод нашей аннотацией
        if (realMethod.isAnnotationPresent(Loggable.class)) {
            Loggable annotation = realMethod.getAnnotation(Loggable.class);

            System.out.println("--- [LOG] " + annotation.message() + " ---");
            System.out.println("Метод: " + method.getName());
            System.out.println("Аргументы: " + Arrays.toString(args));
        }

        // Вызываем оригинальный метод
        Object result = method.invoke(target, args);

        // При желании можно залогировать и результат
        if (realMethod.isAnnotationPresent(Loggable.class)) {
            System.out.println("Результат: " + result);
            System.out.println("-----------------------------------");
        }

        return result;
    }
}
