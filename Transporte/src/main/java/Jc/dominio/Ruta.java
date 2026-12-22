package Jc.dominio;


public class Ruta {

	// Definicion de atributos

	private String Codigo_ruta;
	private String Nombre_ruta;
	private String Destino_inicio;
	private String Destino_final;
	private String Horario;

	// Metodo constructor

	public Ruta(String Codigo_ruta, String Nombre_ruta, String Destino_inicio, String Destino_final, String Horario) {
		this.Codigo_ruta = Codigo_ruta;
		this.Nombre_ruta = Nombre_ruta;
		this.Destino_inicio = Destino_inicio;
		this.Destino_final = Destino_final;
		this.Horario = Horario;
	}

	// Metodos para acceder a los atributos

	public String getCodigo_ruta() {
		return this.Codigo_ruta;
	}

	public String getNombre_ruta() {
		return this.Nombre_ruta;
	}

	public String getDestino_inicio() {
		return this.Destino_inicio;
	}

	public String getDestino_final() {
		return this.Destino_final;
	}

	public String getHorario() {
		return this.Horario;
	}
}

