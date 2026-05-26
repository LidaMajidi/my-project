package Agency;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Agency agency = new Agency();

        agency.loadUsers();
        agency.loadHouses();
        agency.loadContracts();

        Scanner input = new Scanner(System.in);

        while(true){

            System.out.println("\n====== Main Menu ======");
            System.out.println("1. Sing up ");
            System.out.println("2. Login");
            System.out.println("3. Logout");
            System.out.print("choose ");

            int choice = input.nextInt();
            input.nextLine();

            if(choice == 1){

                System.out.print("user name:  ");
                String username = input.nextLine();

                String password;
                String confirm;

                while(true){

                    System.out.print("password:  ");
                    password = input.nextLine();

                    System.out.print("confirm password:  ");
                    confirm = input.nextLine();

                    if(password.equals(confirm)){
                        break;
                    }

                    System.out.println("Passwords do not match.");
                }

                System.out.print("Initial Budget: ");
                double budget = input.nextDouble();
                input.nextLine();

                int id = agency.getUsersCount()+1;

                User user = new User(id,username,password,budget);

                agency.registerUser(user);

                System.out.println("Registration completed successfully.");

            }

            else if(choice == 2){

                System.out.print("user name: ");
                String username = input.nextLine();

                System.out.print("password: ");
                String password = input.nextLine();

                User user = agency.login(username,password);

                if(user != null){

                    System.out.println("Welcome :)" + user.getUsername());

                    userMenu(agency,user,input);

                }

                else{

                    System.out.println("user name or password are wrong.");

                }

            }

            else if(choice == 3){

                agency.saveUsers();
                agency.saveHouses();
                agency.saveContracts();

                System.out.println("Information has been saved.");
                break;

            }

        }

    }


    public static void userMenu(Agency agency,User user,Scanner input){

        while(true){

            System.out.println("\n==== User Menu ====");

            System.out.println("1. Register house");
            System.out.println("2. View All houses");
            System.out.println("3. View houses for sell ");
            System.out.println("4. View houses for rent");
            System.out.println("5.View house details");
            System.out.println("6.Buy house");
            System.out.println("7. Rent house");
            System.out.println("8. View Contracts");
            System.out.println("9. Cancel contract");
            System.out.println("10. Sell house to agency ");
            System.out.println("11. Exit");

            System.out.print("choose ");

            int choice = input.nextInt();
            input.nextLine();


            if(choice == 1){

                System.out.println("Enter house type: ");
                System.out.println("1 Apartment");
                System.out.println("2 Villa");
                System.out.println("3 Penthouse");

                int type = input.nextInt();

                int id = agency.generateHouseId();

                System.out.print("Area:  ");
                double area = input.nextDouble();

                System.out.print("Region(1: 4):  ");
                int region = input.nextInt();

                System.out.println("Status: ");
                System.out.println("1. Sell");
                System.out.println("2. Rent");
                System.out.println("3. Both sell or rent");

                int s = input.nextInt();

                String status = House.FOR_SALE;

                if(s==1) status = House.FOR_SALE;
                else if(s==2) status = House.FOR_RENT;
                else status = House.BOTH;


                if(type == 1){

                    System.out.print("Number of bedrooms:  ");
                    int bedrooms = input.nextInt();

                    System.out.print("foolr:  ");
                    int floor = input.nextInt();

                    Appartment a =
                            new Appartment(id,area,region,user,status,bedrooms,floor);

                    agency.addHouse(a);

                }

                else if(type == 2){

                    System.out.print("Yard area: ");
                    double yard = input.nextDouble();

                    System.out.print("Number of Floors:  ");
                    int floors = input.nextInt();

                    Villa v =
                            new Villa(id,area,region,user,status,yard,floors);

                    agency.addHouse(v);

                }

                else if(type == 3){

                    System.out.print("Balcony area: ");
                    double terrace = input.nextDouble();

                    Penthouse p =
                            new Penthouse(id,area,region,user,status,terrace);

                    agency.addHouse(p);

                }

            }


            else if(choice == 2){

                agency.showFilteredHouses("ALL");

            }

            else if(choice == 3){

                agency.showFilteredHouses(House.FOR_SALE);

            }

            else if(choice == 4){

                agency.showFilteredHouses(House.FOR_RENT);

            }

            else if(choice == 5){

                System.out.print("House ID:  ");
                int id = input.nextInt();

                agency.showHouseDetails(id);

            }

            else if(choice == 6){

                System.out.print("House ID: ");
                int id = input.nextInt();

                agency.buyHouse(user,id);

            }

            else if(choice == 7){

                System.out.print("House ID: ");
                int id = input.nextInt();
                input.nextLine();

                System.out.print("Start Date: ");
                String start = input.nextLine();

                agency.rentHouse(user,id,start);

            }

            else if(choice == 8){

                agency.showContracts();

            }

            else if(choice == 9){

                System.out.print("Contract ID: ");
                int id = input.nextInt();

                agency.cancelContract(id);

            }

            else if(choice == 10){

                System.out.print("House ID; ");
                int id = input.nextInt();

                agency.sellHouseToAgency(user,id);

            }

            else if(choice == 11){

                return;

            }

        }

    }

}
