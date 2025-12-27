package VechileRentalSystem;


public abstract class BaseFunctionalities {
    private String vechileNumber;
    private int rent;
    public String getVechileNumber(){
        return vechileNumber;
    }
    public int getRent(){
        return rent;
    }
    public void setVechileNumber(String vechileNumber){
        this.vechileNumber = vechileNumber;
    }
    public void setRent(int rent){
        this.rent = rent;
    }
}
