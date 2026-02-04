package com.semanticsquare.thrillio.constants;

public enum KidFriendlyStatus {

     ACCEPTED ("accepted"),
     REJECTED ("rejected"),
     UNKNOWN ("unknown");

     private KidFriendlyStatus(String name){
         this.name = name;
     }

     private String name;
     public String getName() {
         return name;
     }
}
