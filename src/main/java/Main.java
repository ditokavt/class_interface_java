import org.apache.log4j.Logger;



public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getLogger(Main.class);

        Shape circle = new Circle(10);
        Shape rectangle = new Rectangle(10, 15);
        Shape cylinder = new Cylinder(8, 12);
        Shape cone = new Cone(6, 12, 4);

        logger.info("cicrle are is: " + circle.CalculateArea());
        logger.info("rectangle are is: " + rectangle.CalculateArea());
        logger.info("cylinder are is: " + cylinder.CalculateArea());
        logger.info("cone are is: " + cone.CalculateArea());

        Animal dog =  new Dog();
        Animal cat = new Cat();
        logger.info("dog says: " + dog.Sound());
        logger.info("cat says: " + cat.Sound());

        Operation operation = new Operationlmpl();
        logger.info("sum is: " + operation.Sum(10, 20));
        logger.info("Difference is: " + operation.Difference(40, 2));
        logger.info("divide is: " + operation.divide(10, 20));
        logger.info("multipy is: " + operation.multipy(10, 20));

    }



}
