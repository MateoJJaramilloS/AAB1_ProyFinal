
package controlador;

import modelo.Album;
import modelo.Cromo;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class AlbumControlador {

    private Album album;
    private List<Cromo> baseCromosDisponibles;
        
    private String rutaBaseDatos = "cromos_disponible_v2.dat";
    private String rutaAlbum = "progreso_album_v2.dat";

    public AlbumControlador() {
        this.baseCromosDisponibles = new ArrayList<>();
        cargarBaseCromosExterno();
        cargarProgresoAlbum();
    }

    private void cargarBaseCromosExterno() {
        File f = new File(rutaBaseDatos);
        if (f.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
                baseCromosDisponibles = (List<Cromo>) ois.readObject();
            } catch (Exception e) {
                System.out.println("Error al leer la base de cromos: " + e.getMessage());
            }
        } else {
            inicializarBaseCromosPorDefecto();
        }
    }
    private void inicializarBaseCromosPorDefecto() {
    // 1. Cromos especiales del inicio: FWC (10) y ESTADIOS (12)
    for (int i = 1; i <= 10; i++) baseCromosDisponibles.add(new Cromo("FWC-" + String.format("%02d", i), "Especial " + i, "FWC"));
    for (int i = 1; i <= 12; i++) baseCromosDisponibles.add(new Cromo("EST-" + String.format("%02d", i), "Estadio " + i, "ESTADIOS"));

    // 2. Las 48 Selecciones (19 cromos por cada una: Escudo + 18 Jugadores)
    String[] paises = {
        "USA", "MEX", "CAN", "PAN", "ARG", "BRA", "URU", "COL", "ENG", "FRA", "ESP", "GER",
        "ITA", "NED", "POR", "BEL", "ECU", "CHI", "PAR", "VEN", "CRC", "JAM", "HON", "SLV",
        "CRO", "DEN", "SUI", "AUT", "SEN", "MAR", "TUN", "EGY", "JPN", "KOR", "AUS", "KSA",
        "NGA", "GHA", "CMR", "ALG", "SWE", "NOR", "UKR", "POL", "TUR", "GRE", "PER", "BOL"
    };
    for (String p : paises) {
        baseCromosDisponibles.add(new Cromo(p + "-01", "Escudo " + p, p));
        for (int i = 2; i <= 19; i++) {
            baseCromosDisponibles.add(new Cromo(p + "-" + String.format("%02d", i), "Jugador " + i, p));
        }
    }

    // 3. Cromos especiales del final: LEYENDAS (30) e HISTORICOS (16)
    for (int i = 1; i <= 30; i++) baseCromosDisponibles.add(new Cromo("LEY-" + String.format("%02d", i), "Leyenda " + i, "LEYENDAS"));
    for (int i = 1; i <= 16; i++) baseCromosDisponibles.add(new Cromo("HIS-" + String.format("%02d", i), "Histórico " + i, "HISTORICO"));

    // Guardar todo en el archivo .dat
        guardarBaseCromosExterno();
}
    public void guardarBaseCromosExterno() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaBaseDatos))) {
            oos.writeObject(baseCromosDisponibles);
        } catch (Exception e) {
            System.out.println("Error al guardar la base de cromos: " + e.getMessage());
        }
    }

    private void cargarProgresoAlbum() {
        File f = new File(rutaAlbum);
        if (f.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
                album = (Album) ois.readObject();
            } catch (Exception e) {
                album = new Album();
            }
        } else {
            album = new Album();
        }
    }

    public void guardarProgresoAlbum() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaAlbum))) {
            oos.writeObject(album);
        } catch (Exception e) {
            System.out.println("Error al guardar el progreso: " + e.getMessage());
        }
    }

    public List<Cromo> simularSobre(int cantidadCromos) {
        List<Cromo> sobre = new ArrayList<>();
        if (baseCromosDisponibles.isEmpty()) return sobre;

        Random rand = new Random();
        for (int i = 0; i < cantidadCromos; i++) {
            int indiceAleatorio = rand.nextInt(baseCromosDisponibles.size());
            Cromo cromoSacado = baseCromosDisponibles.get(indiceAleatorio);
            sobre.add(cromoSacado);
            
            if (!album.yaLoTiene(cromoSacado)) {
                album.getPegados().add(cromoSacado);
            } else {
                album.getRepetidos().add(cromoSacado);
            }
        }
        guardarProgresoAlbum();
        return sobre;
    }

    public boolean intercambiarCromo(String codigoRepetidoPropio, String codigoNuevoDeseado) {
        Cromo repetidoEncontrado = null;
        for (Cromo c : album.getRepetidos()) {
            if (c.getCodigo().equalsIgnoreCase(codigoRepetidoPropio)) {
                repetidoEncontrado = c;
                break;
            }
        }

        Cromo cromoNuevo = null;
        for (Cromo c : baseCromosDisponibles) {
            if (c.getCodigo().equalsIgnoreCase(codigoNuevoDeseado)) {
                cromoNuevo = c;
                break;
            }
        }

        if (repetidoEncontrado != null && cromoNuevo != null && !album.yaLoTiene(cromoNuevo)) {
            album.getRepetidos().remove(repetidoEncontrado);
            album.getPegados().add(cromoNuevo);
            guardarProgresoAlbum();
            return true;
        }
        return false;
    }

    public double obtenerPorcentajeLlenado() {
        if (baseCromosDisponibles.isEmpty()) return 0;
        return ((double) album.getPegados().size() / baseCromosDisponibles.size()) * 100;
    }

    public int obtenerCantidadFaltantes() {
        return baseCromosDisponibles.size() - album.getPegados().size();
    }

    public List<Cromo> obtenerRepetidos() { return album.getRepetidos(); }
    public List<Cromo> obtenerPegados() { return album.getPegados(); }
    public List<Cromo> getBaseCromosDisponibles() { return baseCromosDisponibles; }
}




    
   