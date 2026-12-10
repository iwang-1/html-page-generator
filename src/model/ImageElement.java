package model;

public class ImageElement extends TagElement{
	
	private String imageURL;

	public ImageElement(String imageURL, int width, int height,String alt, String attributes) {
		super("img",false,null,"src=\""+imageURL+"\" width=\""+width+"\" height=\""+height+"\"alt=\""+alt+"\""+noAttributes(attributes));
		this.imageURL=imageURL;

	}
	
	//if there are no attributes then changes attributes to ""
	private static String noAttributes(String attributes) {
		if(attributes==null) {
			return "";
		}
		return attributes;
	}

	public String getImageURL() {
		return imageURL;
	}
	
}
