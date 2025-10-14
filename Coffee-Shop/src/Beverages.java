public class Beverages {
    enum size {
        Small,
        Medium,
        Large
    }
    enum beverages {
        esspresso,
        latte,
        irish
    }
    beverages beverage;
    size mySize;
    public Beverages(beverages beverage, size mySize){
        this.beverage = beverage;
        this.mySize = mySize;
    }
    public Beverages(beverages beverage) {
        this.beverage = beverage;
        this.mySize = size.Small;
    }
    public Beverages(){
        this.beverage = beverages.esspresso;
        this.mySize = size.Small;
    }
}
