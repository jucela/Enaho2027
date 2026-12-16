/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package util.file.xml;


import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import util.form.respuesta.Registro;
import util.form.respuesta.ValorListener;
import util.form.respuesta.ValorObject;
import util.www.sql.InsertUpdateSql;

/**
 *
 * @author Rdelacruz
 */
public class RegistroXml 
implements Registro
{    
    protected TablaXml tabla;
    
    protected Map<String,CampoXml> valores;//son tuplas campo-valor

    public RegistroXml() {
        valores = new HashMap<String,CampoXml>();
    }
    
    public Set<Map.Entry<String, CampoXml>> getValores() {
        return valores.entrySet();
    }
    
        
    protected final void parsear(Node nRegistro) {
        NodeList hsRegistro = nRegistro.getChildNodes();                       
        int nhsRegistro = hsRegistro.getLength();//numero de hijos del nodo registro
        
        for (int k = 0; k < nhsRegistro ; k++) {
            Node hRegistro = hsRegistro.item(k);

            //descartando los nodos de tipo texto                                
            if(hRegistro.getNodeType()==Node.TEXT_NODE)
                continue;

            Node nValor = hRegistro;           
            Node hValor = nValor.getChildNodes().item(0);

            String campo = nValor.getNodeName();            
            //System.out.println("  "+campo+"="+hValor);
            String valor = hValor==null? null : hValor.getNodeValue();
                        
            addValor(campo, valor);
        }
    }
    
    public void addValor(String campo, String valor) {
        /*
        //Cambiando ñ por nh
        String campo1 = campo.toLowerCase();
        if(campo1.contains("ñ"))
            campo = campo1.replace("ñ", "nh");
        */
        
        CampoXml campoXml = new CampoXml();
        campoXml.setCampo(campo);
        campoXml.setValor(valor);
        valores.put(campo.toUpperCase(), campoXml);
    }
    
    public String getValorString(String campo) {   
        CampoXml campoXml = valores.get(campo.toUpperCase());
        return campoXml!=null ? campoXml.getValor() : null;
    }
    
    /*
    public String scriptInsert() {
        StringBuilder sb = new StringBuilder();
        sb.append("Insert Into ");
        sb.append(tabla.getNombre());
        sb.append("(");
        
        for (Map.Entry<String, CampoXml> e : valores.entrySet()) {
            //System.out.println(entry.getKey() + "/" + entry.getValue());
            sb.append(e.getKey());
            sb.append(",");
        }
        int n = sb.length();        
        sb.delete(n-1, n);//borrando la coma
        
        sb.append(") VALUES (");
        for (Map.Entry<String, CampoXml> e : valores.entrySet()) {
            //System.out.println(entry.getKey() + "/" + entry.getValue());
            //EXPORTANDO TODO COMO TIPO TEXTO
            sb.append("'");
            sb.append(e.getValue());
            sb.append("',");
        }
        n = sb.length();
        sb.delete(n-1, n);//borrando la coma
        sb.append("); ");
        
        return sb.toString();
    }
    */
    
    
    

    public TablaXml getTabla() {
        return tabla;
    }

	//@Override
	public String getNombre() {
		return tabla.getNombre();
	}

	@Override
	public void agregarValoresSQL(InsertUpdateSql iuSql) throws SQLException {
		for(CampoXml c : valores.values()) {
			iuSql.agregar(c.getCampo(),c.getValor());
		}
	}

	@Override
	public ValorObject getValor(String columna) {
		ValorObject v = new ValorObject();
		v.setClaseValor(String.class);
		v.setObjeto(this.getValorString(columna));
		return v;
	}

	@Override
	public void agregar(String columna, String valor) {
		addValor(columna, valor);
	}
  
	@Override
	public void iterar(ValorListener listener) throws Exception {
		for(CampoXml c : valores.values()) {
			listener.onIterarValor(c.getCampo(), c.getValor());
		}
	}
}
