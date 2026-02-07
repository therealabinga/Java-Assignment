
    // Main method to test all versions
    public static void main(String[] args) {
        // Test Version 1
        System.out.println("Average of 2 scores: " + Main.calculateClassAverage(85.5, 90.0));

        // Test Version 2
        System.out.println("Average of 3 scores: " + Main.calculateClassAverage(88.0, 76.5, 92.0));

        // Test Version 3
        double[] classScores = {82.5, 90.0, 78.5, 88.0, 95.0};
        System.out.println("Average of array: " + Main.calculateClassAverage(classScores));
    }
