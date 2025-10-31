package com.sibsutis.devices;

import java.util.Objects;

public class PersonalComputer extends Device {
    public PersonalComputer(int id,int price){
        super(id,price,null);
    }
    public PersonalComputer(int id,int price,String ip){
        super(id,price,ip);
    }
    @Override
    public String getDeviceType(){
        return "PersonalComputer";
    }
    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        }
        if ( o == null ||(getClass() != o.getClass())){
            return false;
        }
        PersonalComputer pc = (PersonalComputer) o;
        return id == pc.id && price==pc.price && Objects.equals(ip,pc.ip);
    }
    @Override
    public int hashCode(){
        return Objects.hash(id,price,ip);
    }
    
}