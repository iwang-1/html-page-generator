package model;

import java.util.ArrayList;

public class ParagraphElement extends TagElement{

	ArrayList<Element> elements;

	public ParagraphElement(String attributes) {
		super("p",true,null,attributes);
		elements=new ArrayList<Element>();
	}

	public void addItem​(Element item) {
		elements.add(item);
	}

	public String genHTML​(int indentation){

		String toReturn = "\n";
		for(Element val:elements) {
			toReturn+=val.genHTML​(1)+"\n";
		}
		
		return Utilities.spaces(indentation)+this.getStartTag()+toReturn+this.getEndTag();
	}
}
