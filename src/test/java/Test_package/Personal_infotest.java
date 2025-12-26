package Test_package;

import org.testng.annotations.Test;

import Base_Package.Base_class;
import Page_Package.Personal_infoPage;
import Utilities.Excel_utils;

public class Personal_infotest extends Base_class {
	
	

    @Test(priority=1)
    public void datadriven_personalinfo() {

        // page class object

        String x1 = "C:\\Users\\soora\\Downloads\\Final_data1.xlsx";
        String Sheet = "personal";

        int rowCount = Excel_utils.getRowCount(x1, Sheet);

        for (int i = 1; i <= rowCount; i++) {

            String fname = Excel_utils.getCellValString(x1, Sheet, i, 0);
            System.out.println("First Name ---- " + fname);

            String mname = Excel_utils.getCellValString(x1, Sheet, i, 1);
            System.out.println("Middle Name ---- " + mname);

            String lname = Excel_utils.getCellValString(x1, Sheet, i, 2);
            System.out.println("Last Name ---- " + lname);

            obj1.excelvalue(fname, mname, lname);
           
        }
    }
    
    
    @Test(priority=2)
    
    public void otherpersonal() {
    	
    	obj1.profile();
    	
    	
    }
    
}

