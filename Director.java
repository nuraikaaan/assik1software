public class Director {
    public Pizza ClassicPizza(PizzaBuilderr builder){
        builder.setSize(25);
        builder.setCrust("Thick");
        builder.setSauce("Tomato");
        builder.setTopping("Cheese");
        return builder.build();
    }

    public Pizza BBQPizza(PizzaBuilderr builder){
        builder.setSize(30);
        builder.setCrust("Thin");
        builder.setSauce("BBQ");
        builder.setTopping("Chicken");
        return builder.build();
    }
}