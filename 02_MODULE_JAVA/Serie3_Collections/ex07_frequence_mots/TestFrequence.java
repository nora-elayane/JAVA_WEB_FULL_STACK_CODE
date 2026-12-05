package ex07_frequence_mots;

import java.util.HashMap;
import java.util.Map;

public class TestFrequence {
    static void main(String[] args) {
        String ph = " java liste java map liste java" ;
        String[] elem = ph.split(" ") ;
        Map<String , Integer> mots = new HashMap<>() ;
        for(String el : elem) {
            if(mots.containsKey(el)){
            mots.put(el , mots.get(el) + 1 ) ;
        }else{
                mots.put(el ,1 ) ;
            }
        }

        System.out.println(mots);
        int max= 0 ;
        String maxi = "" ;
        for(String k : mots.keySet()){
            if(mots.get(k) > max) {
                max = mots.get(k) ;
                maxi = k ;
            }
            System.out.println(k + " : " + mots.get(k));
        }
        System.out.println("le mot le plut frequent est : "+ maxi + " avec un nombre de : "+ max);


    }
}
