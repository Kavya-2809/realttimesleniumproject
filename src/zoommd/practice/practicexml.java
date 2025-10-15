package zoommd.practice;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.File;

public class practicexml {
    private Document doc;
    
    public practicexml(String filePath) throws Exception {
    File file = new File(filePath);
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        doc = dBuilder.parse(file);
        doc.getDocumentElement().normalize();
    }

    public String getLocator(String page, String element) {
        return doc.getElementsByTagName(page).item(0)
                  .getChildNodes()
                  .item(1) // locators
                //.getChildNodes()
                //.getNamedItem(element)
                  .getTextContent();
    }

    public String getTestData(String page, String dataKey) {
        return doc.getElementsByTagName(page).item(0)
                  .getChildNodes()
                  .item(3) // testData
                //  .getChildNodes()
                 // .getNamedItem(dataKey)
                  .getTextContent();
    }

    public String getLocatorType(String page, String element) {
        Element el = (Element) ((Element) doc.getElementsByTagName(page).item(0))
                                .getElementsByTagName(element).item(0);
        return el.getAttribute("type");
    }
}
