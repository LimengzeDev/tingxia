package org.litepal;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.litepal.annotation.Column;
import org.litepal.crud.LitePalSupport;
import org.litepal.crud.model.AssociationsInfo;
import org.litepal.exceptions.DatabaseGenerateException;
import org.litepal.parser.LitePalAttr;
import org.litepal.tablemanager.model.AssociationsModel;
import org.litepal.tablemanager.model.ColumnModel;
import org.litepal.tablemanager.model.GenericModel;
import org.litepal.tablemanager.model.TableModel;
import org.litepal.tablemanager.typechange.BlobOrm;
import org.litepal.tablemanager.typechange.BooleanOrm;
import org.litepal.tablemanager.typechange.DateOrm;
import org.litepal.tablemanager.typechange.DecimalOrm;
import org.litepal.tablemanager.typechange.NumericOrm;
import org.litepal.tablemanager.typechange.OrmChange;
import org.litepal.tablemanager.typechange.TextOrm;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;

public abstract class LitePalBase {
   private static final int GET_ASSOCIATIONS_ACTION = 1;
   private static final int GET_ASSOCIATION_INFO_ACTION = 2;
   public static final String TAG = "LitePalBase";
   private Map<String, List<Field>> classFieldsMap;
   private Map<String, List<Field>> classGenericFieldsMap;
   private Collection<AssociationsInfo> mAssociationInfos;
   private Collection<AssociationsModel> mAssociationModels;
   private Collection<GenericModel> mGenericModels;
   private OrmChange[] typeChangeRules = new OrmChange[]{new NumericOrm(), new TextOrm(), new BooleanOrm(), new DecimalOrm(), new DateOrm(), new BlobOrm()};

   public LitePalBase() {
      this.classFieldsMap = new HashMap<>();
      this.classGenericFieldsMap = new HashMap<>();
   }

   private void addIntoAssociationInfoCollection(String var1, String var2, String var3, Field var4, Field var5, int var6) {
      AssociationsInfo var7 = new AssociationsInfo();
      var7.setSelfClassName(var1);
      var7.setAssociatedClassName(var2);
      var7.setClassHoldsForeignKey(var3);
      var7.setAssociateOtherModelFromSelf(var4);
      var7.setAssociateSelfFromOtherModel(var5);
      var7.setAssociationType(var6);
      this.mAssociationInfos.add(var7);
   }

   private void addIntoAssociationModelCollection(String var1, String var2, String var3, int var4) {
      AssociationsModel var5 = new AssociationsModel();
      var5.setTableName(DBUtility.getTableNameByClassName(var1));
      var5.setAssociatedTableName(DBUtility.getTableNameByClassName(var2));
      var5.setTableHoldsForeignKey(DBUtility.getTableNameByClassName(var3));
      var5.setAssociationType(var4);
      this.mAssociationModels.add(var5);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void analyzeClassFields(String var1, int var2) {
      ClassNotFoundException var10000;
      label50: {
         int var4;
         Field[] var6;
         try {
            var6 = Class.forName(var1).getDeclaredFields();
            var4 = var6.length;
         } catch (ClassNotFoundException var11) {
            var10000 = var11;
            boolean var10001 = false;
            break label50;
         }

         int var3 = 0;

         while (true) {
            if (var3 >= var4) {
               return;
            }

            Field var5 = var6[var3];

            label52: {
               Column var7;
               try {
                  if (!this.isNonPrimitive(var5)) {
                     break label52;
                  }

                  var7 = var5.getAnnotation(Column.class);
               } catch (ClassNotFoundException var10) {
                  var10000 = var10;
                  boolean var14 = false;
                  break;
               }

               if (var7 != null) {
                  try {
                     if (var7.ignore()) {
                        break label52;
                     }
                  } catch (ClassNotFoundException var9) {
                     var10000 = var9;
                     boolean var15 = false;
                     break;
                  }
               }

               try {
                  this.oneToAnyConditions(var1, var5, var2);
                  this.manyToAnyConditions(var1, var5, var2);
               } catch (ClassNotFoundException var8) {
                  var10000 = var8;
                  boolean var16 = false;
                  break;
               }
            }

            var3++;
         }
      }

      ClassNotFoundException var12 = var10000;
      var12.printStackTrace();
      StringBuilder var13 = new StringBuilder();
      var13.append("can not find a class named ");
      var13.append(var1);
      throw new DatabaseGenerateException(var13.toString());
   }

   private ColumnModel convertFieldToColumnModel(Field var1) {
      String var6 = this.getColumnType(var1.getType().getName());
      Column var7 = var1.getAnnotation(Column.class);
      boolean var2;
      boolean var3;
      boolean var4;
      String var5;
      if (var7 != null) {
         var3 = var7.nullable();
         var4 = var7.unique();
         var5 = var7.defaultValue();
         var2 = var7.index();
      } else {
         var5 = "";
         var2 = false;
         var3 = true;
         var4 = false;
      }

      ColumnModel var8 = new ColumnModel();
      var8.setColumnName(DBUtility.convertToValidColumnName(var1.getName()));
      var8.setColumnType(var6);
      var8.setNullable(var3);
      var8.setUnique(var4);
      var8.setDefaultValue(var5);
      var8.setHasIndex(var2);
      return var8;
   }

   private boolean isNonPrimitive(Field var1) {
      return var1.getType().isPrimitive() ^ true;
   }

   private void manyToAnyConditions(String var1, Field var2, int var3) throws ClassNotFoundException {
      if (this.isCollection(var2.getType())) {
         String var8 = this.getGenericTypeName(var2);
         if (LitePalAttr.getInstance().getClassNames().contains(var8)) {
            Field[] var9 = Class.forName(var8).getDeclaredFields();
            int var7 = var9.length;
            boolean var6 = false;
            int var4 = 0;

            while (var4 < var7) {
               boolean var5;
               Field var10 = var9[var4];
               var5 = var6;
               label53:
               if (!Modifier.isStatic(var10.getModifiers())) {
                  Class var11 = var10.getType();
                  if (var1.equals(var11.getName())) {
                     if (var3 == 1) {
                        this.addIntoAssociationModelCollection(var1, var8, var8, 2);
                     } else if (var3 == 2) {
                        this.addIntoAssociationInfoCollection(var1, var8, var8, var2, var10, 2);
                     }
                  } else {
                     var5 = var6;
                     if (!this.isCollection(var11)) {
                        break label53;
                     }

                     var5 = var6;
                     if (!var1.equals(this.getGenericTypeName(var10))) {
                        break label53;
                     }

                     if (var3 == 1) {
                        if (var1.equalsIgnoreCase(var8)) {
                           GenericModel var13 = new GenericModel();
                           var13.setTableName(DBUtility.getGenericTableName(var1, var2.getName()));
                           var13.setValueColumnName(DBUtility.getM2MSelfRefColumnName(var2));
                           var13.setValueColumnType("integer");
                           var13.setValueIdColumnName(DBUtility.getGenericValueIdColumnName(var1));
                           this.mGenericModels.add(var13);
                        } else {
                           this.addIntoAssociationModelCollection(var1, var8, null, 3);
                        }
                     } else if (var3 == 2 && !var1.equalsIgnoreCase(var8)) {
                        this.addIntoAssociationInfoCollection(var1, var8, null, var2, var10, 3);
                     }
                  }

                  var5 = true;
               }

               var4++;
               var6 = var5;
            }

            if (!var6) {
               if (var3 == 1) {
                  this.addIntoAssociationModelCollection(var1, var8, var8, 2);
               } else if (var3 == 2) {
                  this.addIntoAssociationInfoCollection(var1, var8, var8, var2, null, 2);
               }
            }
         } else if (BaseUtility.isGenericTypeSupported(var8) && var3 == 1) {
            GenericModel var12 = new GenericModel();
            var12.setTableName(DBUtility.getGenericTableName(var1, var2.getName()));
            var12.setValueColumnName(DBUtility.convertToValidColumnName(var2.getName()));
            var12.setValueColumnType(this.getColumnType(var8));
            var12.setValueIdColumnName(DBUtility.getGenericValueIdColumnName(var1));
            this.mGenericModels.add(var12);
         }
      }
   }

   private void oneToAnyConditions(String var1, Field var2, int var3) throws ClassNotFoundException {
      Class var11 = var2.getType();
      if (LitePalAttr.getInstance().getClassNames().contains(var11.getName())) {
         Field[] var8 = Class.forName(var11.getName()).getDeclaredFields();
         int var7 = var8.length;
         boolean var5 = false;
         int var4 = 0;

         while (var4 < var7) {
            boolean var6;
            Field var10 = var8[var4];
            var6 = var5;
            label42:
            if (!Modifier.isStatic(var10.getModifiers())) {
               Class var9 = var10.getType();
               if (var1.equals(var9.getName())) {
                  if (var3 == 1) {
                     this.addIntoAssociationModelCollection(var1, var11.getName(), var11.getName(), 1);
                  } else if (var3 == 2) {
                     this.addIntoAssociationInfoCollection(var1, var11.getName(), var11.getName(), var2, var10, 1);
                  }
               } else {
                  var6 = var5;
                  if (!this.isCollection(var9)) {
                     break label42;
                  }

                  var6 = var5;
                  if (!var1.equals(this.getGenericTypeName(var10))) {
                     break label42;
                  }

                  if (var3 == 1) {
                     this.addIntoAssociationModelCollection(var1, var11.getName(), var1, 2);
                  } else if (var3 == 2) {
                     this.addIntoAssociationInfoCollection(var1, var11.getName(), var1, var2, var10, 2);
                  }
               }

               var6 = true;
            }

            var4++;
            var5 = var6;
         }

         if (!var5) {
            if (var3 == 1) {
               this.addIntoAssociationModelCollection(var1, var11.getName(), var11.getName(), 1);
            } else if (var3 == 2) {
               this.addIntoAssociationInfoCollection(var1, var11.getName(), var11.getName(), var2, null, 1);
            }
         }
      }
   }

   private void recursiveSupportedFields(Class<?> var1, List<Field> var2) {
      if (var1 != LitePalSupport.class && var1 != Object.class) {
         Field[] var7 = var1.getDeclaredFields();
         if (var7.length > 0) {
            for (Field var5 : var7) {
               Column var6 = var5.getAnnotation(Column.class);
               if ((var6 == null || !var6.ignore()) && !Modifier.isStatic(var5.getModifiers()) && BaseUtility.isFieldTypeSupported(var5.getType().getName())) {
                  var2.add(var5);
               }
            }
         }

         this.recursiveSupportedFields(var1.getSuperclass(), var2);
      }
   }

   private void recursiveSupportedGenericFields(Class<?> var1, List<Field> var2) {
      if (var1 != LitePalSupport.class && var1 != Object.class) {
         Field[] var6 = var1.getDeclaredFields();
         if (var6.length > 0) {
            for (Field var5 : var6) {
               Column var7 = var5.getAnnotation(Column.class);
               if ((var7 == null || !var7.ignore()) && !Modifier.isStatic(var5.getModifiers()) && this.isCollection(var5.getType())) {
                  String var8 = this.getGenericTypeName(var5);
                  if (BaseUtility.isGenericTypeSupported(var8) || var1.getName().equalsIgnoreCase(var8)) {
                     var2.add(var5);
                  }
               }
            }
         }

         this.recursiveSupportedGenericFields(var1.getSuperclass(), var2);
      }
   }

   protected Collection<AssociationsInfo> getAssociationInfo(String var1) {
      if (this.mAssociationInfos == null) {
         this.mAssociationInfos = new HashSet<>();
      }

      this.mAssociationInfos.clear();
      this.analyzeClassFields(var1, 2);
      return this.mAssociationInfos;
   }

   protected Collection<AssociationsModel> getAssociations(List<String> var1) {
      if (this.mAssociationModels == null) {
         this.mAssociationModels = new HashSet<>();
      }

      if (this.mGenericModels == null) {
         this.mGenericModels = new HashSet<>();
      }

      this.mAssociationModels.clear();
      this.mGenericModels.clear();
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         this.analyzeClassFields((String)var2.next(), 1);
      }

      return this.mAssociationModels;
   }

   protected String getColumnType(String var1) {
      OrmChange[] var5 = this.typeChangeRules;
      int var3 = var5.length;

      for (int var2 = 0; var2 < var3; var2++) {
         String var4 = var5[var2].object2Relation(var1);
         if (var4 != null) {
            return var4;
         }
      }

      return null;
   }

   protected String getForeignKeyColumnName(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("_id");
      return BaseUtility.changeCase(var2.toString());
   }

   protected Collection<GenericModel> getGenericModels() {
      return this.mGenericModels;
   }

   protected Class<?> getGenericTypeClass(Field var1) {
      Type var2 = var1.getGenericType();
      return var2 != null && var2 instanceof ParameterizedType ? (Class)((ParameterizedType)var2).getActualTypeArguments()[0] : null;
   }

   protected String getGenericTypeName(Field var1) {
      Class var2 = this.getGenericTypeClass(var1);
      return var2 != null ? var2.getName() : null;
   }

   protected List<Field> getSupportedFields(String var1) {
      List var2 = this.classFieldsMap.get(var1);
      if (var2 == null) {
         ArrayList var3 = new ArrayList();

         try {
            var6 = Class.forName(var1);
         } catch (ClassNotFoundException var4) {
            StringBuilder var5 = new StringBuilder();
            var5.append("can not find a class named ");
            var5.append(var1);
            throw new DatabaseGenerateException(var5.toString());
         }

         this.recursiveSupportedFields(var6, var3);
         this.classFieldsMap.put(var1, var3);
         return var3;
      } else {
         return var2;
      }
   }

   protected List<Field> getSupportedGenericFields(String var1) {
      List var2 = this.classGenericFieldsMap.get(var1);
      if (var2 == null) {
         ArrayList var3 = new ArrayList();

         try {
            var6 = Class.forName(var1);
         } catch (ClassNotFoundException var4) {
            StringBuilder var5 = new StringBuilder();
            var5.append("can not find a class named ");
            var5.append(var1);
            throw new DatabaseGenerateException(var5.toString());
         }

         this.recursiveSupportedGenericFields(var6, var3);
         this.classGenericFieldsMap.put(var1, var3);
         return var3;
      } else {
         return var2;
      }
   }

   protected TableModel getTableModel(String var1) {
      String var3 = DBUtility.getTableNameByClassName(var1);
      TableModel var2 = new TableModel();
      var2.setTableName(var3);
      var2.setClassName(var1);
      Iterator var4 = this.getSupportedFields(var1).iterator();

      while (var4.hasNext()) {
         var2.addColumnModel(this.convertFieldToColumnModel((Field)var4.next()));
      }

      return var2;
   }

   protected boolean isCollection(Class<?> var1) {
      boolean var2;
      if (!this.isList(var1) && !this.isSet(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   protected boolean isIdColumn(String var1) {
      boolean var2;
      if (!"_id".equalsIgnoreCase(var1) && !"id".equalsIgnoreCase(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   protected boolean isList(Class<?> var1) {
      return List.class.isAssignableFrom(var1);
   }

   protected boolean isPrivate(Field var1) {
      return Modifier.isPrivate(var1.getModifiers());
   }

   protected boolean isSet(Class<?> var1) {
      return Set.class.isAssignableFrom(var1);
   }
}
