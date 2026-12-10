# html-page-generator

Builds HTML pages from an element class hierarchy in Java.

```bash
javac -d out $(find . -name '*.java')
java -cp out Main
```

`TagElement` is the base; headings, paragraphs, anchors, images, ordered and unordered lists and tables extend it, and elements nest. `WebPage` renders the document with indentation, writes it to a file, looks elements up by generated id, and reports per-type counts and table utilization. `test/Main.java` builds a page and checks the output.
