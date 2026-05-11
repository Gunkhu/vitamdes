package com.example;

import java.util.List;

public class Solution {
    public static void task01(){
        Client client = new Client();
        List<Vitamin> vitaminList = client.getVitams();
        Vitamin vitaminMax = vitaminList.get(0);
        int n = vitaminList.size();
        for(int i =1;i < n ;i++){
            if(vitaminMax.getPrice() < vitaminList.get(i).getPrice()){
                vitaminMax = vitaminList.get(i);
            }
        }
        System.out.println("Név: "+ vitaminMax.getName()+"\nÁr: "+ vitaminMax.getPrice());
    }
}
