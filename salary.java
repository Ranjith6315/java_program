class employ {
    double findMax(double[] salaries) {
        double max = salaries[0];       
        for (int i = 1; i < salaries.length; i++) {
            if (salaries[i] > max) {
                max = salaries[i]; 
            }
        }
        return max;
    }

    public static void main(String[] args) {
        employ finder = new employ();

        double[] salaries = {45000.50, 78000.00, 62500.75, 95000.00, 54000.00};

        
        double highest = finder.findMax(salaries);

    
        System.out.println("Highest Salary: " + highest);
    }
}