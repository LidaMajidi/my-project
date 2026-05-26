package Agency;

import java.util.*;
import java.io.*;

public class Agency {

    private ArrayList<House> houses = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Contract> contracts = new ArrayList<>();

    public int generateHouseId(){
        int max = 0;

        for(House h : houses){
            if(h.getId() > max){
                max = h.getId();
            }
        }

        return max + 1;
    }

    // ================= USERS =================

    public int getUsersCount(){
        return users.size();
    }

    public void registerUser(User user){
        users.add(user);
        saveUsers();
    }

    public User login(String username,String password){

        for(User u:users){

            if(u.getUsername().equals(username) &&
                    u.getPassword().equals(password)){
                return u;
            }

        }

        return null;
    }

    public void saveUsers(){

        try{

            PrintWriter writer = new PrintWriter("users.txt");

            for(User u:users){

                writer.println(
                        u.getId()+","+
                                u.getUsername()+","+
                                u.getPassword()+","+
                                u.getBudget()
                );

            }

            writer.close();

        }catch(Exception e){
            System.out.println("Error saving users. ");
        }
    }

    public void loadUsers(){

        users.clear();

        try{

            File file = new File("users.txt");
            if(!file.exists()) return;

            Scanner sc = new Scanner(file);

            while(sc.hasNextLine()){

                String[] data = sc.nextLine().split(",");

                int id = Integer.parseInt(data[0]);
                String username = data[1];
                String password = data[2];
                double budget = Double.parseDouble(data[3]);

                users.add(new User(id,username,password,budget));
            }

            sc.close();

        }catch(Exception e){
            System.out.println("Error loading users.");
        }
    }


    // ================= HOUSES =================

    public void addHouse(House house){

        houses.add(house);
        house.getOwner().addOwnedHouse(house);


        saveHouses();

        System.out.println("House has been registered. Price:  " + house.getPrice());
    }


    public void showFilteredHouses(String statusFilter){

        if(houses.isEmpty()){
            System.out.println("No house has been registered. ");
            return;
        }

        for(House h:houses){

            if(statusFilter.equals("ALL")
                    || h.getStatus().equals(statusFilter)
                    || h.getStatus().equals(House.BOTH)){

                System.out.println(
                        "ID: "+h.getId()+
                                " Region: "+h.getRegion()+
                                " Area: "+h.getArea()+
                                " Price: "+h.getPrice()+
                                " Owner: "+ (h.getOwner()!=null ? h.getOwner().getUsername() : "Agency") +
                                " Status: "+h.getStatus()
                );

            }

        }
    }


    public House findHouseById(int id){

        for(House h:houses){
            if(h.getId()==id){
                return h;
            }
        }

        return null;
    }


    public void showHouseDetails(int id){

        House h = findHouseById(id);

        if(h == null){
            System.out.println("House has not been found!");
            return;
        }

        double rent = h.getPrice() * 0.004;
        System.out.println("Monthly Rent: " + rent);


        System.out.println("ID: " + h.getId());
        System.out.println("Region: " + h.getRegion());
        System.out.println("Area: " + h.getArea());
        System.out.println("Price: " + h.getPrice());
        System.out.println("Status: " + h.getStatus());

        if(h.getOwner() != null){
            System.out.println("Owner: " + h.getOwner().getUsername());
        }

        if(h.getTenant() != null){
            System.out.println("Tenant: " + h.getTenant().getUsername());
        }
    }


    public void buyHouse(User buyer,int houseId){

        House house = findHouseById(houseId);

        if(house==null){
            System.out.println("House has not been found!");
            return;
        }

        if(!(house.getStatus().equals(House.FOR_SALE)
                || house.getStatus().equals(House.BOTH))){
            System.out.println("House is not available to buy.");
            return;
        }

        double price = house.getPrice();

        if(buyer.getBudget() < price){
            System.out.println("Your Budget is not enough. ");
            return;
        }

        buyer.setBudget(buyer.getBudget() - price);

        house.setOwner(buyer);
        buyer.addOwnedHouse(house);

        house.setStatus(House.SOLD);

        saveUsers();
        saveHouses();

        System.out.println("House is bought.");
    }


    public void rentHouse(User tenant, int houseId, String startDate){

        House house = findHouseById(houseId);

        if(house == null){
            System.out.println("House not found.");
            return;
        }

        if(!(house.getStatus().equals(House.FOR_RENT) ||
                house.getStatus().equals(House.BOTH))){
            System.out.println("House is not available for rent.");
            return;
        }

        if(house.getTenant() != null){
            System.out.println("House has already been rented.");
            return;
        }

        if(house.getOwner() == tenant){
            System.out.println("You can't rent your own house.");
            return;
        }

        double rent = house.getPrice() * 0.004;

        System.out.println("Monthly rent for this house: " + rent);

        User owner = house.getOwner();

        Contract contract = new Contract(
                contracts.size()+1,
                house,
                tenant,
                owner,
                rent,
                startDate,
                "Active"
        );

        contracts.add(contract);

        house.setTenant(tenant);
        tenant.addRentedHouse(house);
        house.setStatus(House.RENTED);

        saveContracts();
        saveHouses();

        System.out.println("House has been rented successfully.");
    }




    public void saveHouses(){

        try{

            PrintWriter writer = new PrintWriter("houses.txt");

            for(House h:houses){

                if(h instanceof Appartment){

                    Appartment a = (Appartment) h;

                    writer.println(
                            "Apartment,"+
                                    a.getId()+","+
                                    a.getArea()+","+
                                    a.getRegion()+","+
                                    a.getOwner().getId()+","+
                                    a.getStatus()+","+
                                    a.getBedrooms()+","+
                                    a.getFloor()
                    );

                }

                else if(h instanceof Villa){

                    Villa v = (Villa) h;

                    writer.println(
                            "Villa,"+
                                    v.getId()+","+
                                    v.getArea()+","+
                                    v.getRegion()+","+
                                    v.getOwner().getId()+","+
                                    v.getStatus()+","+
                                    v.getYardArea()+","+
                                    v.getFloors()
                    );

                }

                else if(h instanceof Penthouse){

                    Penthouse p = (Penthouse) h;

                    writer.println(
                            "Penthouse,"+
                                    p.getId()+","+
                                    p.getArea()+","+
                                    p.getRegion()+","+
                                    p.getOwner().getId()+","+
                                    p.getStatus()+","+
                                    p.getTerraceArea()
                    );

                }

            }

            writer.close();

        }catch(Exception e){
            System.out.println("خطا در ذخیره خانه ها");
        }
    }


    public void loadHouses(){

        houses.clear();

        try{

            File file = new File("houses.txt");
            if(!file.exists()) return;

            Scanner sc = new Scanner(file);

            while(sc.hasNextLine()){

                String[] data = sc.nextLine().split(",");

                String type = data[0];
                int id = Integer.parseInt(data[1]);
                double area = Double.parseDouble(data[2]);
                int region = Integer.parseInt(data[3]);
                int ownerId = Integer.parseInt(data[4]);
                String status = data[5];

                User owner = null;

                for(User u:users){
                    if(u.getId()==ownerId){
                        owner = u;
                        break;
                    }
                }

                if(owner == null) continue;

                if(type.equals("Apartment")){

                    int bedrooms = Integer.parseInt(data[6]);
                    int floor = Integer.parseInt(data[7]);

                    houses.add(
                            new Appartment(id,area,region,owner,status,bedrooms,floor)
                    );
                }

                else if(type.equals("Villa")){

                    double yardArea = Double.parseDouble(data[6]);
                    int floors = Integer.parseInt(data[7]);

                    houses.add(
                            new Villa(id,area,region,owner,status,yardArea,floors)
                    );
                }

                else if(type.equals("Penthouse")){

                    double terrace = Double.parseDouble(data[6]);

                    houses.add(
                            new Penthouse(id,area,region,owner,status,terrace)
                    );
                }

            }

            sc.close();

        }catch(Exception e){
            System.out.println("Error in loading houses.");
        }
    }

    public void sellHouseToAgency(User owner, int houseId){

        House house = findHouseById(houseId);

        if(house == null){
            System.out.println("House not found.");
            return;
        }

        if(house.getOwner() != owner){
            System.out.println("This house doesn't belong to you.");
            return;
        }

        double price = house.getPrice() * 0.9;

        owner.setBudget(owner.getBudget() + price);

        house.setOwner(null);
        house.setStatus(House.FOR_SALE);

        saveUsers();
        saveHouses();

        System.out.println("The house with price:  " + price + " has been sold to agency.");
    }



    // ================= CONTRACTS =================

    public void showContracts(){

        if(contracts.isEmpty()){
            System.out.println("There's no contract.");
            return;
        }

        for(Contract c:contracts){
            System.out.println(c);
        }
    }


    public void saveContracts(){

        try{

            PrintWriter writer = new PrintWriter("contracts.txt");

            for(Contract c:contracts){

                writer.println(
                        c.getId()+","+
                                c.getHouse().getId()+","+
                                c.getTenant().getId()+","+
                                (c.getOwner()!=null ? c.getOwner().getId() : -1) +","+
                                c.getRentAmount()+","+
                                c.getStartDate()+","+
                                c.getStatus()
                );

            }

            writer.close();

        }catch(Exception e){
            System.out.println("Error saving contracts. ");
        }
    }


    public void loadContracts(){

        contracts.clear();

        try{

            File file = new File("contracts.txt");
            if(!file.exists()) return;

            Scanner sc = new Scanner(file);

            while(sc.hasNextLine()){

                String[] data = sc.nextLine().split(",");

                int id = Integer.parseInt(data[0]);
                int houseId = Integer.parseInt(data[1]);
                int tenantId = Integer.parseInt(data[2]);
                int ownerId = Integer.parseInt(data[3]);
                double rent = Double.parseDouble(data[4]);
                String start = data[5];
                String status = data[6];

                House house = findHouseById(houseId);

                User tenant = null;
                User owner = null;

                for(User u:users){

                    if(u.getId()==tenantId)
                        tenant = u;

                    if(u.getId()==ownerId)
                        owner = u;

                }

                if(house!=null && tenant!=null && owner!=null){

                    contracts.add(
                            new Contract(id,house,tenant,owner,rent,start,status)
                    );

                }

            }

            sc.close();

        }catch(Exception e){
            System.out.println("Error loading contracts.");
        }
    }


    public Contract findContractById(int id){

        for(Contract c : contracts){
            if(c.getId() == id){
                return c;
            }
        }

        return null;
    }


    public void cancelContract(int id){

        Contract c = findContractById(id);

        if(c == null){
            System.out.println("Contract is not found. ");
            return;
        }

        double penalty = c.getRentAmount() * 2;

        User tenant = c.getTenant();

        if(tenant.getBudget() < penalty){
            System.out.println("The tenant does not have enough funds to pay the penalty.");
            return;
        }

        tenant.setBudget(tenant.getBudget() - penalty);

        c.setStatus("Canceled");

        House house = c.getHouse();

        house.setTenant(null);
        tenant.getRentedHouses().remove(house);
        house.setStatus(House.FOR_RENT);

        saveUsers();
        saveContracts();
        saveHouses();

        System.out.println("The contract was canceled. The penalty was paid : " + penalty);
    }

}
