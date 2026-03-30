public class ExtraMashuroomPizza extends ToppingDecorator{
    public ExtraMashuroomPizza(BasePizza obj) {
        super(obj);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() +" with Extra Mashroom";
    }

    @Override
    public double getPrice() {
        return basePizza.getPrice() + 30;
    }
}
