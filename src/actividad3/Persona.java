package actividad3;

public class Persona {

	String nombre = "hange";
	String apellido = "zoe";
	int edad = 28;
	boolean casado = true;
	int numeroDocumentoIdentidad = 1;
	
	public Persona(){
		
	}
	
	public Persona(String nombre, String apellido,int edad){
		this.nombre=nombre;
		this.apellido=apellido;
		this.edad=edad;
		
		
	}
	
	
	
	
	
	public void casado() {
		if(casado == true) {
			System.out.println("Usted está casao");		
		} else {
			System.out.println("Ute no tiene pareja");
		}
		
		
		
	}
	
	
	
	 
}
