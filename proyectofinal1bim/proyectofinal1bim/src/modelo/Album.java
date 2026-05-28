
package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Album implements Serializable {
    private static final long serialVersionUID = 1L;
        
    private List<Cromo> pegados;
    private List<Cromo> repetidos;

    public Album() {
        this.pegados = new ArrayList<>();
        this.repetidos = new ArrayList<>();
    }

    public List<Cromo> getPegados() {
        return pegados;
    }

    public void setPegados(List<Cromo> pegados) {
        this.pegados = pegados;
    }

    public List<Cromo> getRepetidos() {
        return repetidos;
    }

    public void setRepetidos(List<Cromo> repetidos) {
        this.repetidos = repetidos;
    }

    public boolean yaLoTiene(Cromo cromo){
        for (Cromo c : pegados) {
            if (c.getCodigo().equals(cromo.getCodigo())) {
                return true;
            }
        }
        return false;
    }
    
}

