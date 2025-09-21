package com.hp.hpl.sparta;

public interface ParseSource {
   ParseLog DEFAULT_LOG = new DefaultLog();
   int MAXLOOKAHEAD = 71;

   int getLineNumber();

   String getSystemId();

   @Override
   String toString();
}
