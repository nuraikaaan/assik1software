public class Main{
    public static void main(String[] args){
        Director director = new Director();
        PizzaBuilderr builder = new ItalianPizza();
        Pizza classic = director.ClassicPizza(builder);
        System.out.println(classic);

        Pizza bbq = director.BBQPizza(builder);
        System.out.println(bbq);
    }
}