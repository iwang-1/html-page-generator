import model.*;

public class Main {
	static void check(boolean ok, String what) {
		if (!ok) throw new AssertionError(what);
	}

	public static void main(String[] args) {
		WebPage page = new WebPage("Demo");
		page.addElement(new HeadingElement(new TextElement("Hello"), 1, null));
		ParagraphElement p = new ParagraphElement(null);
		p.addItem(new TextElement("some text "));
		p.addItem(new AnchorElement("http://example.com", "a link", null));
		page.addElement(p);
		ListElement list = new ListElement(true, null);
		list.addItem(new TextElement("one"));
		list.addItem(new TextElement("two"));
		page.addElement(list);
		TableElement table = new TableElement(2, 2, null);
		table.addItem(0, 0, new TextElement("x"));
		page.addElement(table);
		String html = page.getWebPageHTML(2);
		check(html.contains("<title>Demo</title>"), "title");
		check(html.contains(">Hello</h1>"), "heading");
		check(html.contains("<a id=\"a3\" href=\"http://example.com\">a link</a>"), "anchor");
		check(html.contains("<ol") && html.contains("<li>") && html.contains("</ol>"), "ordered list");
		check(html.contains("<tr><td>x</td><td></td></tr>"), "table row");
		check(table.getTableUtilization() == 25.0, "one of four cells filled");
		check(page.stats().contains("Table Count: 1"), "stats");
		check(page.findElem(2) != null && page.findElem(99) == null, "find by id");
		System.out.println("html generator checks passed");
	}
}
