public class ItalianPizza implements PizzaBuilderr {
    private int size;
    private String crust;
    private String sauce;
    private String topping;

    @Override
    public void setSize(int size){
        this.size = size;
    }
    @Override
    public void setCrust(String crust){
        this.crust = crust;
    }
    @Override
    public void setSauce(String sauce){
        this.sauce = sauce;
    }
    @Override
    public void setTopping(String topping){
        this.topping = topping;
    }
    @Override
    public Pizza build(){
        return new Pizza (size, crust, sauce, topping);
    }
}
