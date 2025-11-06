package h3;

public class H3_main {

	public static void main(String[] args) {
	int max=3;	
	int fix=1;
	int wartend=-1;
	boolean istVoll=false;
	
      if(max!=fix) {
         istVoll=false;	
    
         while (istVoll==false & wartend>0){
               wartend=wartend-1;	
               fix=fix+1;
               if (max==fix) {
                  istVoll=true;
               }	
        }	
    	 	
      }else{
       istVoll=true;	
       }


      
	}

}
