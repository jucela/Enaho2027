package util.android;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public class TestXMLPullParser {

	/**
	 * @param args
	 */
	//http://theopentutorials.com/tutorials/android/xml/android-simple-xmlpullparser-tutorial/
	public static void test() {
		
		String data = "<Marco><Campo_Conglomerado>" +
				"<Registro>" +
				"<Año>2014</Año>" +
				"<Conglome>0001</Conglome>" +
				"<Mes/>" +
				"</Registro>" +
				"</Campo_Conglomerado></Marco>";
		
		InputStream is = new ByteArrayInputStream(data.getBytes());
		
		XmlPullParserFactory factory = null;
        XmlPullParser parser = null;
        try {
            factory = XmlPullParserFactory.newInstance();
            factory.setNamespaceAware(true);
            parser = factory.newPullParser();
 
            parser.setInput(is, null);           
 
            int eventType = parser.getEventType();
            while (eventType != XmlPullParser.END_DOCUMENT) {
                String tagname = parser.getName();
                switch (eventType) {
                case XmlPullParser.START_TAG:
                	System.out.println("tagname="+tagname);                	                    
                    break;
 
                case XmlPullParser.TEXT:
                	String text = parser.getText();
                	System.out.println("text="+text);                    
                    break; 
                case XmlPullParser.END_TAG:
                	System.out.println("tagname="+tagname);                    
                    break; 
                default:
                    break;
                }
                eventType = parser.next();
            }
 
        } catch (XmlPullParserException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
	}

}
