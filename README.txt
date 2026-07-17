This is an example of a Java Program that prints itself when run.

I coded a similar program as exercise on studying computer programming (in Pascal)
back in around 1990. A friend of me recently reminded me about that, and I was curious,
if I could do the same today without the help of Google or AI - and here is the result.
It makes use of Java text blocks (since Java 15).

After having finished it, I found out (with Google) that this is called a "quine" and,
of course, many similar solutions, e.g. on https://en.wikipedia.org/wiki/Quine_(computing)
However, writing it myself was much more fun than to search for a solution made by others.
I hope that you did enjoy reading the background story.

To compile:
  javac PrintMe.java

To run:
  java PrintMe > PrintMe.out

To compare:
  diff PrintMe.java PrintMe.out

If you saved the source file in Unix-style (just \n, not \r\n, no trailing newline ¹) the output
will be 100% identical to the source, otherwise you will encounter differences in line-ending
(use diff -w to igore them): even if a source file has Windows line endings (\r\n), the
lines within text blocks will only be terminated with newlines (\n).
¹) the file PrintMe.java happens to have exactly 500 bytes then.

You are no Java developer yourself (no JDK installed), but are still curios?
Use an Online Java Compiler like JDoodle to compile and run PrintMe.java
(output may contain leading/trailing whitespace or changed line-delimiters).

Author: Michael Pichler.
Version 1.0 of 6. 6. 2026.
License: GNU GPL - redistribution in source code only :-)
