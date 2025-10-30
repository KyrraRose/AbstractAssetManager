package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Asset> allAssets = new ArrayList<>();
        allAssets.add(new House("Tent in the Woods","10/28/2025",425,"100 Woods Lane, Cooks Forest PA 14935",1,45,1000));

        allAssets.add(new House ("Bleasdale Farmhouse","10/31/1990",0,"134 Bleasdale Drive, Phasmophobia, Pa 15101",3,3000,150));

        allAssets.add(new Vehicle("SheRa","11/10/2019",17000,"Toyota Corolla",2018,74000));

        allAssets.add(new Vehicle("Going Camping","10/28/2025",30000,"Subaru Outback",2025,100));

        allAssets.add(new Cash("For helping Dracula move","10/20/2025",5000000));

        allAssets.add(new Cash("Exorcism at Maple Lodge Campsite","10/31/2025",50));

        System.out.println("All Assets");
        System.out.println();
        String d = "$";

        for (Asset asset : allAssets) {
            if (asset instanceof House) {
                System.out.printf("House:    %-10s | %-47s | %-20s | Original Value: %4s%-10.2f | Current Value: %4s%-10.2f | %10d sq. ft. | %10d sq. ft. lot |\n", asset.getDateAcquired(),((House) asset).getAddress(),asset.getDescription(),d,asset.getOriginalValue(),d,asset.getValue(),((House) asset).getSquareFoot(),((House) asset).getLotSize());

            } else if (asset instanceof Vehicle) {
                System.out.printf("Vehicle:  %-10s | %-15s | %-10s | %d |  Original Value: %4s%-10.2f | Current Value: %4s%-10.2f | %6d miles |\n",asset.getDateAcquired(),asset.getDescription(),((Vehicle) asset).getMakeModel(),((Vehicle) asset).getYear(),d,asset.getOriginalValue(),d,asset.getValue(),((Vehicle) asset).getOdometer());

            }else if (asset instanceof Cash){
                System.out.printf("Cash:     %-10s | Value: %s%-10.2f | %-15s |\n",asset.getDateAcquired(),d,asset.getValue(),asset.getDescription());

            }


            System.out.println();
        }
    }
}
