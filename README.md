# html-page-generator

[![CI](https://github.com/iwang-1/html-page-generator/actions/workflows/ci.yml/badge.svg)](https://github.com/iwang-1/html-page-generator/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)

Builds HTML pages from an element class hierarchy in Java.

```bash
javac -d out $(find . -name '*.java')
java -cp out Main
```

`TagElement` is the base; headings, paragraphs, anchors, images, ordered and unordered lists and tables extend it, and elements nest. `WebPage` renders the document with indentation, writes it to a file, looks elements up by generated id, and reports per-type counts and table utilization. `test/Main.java` builds a page and checks the output.
