package com.google.android.exoplayer2.util;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.annotation.Nonnull;
import javax.annotation.meta.TypeQualifierDefault;
import javax.annotation.meta.When;

@Retention(RetentionPolicy.CLASS)
@Nonnull(
   when = When.UNKNOWN
)
@TypeQualifierDefault({ElementType.TYPE_USE})
public @interface UnknownNull {
}
