public class Pizza {
    private final int size;
    private final String crust;
    private final String sauce;
    private final  String topping;

    Pizza(int size, String crust, String sauce, String topping) {
        this.size = size;
        this.crust = crust;
        this.sauce = sauce;
        this.topping = topping;
    }

    public int getSize(){
        return size;
    }
    public String getCrust(){
        return crust;
    }
    public String getSauce(){
        return sauce;
    }
    public String getTopping(){
        return topping;
    }


    @Override
    public String toString() {
        return "Pizza: Size=" + size + ", Crust=" + crust + ", Sauce= " + sauce + " , Topping=" + topping + ". ";
    }
}
