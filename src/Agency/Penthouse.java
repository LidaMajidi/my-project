package Agency;

public class Penthouse extends House {

    private double terraceArea;

    public static final double LUXURY_COEFFICIENT = 1.5;
    public static final double TERRACE_PRICE_PER_METER = 4000;

    public Penthouse(int id, double area, int region, User owner, String status,
                     double terraceArea) {

        super(id, area, region, owner, status);

        this.terraceArea = terraceArea;

        setPrice(calculatePrice());
    }

    @Override
    public double calculatePrice() {

        double basePrice =
                getArea() * BASE_PRICE_PER_METER * getRegionCoefficient();

        return basePrice * LUXURY_COEFFICIENT
                + (terraceArea * TERRACE_PRICE_PER_METER);
    }
    public double getTerraceArea(){
        return terraceArea;
    }


    @Override
    public String toString() {
        return super.toString()
                + ", TerraceArea: " + terraceArea
                + ", Type: Penthouse";
    }
}
