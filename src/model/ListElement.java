package model;

import java.util.ArrayList;

public class ListElement extends TagElement{
	
	ArrayList<Element> elements;

	public ListElement(boolean ordered, String attributes){
		super(isOrdered(ordered),true,null,attributes);
		elements=new ArrayList<Element>();
	}

	private static String isOrdered(boolean ordered) {
		if(ordered==true) {
			return "ol";
		}
		return "ul";
	}

	public void addItem​(Element item) {
		elements.add(item);
	}

	public String genHTML​(int indentation){

		String toReturn = "\n";
		for(Element val:elements) {
			toReturn+="<li>\n"+val.genHTML​(2)+"\n</li>\n";
		}
		
		return Utilities.spaces(indentation)+this.getStartTag()+toReturn+this.getEndTag();
	}
}
