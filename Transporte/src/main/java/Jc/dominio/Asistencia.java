package Jc.dominio;


public class Asistencia {

	// Definicion de atributos

	private String Cedula_usuario;
	private String Codigo_ruta;
	private String Fecha;
	private String Hora_abordaje;
	private String Estado;

	// Metodo constructor

	public Asistencia(String Cedula_usuario, String Codigo_ruta, String Fecha, String Hora_abordaje, String Estado) {
		this.Cedula_usuario = Cedula_usuario;
		this.Codigo_ruta = Codigo_ruta;
		this.Fecha = Fecha;
		this.Hora_abordaje = Hora_abordaje;
		this.Estado = Estado;
	}

	// Metodos para acceder a los atributos

	public String getCedula_usuario() {
		return this.Cedula_usuario;
	}

	public String getCodigo_ruta() {
		return this.Codigo_ruta;
	}

	public String getFecha() {
		return this.Fecha;
	}

	public String getHora_abordaje() {
		return this.Hora_abordaje;
	}

	public String getEstado() {
		return this.Estado;
	}
}
