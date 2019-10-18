package com.cryann.mqttserver.exception;

import java.lang.annotation.*;

/**
 * @author cRyann
 * @date 2018/12/28 0028 10:46
 * @description:
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface ExceptionAnn {
    String value() default "";
}
