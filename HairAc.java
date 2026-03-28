class HairAc{

   //static var
   
   static boolean isSwitch;//true/false
   static int maxTemperature=6;
   static int minTemperature;//0,3,2,1
   static int currentTemperature;//4,2,0
   
   
   //static methods
   
   
   //onOrOff
   //method with return and with out parameter
   public static boolean onOrOff(){
	   
	    //method body;
		System.out.println("onOrOff method started");
		//conditonal statements
		
		if(isSwitch==false){
			isSwitch=true;
			System.out.println("Ac state is on :"+isSwitch);
		}else if(isSwitch==true){
			isSwitch=false;
			System.out.println("Ac state is off :"+isSwitch);
		if(isSwitch==true){
			isSwitch=false;
			System.out.println("Ac state is off :"+isSwitch);	
		}else if(isSwitch==false){
			isSwitch=true;
			System.out.println("Ac state is on :"+isSwitch);			
			
		}	
			
		}
		System.out.println("onOrOff method end");
		
		return true;
		
	   }
   
   





}