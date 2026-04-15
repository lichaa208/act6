package actividad6Lisandro;

public class Persona {

	String nombre;
	String apellido;
	String email;
	int numero;
	String direccion;
	
	public Persona(String nombre, String apellido, String email, int numero, String direccion) {
		
		this.nombre = nombre;
		this.apellido = apellido;
		this.email = email;
		this.numero = numero;
		this.direccion = direccion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	
	
}
