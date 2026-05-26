package Agency;

public class Contract {

    private int id;
    private House house;
    private User tenant;
    private User owner;
    private double rentAmount;
    private String startDate;
    private String status;

    public Contract(int id, House house, User tenant,
                    User owner, double rentAmount,
                    String startDate, String status) {

        this.id = id;
        this.house = house;
        this.tenant = tenant;
        this.owner = owner;
        this.rentAmount = rentAmount;
        this.startDate = startDate;
        this.status = status;
    }

    // Getters

    public int getId() {
        return id;
    }

    public House getHouse() {
        return house;
    }

    public User getTenant() {
        return tenant;
    }

    public User getOwner() {
        return owner;
    }

    public double getRentAmount() {
        return rentAmount;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getStatus() {
        return status;
    }

    // Setter

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Contract ID: " + id +
                "\nHouse ID: " + house.getId() +
                "\nTenant: " + tenant.getUsername() +
                "\nOwner: " + owner.getUsername() +
                "\nMonthly Rent: " + rentAmount +
                "\nStart Date: " + startDate +
                "\nStatus: " + status;
    }
}
