package io.objectbox.annotation;

import io.objectbox.converter.PropertyConverter;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.CLASS)
@Target({ElementType.FIELD})
public @interface Convert {
   Class<? extends PropertyConverter> converter();

   Class dbType();
}
