package excel;

import java.io.IOException;
import java.util.ArrayList;

public class TestSample {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		DataDriven dataDriven = new DataDriven();
		
		ArrayList data= dataDriven.getdata("addprofile","actualdata");
		
	//	System.out.println(data);
		System.out.println(data.get(0));
		System.out.println(data.get(1));
		System.out.println(data.get(2));
		System.out.println(data.get(3));
		System.out.println(data.get(4));
		System.out.println(data.get(5));

	}

}
