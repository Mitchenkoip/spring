import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);

        HelloWorld h1 = applicationContext.getBean("helloworld", HelloWorld.class);
        HelloWorld h2 = applicationContext.getBean("helloworld", HelloWorld.class);
        System.out.println(h1.getMessage());
        System.out.println(h1 == h2);

        Cat c1 = applicationContext.getBean("cat", Cat.class);
        Cat c2 = applicationContext.getBean("cat", Cat.class);
        System.out.println(c1 == c2);
    }
}