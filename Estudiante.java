package actividad6Lisandro;

public class Estudiante extends Persona {

	String legajo;
	int anioIngreso;
	String carerraCursada;
	int materiasAprobadas;
	
	
	public Estudiante(String nombre, String apellido, String email, int numero, String direccion, String legajo, int anioIngreso, String carerraCursada, int materiasAprobadas) {
		super(nombre, apellido, email, numero, direccion);
		this.legajo = legajo;
		this.anioIngreso = anioIngreso;
		this.carerraCursada = carerraCursada;
		this.materiasAprobadas = materiasAprobadas;
	}

	

	public Estudiante(String nombre, String apellido, String email, int numero, String direccion) {
		super(nombre, apellido, email, numero, direccion);
	}



	public String getLegajo() {
		return legajo;
	}


	public void setLegajo(String legajo) {
		this.legajo = legajo;
	}


	public int getAnioIngreso() {
		return anioIngreso;
	}


	public void setAnioIngreso(int anioIngreso) {
		this.anioIngreso = anioIngreso;
	}


	public String getCarerraCursada() {
		return carerraCursada;
	}


	public void setCarerraCursada(String carerraCursada) {
		this.carerraCursada = carerraCursada;
	}


	public int getMateriasAprobadas() {
		return materiasAprobadas;
	}


	public void setMateriasAprobadas(int materiasAprobadas) {
		this.materiasAprobadas = materiasAprobadas;
	}


	
	public String obtenerDatos() {
		return "Estudiante \nlegajo=" + legajo + "\nanioIngreso=" + anioIngreso + "\ncarerraCursada=" + carerraCursada
				+ "\nmateriasAprobadas=" + materiasAprobadas + "\nnombre=" + nombre + "\napellido=" + apellido
				+ "\nemail=" + email + "\nnumero=" + numero + "\ndireccion=" + direccion + "\n";
	}
	
	public void mostrarDatos() {
		
		System.out.println(obtenerDatos());
		
	}
		
	}

