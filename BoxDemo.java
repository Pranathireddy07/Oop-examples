package com.codegnan.oopExample;

public class BoxDemo {
	double height;
	double width;
	double depth;
	public BoxDemo(double height, double width, double depth) {
		super();
		this.height = height;
		this.width = width;
		this.depth = depth;
	}

	
	//instance without return and para
	public void volume() {
		System.out.println("box volume:");
		System.out.println(height *width *depth);
		
	}

	//wthour return with para
  public void setDim(double h,double w,double d) {
	double volume=h*w*d;
	System.out.println("volume is:" +volume);
}
//with return without para
  public double vol() {
	return height*width *depth;
}
  //with para with return
   public double calculateVolume(double height,double width,double depth) {
	  return height *width*depth;
  }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BoxDemo b1=new BoxDemo( 3.0,2.0,4.0);
		b1.volume();
		b1.setDim(10.0,20.0,30.0);
		BoxDemo b2=new BoxDemo(3.0,4.0,5.0);
		System.out.println("the volume is: "+b2.vol());
		
		System.out.println("the volume of :"+b2.calculateVolume(3.0,5.0,6.0));

	}

}
