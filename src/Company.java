public class Company {

    private String name;
    private double rating;
    private String review;
    private String type;
    private String location;
    private int employees;

    
    public Company(String name, double rating, String review, String type, String location, int employees) {
        this.name = name;
        this.rating = rating;
        this.review = review;
        this.type = type;
        this.location = location;
        this.employees = employees;
    }

    
    public String getName() {
        return name;
    }

    public double getRating() {
        return rating;
    }

    public String getReview() {
        return review;
    }

    public String getType() {
        return type;
    }

    public String getLocation() {
        return location;
    }

    public int getEmployees() {
        return employees;
    }

    
    public void setName(String name) {
        this.name = name;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setEmployees(int employees) {
        this.employees = employees;
    }
}