package model;

public class AnchorElement extends TagElement{

	private String url;
	private String linkText;

	public AnchorElement(String url, String linkText, String attributes){

		super("a",true,null,"href=\""+url+"\""+noAttributes(attributes));

		this.url=url;
		this.linkText=linkText;
		
	}
	
	//checks if there attributes are null, if null returns ""
	private static String noAttributes(String attributes) {
		if(attributes==null) {
			return "";
		}
		return attributes;
	}

	public String genHTML​(int indentation) {
		return Utilities.spaces(indentation)+this.getStartTag()+linkText+this.getEndTag();
	}

	public String getLinkText() {
		
		return linkText;
		
	}

	public String getUrlText() {
		
		return url;
	}
}
