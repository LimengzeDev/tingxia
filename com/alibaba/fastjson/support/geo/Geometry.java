package com.alibaba.fastjson.support.geo;

import com.alibaba.fastjson.annotation.JSONType;

@JSONType(
   seeAlso = {GeometryCollection.class, LineString.class, MultiLineString.class, Point.class, MultiPoint.class, Polygon.class, MultiPolygon.class, Feature.class, FeatureCollection.class},
   typeKey = "type"
)
public abstract class Geometry {
   private double[] bbox;
   private final String type;

   protected Geometry(String var1) {
      this.type = var1;
   }

   public double[] getBbox() {
      return this.bbox;
   }

   public String getType() {
      return this.type;
   }

   public void setBbox(double[] var1) {
      this.bbox = var1;
   }
}
