package examen;

public class Tareas {

	public String titulo;
	public boolean completada;
	
	public Tareas(String titulo) {
		this.titulo=titulo;
		this.completada=false;
	}
	
	public void MostrarTareas() {
		System.out.println("Tarea: "+ titulo);
	}
	
	public void marcarTareas() {
		completada= true;
	}
	
	
}
