package factorymethod;

public class Client {

    private final Dish dish;

    public Client(DishFactory factory){
        this.dish = factory.createDish();
    }

    public void serve(){
        dish.cook();
    }

    public static void main(String[] args){
        Client kazakhDinner = new Client(new BeshbarmakFactory());
        kazakhDinner.serve();

        Client kazakhsDinner = new Client(new BauyrsaqFactory());
        kazakhsDinner.serve();
    }
}
