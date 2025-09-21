package com.hp.hpl.sparta.xpath;

public abstract class NodeTest {
   public abstract void accept(Visitor var1) throws XPathException;

   public abstract boolean isStringValue();
}
