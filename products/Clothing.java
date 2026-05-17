package products;
public class Clothing extends Product{
    private double discount= 10.00;
    public Clothing(String name , double baseprice){
        super(name, baseprice);

    }
@Override
public double calculateFinalprice(){
    double finalprice = getbaseprice() - getbaseprice() * discount;
     return finalprice <0?0:finalprice;
    }
}