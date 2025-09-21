package org.slf4j.impl;

import org.slf4j.ILoggerFactory;
import org.slf4j.spi.LoggerFactoryBinder;

public class StaticLoggerBinder implements LoggerFactoryBinder {
   public static String REQUESTED_API_VERSION = "1.6.99";
   private static final StaticLoggerBinder SINGLETON = new StaticLoggerBinder();
   private static final String loggerFactoryClassStr = AndroidLoggerFactory.class.getName();
   private final ILoggerFactory loggerFactory = new AndroidLoggerFactory();

   private StaticLoggerBinder() {
   }

   public static StaticLoggerBinder getSingleton() {
      return SINGLETON;
   }

   @Override
   public ILoggerFactory getLoggerFactory() {
      return this.loggerFactory;
   }

   @Override
   public String getLoggerFactoryClassStr() {
      return loggerFactoryClassStr;
   }
}
