public class AthleteInfo {

    private String name;                 // Stores the athlete's name
    private String trainingPlan;         // Stores the training plan of the athlete
    private int perMonth;                // Stores the number of training sessions per month
    private double weight;               // Stores the athlete's weight
    private String category;             // Stores the weight category of the athlete
    private int competition;             // Stores the competition count
    private int privateCoaching;         // Stores the number of private coaching hours

    // For name
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // For trainingPlan
    public String getTrainingPlan() {
        return trainingPlan;
    }
    public void setTrainingPlan(String trainingPlan) {
        this.trainingPlan = trainingPlan;
    }

    // For perMonth
    public int getPerMonth() {
        return perMonth;   // Return sessions per month
    }
    public void setPerMonth(int perMonth) {
        this.perMonth = perMonth;   // Set sessions per month
    }

    // For weight
    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }

    // For category
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    // For competition
    public int getCompetition() {
        return competition;
    }
    public void setCompetition(int competition) {
        this.competition = competition;
    }

    // For private coaching
    public int getPrivateCoaching() {
        return privateCoaching;
    }
    public void setPrivateCoaching(int privateCoaching) {
        this.privateCoaching = privateCoaching;
    }
}
