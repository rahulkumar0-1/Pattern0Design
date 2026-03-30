public class ExtraVeggisPizza extends ToppingDecorator {
    public ExtraVeggisPizza(BasePizza obj) {
        super(obj);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() + " with Extra Veggis";
    }

    @Override
    public double getPrice() {
        return basePizza.getPrice() + 20;
    }
}
