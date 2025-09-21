package factorymethod;

public class BauyrsaqFactory implements DishFactory {
    @Override
    public Dish createDish() {
        return new Bauyrsaq();
    }
}
