/**
 * 
 * @author David M Bourg & Glenn Seemann
 * Source: AI for Game Developers
 *
 */
public class FuzzyClass {

	
	//Geradenfunktion
	double FuzzyGrade(double value, double x0, double x1) {
		double result = 0;
		double x = value;
		
		if(x <= x0)
			result = 0;
		else if(x >= x1)
			result = 1;
		else
			result = (x / (x1-x0)) - (x0 /(x1-x0));
		return result;
	}
	
	//Umgekehrte Zugehörigkeitsfunktion einer Geraden
	double FuzzyReverseGrade(double value, double x0, double x1) {
		double result = 0;
		double x = value;
		if (x <= x0)
			result = 1;
		else if(x >= x1)
			result = 0;
		else
			result = (-x / (x1-x0)) + (x1 /(x1-x0));
		return result;
	}
	
	
	
	//Dreiecksfunktion
	double FuzzyTriangle(double value, double x0, double x1
								,double x2) {
		double result = 0;
		double x = value;
		
		if(x <= x0)
			result = 0;
		else if (x ==x1)
			result = 1;
		else if((x > x0) && (x < x1))
			result = (x / (x1-x0)) - (x0 / (x1-x0));
		else
			result = (-x /(x2-x1)) + (x2 /(x2-x1));
		return result;
	}
	
	//FuzzyTrapezfunktion
	double FuzzyTrapezoid(double value, double x0, double x1,
								double x2, double x3) {
		double result = 0;
		double x = value;
		
		if(x <= x0)
				result = 0;
		else if((x >= x1) && (x <= x2))
			result = 1;
		else if(( x > x0) && ( x < x1))
			result = (x / (x1 - x0)) - (x0 /(x1 - x0));
		else
			result = (-x / (x3 - x2)) + (x3 / (x3 -x2));
		return result;
	}
	
	
	
	
}
