package util.android.beans;

public class ItemImpl 
{
	private String key;
	private String label;
	private Object objeto;
	
	public ItemImpl() {
		
	}
	
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	
	public String getLabel() {
		return label;
	}
	public void setLabel(String label) {
		this.label = label;
	}
	
	@Override
	public String toString() {
		return label;
	}
	
	@Override
	public boolean equals(Object o) {
		ItemImpl i = (ItemImpl) o;		
		return key!=null && i!=null? key.equals(i.key) : false;
	}
	
	public void setObjeto(Object objeto) {
		this.objeto = objeto;
	}
	
	public Object getObjeto() {
		return objeto;
	}
	
}
