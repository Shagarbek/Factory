package factorymethod;
// as u can see here concrete product is Beshbarmalk
public class Beshbarmak implements Dish {
    @Override
    public void cook() {
        System.out.println("we are cooking a traditional Kazakh dish - Beshbarmak");
    }
}
