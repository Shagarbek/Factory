package factorymethod;

public class BeshbarmakFactory implements DishFactory {
    @Override
    public Dish createDish() {
        return new Beshbarmak();
    }
}
