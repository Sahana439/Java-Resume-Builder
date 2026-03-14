class Education {
    private String degree, college;
    private int year;
    private double percentage;

    public Education(String degree, String college, int year, double percentage) {
        this.degree = degree;
        this.college = college;
        this.year = year;
        this.percentage = percentage;
    }

    public String toString() {
        return degree + " - " + college +
               " (" + year + ") - " + percentage + "%";
    }
}