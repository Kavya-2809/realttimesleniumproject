package zoommd.TestScripts;

	import java.io.File;
	import javax.xml.parsers.DocumentBuilder;
	import javax.xml.parsers.DocumentBuilderFactory;
    import org.w3c.dom.Document;
	import org.w3c.dom.Element;
	import org.w3c.dom.Node;
	import org.w3c.dom.NodeList;


	public class xmlFileReader {

		public static void main(String[] args) throws Exception {
			try{
				String filePath = "C:\\Users\\Kavya\\eclipse-workspace\\ZoomMDAutomation\\src\\res\\testdata.xml";
				File file = new File(filePath);
				DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
				DocumentBuilder dBuilder = dbf.newDocumentBuilder();
				Document doc = dBuilder.parse(file);
				doc.getDocumentElement().normalize();
			    System.out.println(doc.getDocumentElement().getNodeName());
				NodeList nodeList = doc.getElementsByTagName("testcase");
				System.out.println(nodeList);
				int tLength = nodeList.getLength();
				System.out.println(tLength);
			
			for(int i=0; i<tLength; i++){
					Node node = nodeList.item(i);
					
					if(node.getNodeType()==Node.ELEMENT_NODE){
						Element element = (Element)node;
						System.out.println("Account No: "+element.getAttribute("id"));
						System.out.println("First Name: "+element.getElementsByTagName("firstname").item(0).getTextContent());
						System.out.println("Last Name: "+element.getElementsByTagName("lastname").item(0).getTextContent());
						System.out.println("Balance: "+element.getElementsByTagName("balance").item(0).getTextContent());
					}
					
				}
			}catch (Exception e){
				e.printStackTrace();
			}
		System.out.println(readData(0, "lastname"));
		}

	
	
	public static String readData(int nodeNum, String tagname)throws Exception {
		String data = "";
		try {
			String filePath = "C:\\Users\\Kavya\\eclipse-workspace\\ZoomMDAutomation\\src\\res\\testdata.xml";
			File file = new File(filePath);
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder dBuilder = dbf.newDocumentBuilder();
			Document doc = dBuilder.parse(file);
			doc.getDocumentElement().normalize();
		    System.out.println(doc.getDocumentElement().getNodeName());
			NodeList nodeList = doc.getElementsByTagName("testcase");
			System.out.println(nodeList);
			int tLength = nodeList.getLength();
			System.out.println(tLength);
			Node node = nodeList.item(nodeNum);	
			if(node.getNodeType()==Node.ELEMENT_NODE){
			Element element = (Element)node;
	        data = element.getElementsByTagName(tagname).item(0).getTextContent();
			}
		}
		 catch (Exception e) {
			System.out.println("Exception in readStringData " + e.getMessage());
			throw e;
		}
		return data;
	}
	}
