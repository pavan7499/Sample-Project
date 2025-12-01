package com.pavan;
class  DomesticPlan extends Plan
    {  
        //@override  
         public void getRate()
         {  
        	 
        	 if(unit<50)
        	 {
             rate=3.50; 
        	 }
        	 else if (unit>100) 
        	 {
				rate=5.50;
			}
        	 else if (unit<100)
        	 {
				rate=7.50;
			}
         }  
   }  