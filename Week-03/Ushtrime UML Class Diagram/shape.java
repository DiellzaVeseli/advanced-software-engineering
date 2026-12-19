public abstract class shape {
    public String color;
    
    public shape(String color){
        this.color = color;
    }

    public abstract double calculateArea();

    public abstract double calculatePerimeter();

}