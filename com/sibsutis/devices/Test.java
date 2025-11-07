package com.sibsutis.devices;

public class Test {
    public static void main(String[] args) {
        //Тестирование Phone
        Phone phone1 = new Phone(672, 100000, "192.168.1.1");
        Phone phone2 = new Phone(672, 100000, "192.168.1.1");
        Phone phone3 = new Phone(372, 120000, "192.178.1.2");
        System.out.println(phone1.print());
        System.out.println(phone1.getDeviceType());
        //Тестирование PersonalComputer
        PersonalComputer pc1 = new PersonalComputer(31241, 50021, "192.168.1.10");
        PersonalComputer pc2 = new PersonalComputer(31241, 50021, "192.168.1.10");
        PersonalComputer pc3 = new PersonalComputer(4141, 60011,"255.255.255.255");
        System.out.println(pc3.print());
        System.out.println(pc1.getDeviceType());
        //Тестирование hashCode
        System.out.println( (phone1.hashCode() == phone2.hashCode()));
        System.out.println((pc1.hashCode() == pc2.hashCode()));
        System.out.println((pc1.hashCode() == pc3.hashCode()));

        }
}