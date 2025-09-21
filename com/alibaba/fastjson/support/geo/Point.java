package com.alibaba.fastjson.support.geo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;

@JSONType(
   orders = {"type", "bbox", "coordinates"},
   typeName = "Point"
)
public class Point extends Geometry {
   private double latitude;
   private double longitude;

   public Point() {
      super("Point");
   }

   public double[] getCoordinates() {
      return new double[]{this.longitude, this.latitude};
   }

   @JSONField(
      serialize = false
   )
   public double getLatitude() {
      return this.latitude;
   }

   @JSONField(
      serialize = false
   )
   public double getLongitude() {
      return this.longitude;
   }

   public void setCoordinates(double[] var1) {
      if (var1 != null && var1.length != 0) {
         if (var1.length == 1) {
            this.longitude = var1[0];
         } else {
            this.longitude = var1[0];
            this.latitude = var1[1];
         }
      } else {
         this.longitude = 0.0;
         this.latitude = 0.0;
      }
   }

   @JSONField(
      deserialize = false
   )
   public void setLatitude(double var1) {
      this.latitude = var1;
   }

   @JSONField(
      deserialize = false
   )
   public void setLongitude(double var1) {
      this.longitude = var1;
   }
}
