package model;

public class TagElement implements Element{

	private int id=1;
	private static int idCounter=1;
	private static boolean genID=true;
	
	private String tagName;
	private boolean endTag;
	private Element content;
	private String attributes;

	public TagElement(String tagName, boolean endTag, Element content, String attributes) {

		if(genID) {
			this.id = idCounter++;
		}
		
		this.tagName=tagName;
		this.endTag=endTag;
		this.content=content;

		if(attributes==null) {
			this.attributes="";
		}
		else {
			this.attributes=attributes;
		}

	}

	public static void enableId(boolean choice) {
		genID=choice;

	}

	public String genHTML​(int indentation) {
		
		if(content==null) {
			return Utilities.spaces(indentation)+getStartTag()+getEndTag();
			
		}
		
		return Utilities.spaces(indentation)+getStartTag()+content.genHTML​(0)+getEndTag();
	}

	public String getEndTag() {
		if(endTag) {
			return "</"+tagName+ ">";
		}
		return "";
	}

	public int getId() {
		return id;
	}

	public String getStartTag() {

		if(genID) {
			return "<"+tagName+" id=\""+this.getStringId()+"\" "+attributes+">";
		}
		return "<"+tagName+" "+attributes+">";

	}

	public String getStringId() {
		return tagName+id;
	}

	public static void resetIds() {
		idCounter=1;
		
	}

	public void setAttributes​(String attributes) {
		this.attributes=attributes;
	}
}
