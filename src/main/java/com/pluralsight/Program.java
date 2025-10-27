package com.pluralsight;

import java.util.ArrayList;

public class Program {
    public static void main(String[] args) {
        ArrayList<Asset> assets = new ArrayList<>();
        Vehicle car1 = new Vehicle("Paige's car", "10-20-2025", 52000, "Jeep Durango", 2025, 0);
        Vehicle car2 = new Vehicle("My Car", "10-27-2025", 25000, "Mercedes GLE", 2024, 1000 );
        House house1 = new House("Shay's House", "10-27-2025", 150000, "1234 Gingerbread Lane", 1, 3000, 7000);
        House house2 = new House("My House", "10-27-2025", 170000, "1235 Gingerbread Lane", 1, 3500, 8000);
        Cash cash = new Cash("Birthday money", "04-05-2025", 1000);

        assets.add(car1);
        assets.add(car2);
        assets.add(house1);
        assets.add(house2);
        assets.add(cash);


        for (Asset a: assets){
            System.out.println(a);
            System.out.println("---------------");
        }
    }
}
