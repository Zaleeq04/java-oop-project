public class Vector {

		double x;
		double y;
		
		Vector(double x, double y) {
			this.x = x;
			this.y = y;
			
		}
		Vector scale (double factor) {
			double newX = this.x * factor;
			double newY= this.y * factor;
			return new Vector (newX, newY);
		}
			
		Vector subtract (double Vector) {
				double newX = this.x - Vector;
				double newY= this.y - Vector;
				return new Vector (newX, newY);
				
		
	     
		}




	}


