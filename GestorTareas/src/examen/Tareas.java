package examen;

public class Tareas {

	public String titulo;
	public boolean completada;
	
	public Tareas(String titulo) {
		this.titulo=titulo;
		this.completada=false;
	}
	
	public void MostrarTareas() {
	if (completada=false) {
		System.out.println("Estado: pendiente");
	} else 
		System.out.println("Tarea completada");
	}
	
	public void marcarTareas() {
		completada= true;
	}
	
	
}
