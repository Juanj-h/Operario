package data;

import java.util.HashMap;
import logica.operario;

public class ModeloDatos {

    private HashMap<String, operario> listaOperarios;

    public ModeloDatos() {
        listaOperarios = new HashMap<>();
    }

    public boolean registrar(operario op) {

        if (listaOperarios.containsKey(op.getDocumento())) {
            return false;
        }

        listaOperarios.put(op.getDocumento(), op);
        return true;
    }

    public operario consultar(String documento) {

        if (listaOperarios.containsKey(documento)) {
            return listaOperarios.get(documento);
        }

        return null;
    }

    public void listar() {

        for (operario op : listaOperarios.values()) {
            System.out.println(op);
        }
    }
}




