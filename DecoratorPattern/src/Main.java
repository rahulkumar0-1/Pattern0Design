
void main() {
    BasePizza pizza = new PlainPizza();
    pizza = new ExtraChessePizza(pizza);
    pizza = new ExtraVeggisPizza(pizza);
    pizza = new ExtraMashuroomPizza(pizza);
    System.out.println(pizza.getDescription() + " of Price " + pizza.getPrice());
    BasePizza pizza1 = new FormHousePizza();
    pizza1 = new ExtraChessePizza(pizza1);
    System.out.println(pizza1.getDescription() + " of Price " + pizza1.getPrice());
}
