public class ExtraChessePizza extends ToppingDecorator{
    public ExtraChessePizza(BasePizza obj) {
        super(obj);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() + " with Extra Cheese";
    }

    @Override
    public double getPrice() {
        return basePizza.getPrice() + 10;
    }
}
