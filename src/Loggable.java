import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME) // Важно: аннотация должна быть доступна во время выполнения программы
@Target(ElementType.METHOD)           // Аннотацию можно вешать только на методы
public @interface Loggable {
    String message() default "Вызов метода"; // Необязательный параметр для описания
}
