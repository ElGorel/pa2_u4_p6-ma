package ec.com.uce.web.resource;

import java.math.BigDecimal;


public class TransferenciaResource {

    private String cuantaOrigen;
    private String cuentaDestino;
    private BigDecimal monto;

    






    /**
     * @return String return the cuantaOrigen
     */
    public String getCuantaOrigen() {
        return cuantaOrigen;
    }

    /**
     * @param cuantaOrigen the cuantaOrigen to set
     */
    public void setCuantaOrigen(String cuantaOrigen) {
        this.cuantaOrigen = cuantaOrigen;
    }

    /**
     * @return String return the cuentaDestino
     */
    public String getCuentaDestino() {
        return cuentaDestino;
    }

    /**
     * @param cuentaDestino the cuentaDestino to set
     */
    public void setCuentaDestino(String cuentaDestino) {
        this.cuentaDestino = cuentaDestino;
    }

    /**
     * @return BigDecimal return the monto
     */
    public BigDecimal getMonto() {
        return monto;
    }

    /**
     * @param monto the monto to set
     */
    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

}
