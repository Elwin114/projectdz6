public class Car {
    private int id;
    private String mark;
    private String model;
    private int year;
    private String colour;
    private String regnum;
    public Car (int id, String mark, String model, int year, String colour, String regnum){
        this.id=id;
        this.mark=mark;
        this.model=model;
        this.year=year;
        this.colour=colour;
        this.regnum=regnum;
    }
    public int getid(){
        return id;
    }
    public void setid(int id){
        this.id=id;
    }
    public String getmark(){
        return mark;
    }
    public void setmark(String mark){
        this.mark=mark;
    }
    public String getmodel(){
        return model;
    }
    public void setmodel(String model){
        this.model=model;
    }
    public int getyear(){
        return year;
    }
    public void setyear(int year){
        this.year=year;
    }
    public String getcolour(){
        return colour;
    }
    public void setcolour(String colour){
        this.colour=colour;
    }
    public String regnum(){
        return regnum;
    }
    public void setregnum(String regnum){
        this.regnum=regnum;
    }
}
