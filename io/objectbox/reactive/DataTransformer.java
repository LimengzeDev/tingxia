package io.objectbox.reactive;

public interface DataTransformer<FROM, TO> {
   TO transform(FROM var1) throws Exception;
}
