package model;

import java.util.ArrayList;

public class WebPage implements Comparable<WebPage>{
	
	private ArrayList<Element>page;
	private String title;

	public WebPage(String title){
		this.title=title;
		page=new ArrayList<Element>();
		
	}

	public int addElement​(Element element) {
		
		page.add(element);
		if(element instanceof TagElement) {
			return ((TagElement) element).getId();
		}
		return -1;
	}

	public String getWebPageHTML​(int indentation){
		String toReturn="<!doctype html>\n"
				+ "<html>\n"
				+ "   <head>\n"
				+ "      <meta charset=\"utf-8\"/>\n"
				+ "      <title>"+title+"</title>\n"
				+ "   </head>\n"
				+ "   <body>";
		for(Element val:page) {
			toReturn+=val.genHTML​(indentation)+"\n";
		}
		return toReturn+"   </body>\n"
				+ "</html>";
	}

	public void writeToFile​(String filename,int indentation) {
		Utilities.writeToFile(filename, this.getWebPageHTML​(indentation));
	}

	public Element findElem​(int id) {
		for(Element val:page) {

			if(val instanceof TagElement) {

				if(((TagElement) val).getId()==id) {
					return val;
				}
			}
		}
		return null;
	}

	public String stats(){
		int lcount=0;
		int pcount=0;
		int tcount=0;
		double tableU=0;

		for(Element val:page) {
			if(val instanceof ListElement) {
				lcount++;
			}
			if(val instanceof ParagraphElement) {
				pcount++;
			}
			if(val instanceof TableElement) {
				tcount++;
				tableU+=((TableElement) val).getTableUtilization();
			}
		}
		return "List Count: "+lcount+"\nParagraph Count: "+pcount+"\nTable Count: "+tcount+"\nTableElement Utilization: "+tableU/tcount;

	}

	public static void enableId​(boolean choice) {
		TagElement.enableId(choice);
	}

	public int compareTo(WebPage webPage){
		return this.title.compareTo(webPage.title);
	}

}
