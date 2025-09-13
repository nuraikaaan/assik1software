public interface PizzaBuilderr {
    void setSize(int size);
    void setCrust(String crust);
    void setSauce(String sauce);
    void setTopping(String topping);
    Pizza build();
}
