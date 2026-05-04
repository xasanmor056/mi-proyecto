package ProyectoEntorno;

public class ProyectoEntorno {

	public static void main(String[] args) {
		
		int a = 5;
        int b = 3;

        int r = extracted(a, b);
        System.out.println("Resultado: " + r);

	}

	private static int extracted(int a, int b) {
		int r = a + b;
		return r;
	}

	
}
