package com.viperShuttle.max.entity;

public class Plan {
    Long id ;

    String name  ;


    String stripePriceId ;
    Integer maxProjects ;
    Integer maxTokenPerDay;
    Integer maxPreviews ;
    Boolean unlimitedAi ; // Unlimited access to LLM , ignore maxTokenPerDay if the value is TRUE

    Boolean active ;
}
