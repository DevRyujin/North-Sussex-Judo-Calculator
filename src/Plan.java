public class Plan extends AthleteInfo {

    // Array of training plans
    private String[] planNames = {"Beginner", "Intermediate", "Elite"};
    private double beginnerPlan = 4 * 25.00;
    private double intermediatePlan = 4 * 30.00;
    private double elitePlan = 4 * 35.00;

    // Corresponding values for each training plan
    private double[] trainingPlanValue = {beginnerPlan, intermediatePlan, elitePlan};

    private String rank;    // Stores the selected training plan
    private double value;   // Stores the corresponding value of the training plan

    @Override
    public void setTrainingPlan(String trainingPlanInput) {
        // Set training plan based on user input
        for (int i = 0; i < planNames.length; i++) {
            if (planNames[i].equalsIgnoreCase(trainingPlanInput)) {
                this.value = trainingPlanValue[i];
                this.rank = planNames[i];
                super.setTrainingPlan(planNames[i]); // Keep AthleteInfo in sync
                return;
            }
        }
    }

    // Getter for rank
    public String getRank() {
        return rank;
    }

    // Getter for value
    public double getValue() {
        return value;
    }
}
