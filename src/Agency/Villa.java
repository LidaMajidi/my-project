package Agency;

public class Villa extends House {

    private double yardArea;
    private int floors;


    public static final double YARD_PRICE_PER_METER = 3000;
    public static final double FLOOR_PREMIUM = 50000;

    public Villa(int id,
                 double area,
                 int region,
                 User owner,
                 String status,
                 double yardArea, int floors) {

        super(id, area, region, owner, status);

        this.yardArea = yardArea;
        this.floors = floors;
        setPrice(calculatePrice());

    }
    public double getYardArea(){
        return yardArea;
    }

    public int getFloors(){
        return floors;
    }

    @Override
    public double calculatePrice() {
        double basePrice = getArea()*BASE_PRICE_PER_METER*getRegionCoefficient();
        return basePrice + (yardArea*YARD_PRICE_PER_METER)+ (floors*FLOOR_PREMIUM);
    }
    @Override
    public String toString(){
        return super.toString() + ", yard area: " + yardArea + ",Floors: " + floors + ", Type:  Villa";

    }
}
