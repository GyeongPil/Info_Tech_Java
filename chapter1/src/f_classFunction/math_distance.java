package f_classFunction;

public class math_distance {
	public static void main(String[] args) {
		int x1 = 100, y1 = 100; //시작위치
		int x2 = 500, y2 = 500; //끝위치
		
		double distanceMeter = Math.hypot(x2 - x1, y2 - y1) * 10;
		double distanceKm = distanceMeter / 1000.0;
		distanceKm = Math.round(distanceKm * 10) / 10.0;
		
		System.out.printf("두 점 사이의 거리(피타고라스):\n%.1fkm", distanceKm);

	}

}
