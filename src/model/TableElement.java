package model;

public class TableElement extends TagElement{
	Element[][]elements;
	double tableUtilization;

	public TableElement(int rows,int cols,String attributes) {
		super("table",true,null,attributes);
		elements=new Element[rows][cols];
		tableUtilization=0;

	}

	public void addItem​(int rowIndex,int colIndex,Element item) {
		elements[rowIndex][colIndex]=item;
		tableUtilization++;
	}

	public double getTableUtilization() {
		return tableUtilization/(elements.length*elements[0].length)*100;
	}

	public String genHTML​(int indentation){
		
		String toReturn="\n";

		for(int row=0;row<elements.length;row++) {
			toReturn+=Utilities.spaces(indentation)+"<tr>";

			for(int col=0;col<elements[0].length;col++) {
				if(elements[row][col]!=null) {
					toReturn+="<td>"+elements[row][col].genHTML​(0)+"</td>";
				}
				else {
					toReturn+="<td></td>";
				}
				
			}
			toReturn+="</tr>\n";
		}
		return this.getStartTag()+toReturn+this.getEndTag();
		
	}

}
