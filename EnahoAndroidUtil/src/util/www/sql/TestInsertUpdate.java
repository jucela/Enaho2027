package util.www.sql;

import java.sql.SQLException;

public class TestInsertUpdate {
	
	public static void main(String[] args) {
		
		try {
			InsertSql in = new InsertSql("Campo_Conglomerado");
			in.agregar("Conglome","0001");
			in.agregar("Año","2014");			
			System.out.println(in.getSql());
			
			
			UpdateSql up = new UpdateSql("Campo_Conglomerado",null);
			up.agregar("Conglome","0001");
			up.agregar("Año","2014");			
			up.setWhere("where Año=2013");
			System.out.println(up.getSql());
			
			UpdateSql up2 = new UpdateSql("Campo_Conglomerado", new String[]{"ConglomE"});
			up2.agregar("Conglome","0001");
			up2.agregar("Año","2014");			
			System.out.println(up2.getSql());
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
