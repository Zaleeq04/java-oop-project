public class ShapesMain {
	
		public static  void main(String[] args) {
			
			Vector v1 = new Vector(2 , 5);
			System.out.println(v1.x);
			Vector scaledVector = v1.scale(2);
			System.out.println(scaledVector.y);
			
			Vector v2 = new Vector(10, 14);
			
			Rectangle rect = new Rectangle(v1 , v2);
			System.out.println(rect.v2.y);
				
		
		}

	}



