package products;
public abstract class Product{
    private String name;
    private double baseprice;
    
   public Product(String name , double baseprice){
        this.name=name;
        this.baseprice=baseprice;
    }
    public abstract double calculateFinalprice();
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public double getbaseprice(){
        return baseprice;
    }
    public void setbaseprice(double baseprice){
        if(baseprice>=0){
        this.baseprice=baseprice;

        }
    }
}


