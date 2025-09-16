package com.codegnan.oopExample;

public class Main {

	public static void main(String[] args) {
		Box mybox1=new Box(2.0,3.0,4.0);
		
		double vol;
		vol=mybox1.height*mybox1.width*mybox1.depth;
		  System.out.println("volume of box1:"+vol);
        Box mybox2=new Box(4.0,5.0,3.0);
        
        vol=mybox2.height*mybox2.width*mybox2.depth;
        System.out.println("volume of box2:"+vol);
	}

}
