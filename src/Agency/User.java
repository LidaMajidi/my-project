package Agency;
import java.util.ArrayList;

public class User {
    private int Id;
    private String username;
    private String password;
    private double budget;
    private ArrayList<House> ownedHouses = new ArrayList<>();
    private ArrayList<House> rentedHouses = new ArrayList<>();


    public User(int Id, String username, String password, double budget){
        this.Id = Id;
        this. username = username;
        this.password = password;
        this.budget = budget;
    }

    public String getUsername(){
        return username;    }
    public String getPassword(){
        return password;
    }
    public int getId(){
        return Id;
    }
    public double getBudget(){
        return budget;
    }
    public void setBudget(double budget){
        this.budget = budget;

    }
    public ArrayList<House> getOwnedHouses(){
        return ownedHouses;
    }

    public ArrayList<House> getRentedHouses(){
        return rentedHouses;
    }
    public void addOwnedHouse(House house){
        ownedHouses.add(house);
    }

    public void addRentedHouse(House house){
        rentedHouses.add(house);
    }


}
