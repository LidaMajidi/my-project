package Agency;

public abstract class House {
    private int id;
    private double area;
    private int region;
    private User owner;
    private String status;
    private double price;
    private User tenant;


    public static final double BASE_PRICE_PER_METER = 10000;

    public static final String FOR_SALE = "FOR_SALE";
    public static final String FOR_RENT = "FOR_RENT";
    public static final String BOTH = "BOTH";
    public static final String SOLD = "SOLD";
    public static final String RENTED = "RENTED";



    public House(int  id, double area, int region, User owner, String status){
        this.id = id;
        this.area = area;
        this.region = region;
        this.owner = owner;
        this.status = status;
        this.price = calculatePrice();
    }

    public int getId(){
        return id;
    }
    public double getArea(){
        return area;
    }
    public int getRegion(){
        return region;
    }
    public User getOwner(){
        return owner;
    }
    public String getStatus(){
        return status;
    }
    public double getPrice(){
        return price;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public void setOwner(User owner){
        this.owner = owner;
    }
    public void setPrice(double price){
        this.price = price;
    }




    protected double getRegionCoefficient() {
        switch (region) {
            case 1: return 1.8;
            case 2: return 1.4;
            case 3: return 1.1;
            case 4: return 0.8;
            default: return 1.0;
        }
    }
    public abstract double calculatePrice();
    @Override
    public String toString(){
        return "ID: " + id + ",Area: "+ area +
                ",Region: "+ region + ",Price: "+ price +
                ",Status: " + status +
                ", Owner: " + (owner != null ? owner.getUsername() : "None");
    }

    public User getTenant(){
        return tenant;
    }
    public void setTenant(User tenant){
        this.tenant = tenant;
    }
}
