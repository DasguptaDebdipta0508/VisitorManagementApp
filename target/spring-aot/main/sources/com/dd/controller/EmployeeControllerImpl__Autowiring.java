package com.dd.controller;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.AutowiredFieldValueResolver;
import org.springframework.beans.factory.support.RegisteredBean;

/**
 * Autowiring for {@link EmployeeControllerImpl}.
 */
@Generated
public class EmployeeControllerImpl__Autowiring {
  /**
   * Apply the autowiring.
   */
  public static EmployeeControllerImpl apply(RegisteredBean registeredBean,
      EmployeeControllerImpl instance) {
    AutowiredFieldValueResolver.forRequiredField("empService").resolveAndSet(registeredBean, instance);
    AutowiredFieldValueResolver.forRequiredField("empMapper").resolveAndSet(registeredBean, instance);
    return instance;
  }
}
