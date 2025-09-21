class BoxWeight1 extends Box 
{
	double weight; // weight of box
						
	BoxWeight(double w, double h, double d, double m) 	// initialize width, height, and depth using super()
	{
		super(w, h, d); // call superclass constructor
		weight = m;
	}
}