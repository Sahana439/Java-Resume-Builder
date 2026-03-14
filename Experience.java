class Experience {
    private String company;
    private String role;
    private String duration;

    public Experience(String company, String role, String duration) {
        this.company = company;
        this.role = role;
        this.duration = duration;
    }

    public String toString() {
        return role + " at " + company + " (" + duration + ")";
    }
}