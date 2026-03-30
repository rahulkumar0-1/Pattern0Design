public abstract class ToppingDecorator implements BasePizza {
    BasePizza basePizza;

    public ToppingDecorator(BasePizza obj) {
        this.basePizza = obj;
    }
}
