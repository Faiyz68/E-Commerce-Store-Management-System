package products;
public class Electronics extends Product{
 private double taxrate=0.15;
 public Electronics(   String name , double baseprice){
    super(name,baseprice);

 }
 @Override
 public double calculateFinalprice(){
    return getbaseprice() + (getbaseprice()*taxrate);
 }
}