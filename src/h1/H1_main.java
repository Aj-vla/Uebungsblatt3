package h1;

public class H1_main {

	public static void main(String[] args) {
		double guthaben=-5;
		double monEingang=4;
		int rating=0;
		boolean warnhinweis=false;
		boolean negativ= false;

		if (guthaben<0) {
		   negativ=true;	
	    } 
		if (guthaben>0) {
		   negativ=false;	
		   rating=rating+3;
		}
		if (guthaben==0) {
		   rating=rating+2;
		   negativ=false;
		}
		
		if (guthaben<0 & Math.abs(monEingang)<Math.abs(guthaben) ) {
		   rating=rating-1;
		}
		
		if (guthaben<0 & Math.abs(monEingang)<Math.abs(guthaben) & rating<0 ) {
		   warnhinweis=true;
		}	else {
			warnhinweis=false;
            }
		
		
		
	}
       
}
