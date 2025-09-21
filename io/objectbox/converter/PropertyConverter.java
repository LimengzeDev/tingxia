package io.objectbox.converter;

public interface PropertyConverter<P, D> {
   D convertToDatabaseValue(P var1);

   P convertToEntityProperty(D var1);
}
