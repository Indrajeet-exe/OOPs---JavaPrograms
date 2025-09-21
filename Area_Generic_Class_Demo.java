public class Area_Generic_Class_Demo<T>{
    private T t;
    public void add(T t){
		this.t = t;
	    System.out.println(this.t);
	}
    public T get(){ 
		return t; 
    }
	public void getArea() {}

    public static void main(String[] args)
    {
		Area_Generic_Class_Demo<Integer> rectangle = new Area_Generic_Class_Demo<Integer>();
		Area_Generic_Class_Demo<Double> circle = new Area_Generic_Class_Demo<Double>();

        rectangle.add(10);
        circle.add(2.5);

        System.out.println(rectangle.get());
        System.out.println(circle.get());
    }
}