/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package util.www.sql;

/**
 *
 * @author Rdelacruz
 */
public class DeleteSql {
    private String where;
    
    public String getSql(String nombreTabla) {
        StringBuilder sb = new StringBuilder();
        sb.append("delete from ");
        sb.append(nombreTabla);
        sb.append(" ");
        sb.append(where);
        return sb.toString();
    }

	public String getWhere() {
		return where;
	}

	public void setWhere(String where) {
		this.where = where;
	}    
    
}
