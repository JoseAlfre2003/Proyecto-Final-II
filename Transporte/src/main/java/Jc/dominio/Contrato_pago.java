package Jc.dominio;

public class Contrato_pago {

	// Definicion de atributos

	private String Numero_contrato;
	private String Cedula_usuario;
	private String Monto_mensual;
	private String Fecha_pago;
	private String Estado_pago;

	// Metodo constructor

	public Contrato_pago(String Numero_contrato, String Cedula_usuario, String Monto_mensual, String Fecha_pago, String Estado_pago) {
		
		this.Numero_contrato = Numero_contrato;
		this.Cedula_usuario = Cedula_usuario;
		this.Monto_mensual = Monto_mensual;
		this.Fecha_pago = Fecha_pago;
		this.Estado_pago = Estado_pago;
	}



	// Metodos para acceder a los atributos



	public String getNumero_contrato() {
		return this.Numero_contrato;
	}

	public String getCedula_usuario() {
		return this.Cedula_usuario;
	}

	public String getMonto_mensual() {
		return this.Monto_mensual;
	}

	public String getFecha_pago() {
		return this.Fecha_pago;
	}

	public String getEstado_pago() {
		return this.Estado_pago;
	}
}
