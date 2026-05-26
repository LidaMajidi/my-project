package Agency;

public class Appartment extends House {

    private int bedrooms;
    private int floor;

    public Appartment(int id, double area, int region, User owner, String status,
                     int bedrooms, int floor) {

        super(id, area, region, owner, status);

        this.bedrooms = bedrooms;
        this.floor = floor;

        setPrice(calculatePrice());
    }

    @Override
    public double calculatePrice() {

        double basePrice =
                getArea() * BASE_PRICE_PER_METER * getRegionCoefficient();

        return basePrice
                * (1 + 0.03 * bedrooms)
                * (1 + 0.01 * floor);
    }
    public int getBedrooms(){
        return bedrooms;
    }

    public int getFloor(){
        return floor;
    }


    @Override
    public String toString() {
        return super.toString()
                + ", Bedrooms: " + bedrooms
                + ", Floor: " + floor
                + ", Type: Apartment";
    }
}
