public class Category extends AthleteInfo {

    // Arrays of weight categories
    private String[] weightCategory = {
            "Flyweight", "Lightweight", "Light-Middleweight",
            "Middleweight", "Light-Heavyweight", "Heavyweight"
    };

    // Array of corresponding weight limits for each category
    private double[] weightCategoryValue = {
            66.00, 73.00, 81.00, 90.00, 100.00, Double.MAX_VALUE
    };

    // Instance variables for selected category and its weight limit
    private String divisionOfUser;
    private double divisionOfUserValue;

    @Override
    public void setCategory(String categoryInput) {
        for (int i = 0; i < weightCategory.length; i++) {
            if (weightCategory[i].equalsIgnoreCase(categoryInput)) {
                this.divisionOfUser = weightCategory[i];
                this.divisionOfUserValue = weightCategoryValue[i];
                super.setCategory(weightCategory[i]); // ✅ Keep AthleteInfo in sync
                return;
            }
        }
    }

    public String getDivisionOfUser() {
        return divisionOfUser;
    }

    public double getDivisionOfUserValue() {
        return divisionOfUserValue;
    }
}
