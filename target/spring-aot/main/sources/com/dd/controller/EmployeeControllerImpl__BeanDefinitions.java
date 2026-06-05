package com.dd.controller;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.InstanceSupplier;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link EmployeeControllerImpl}.
 */
@Generated
public class EmployeeControllerImpl__BeanDefinitions {
  /**
   * Get the bean definition for 'employeeControllerImpl'.
   */
  public static BeanDefinition getEmployeeControllerImplBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(EmployeeControllerImpl.class);
    InstanceSupplier<EmployeeControllerImpl> instanceSupplier = InstanceSupplier.using(EmployeeControllerImpl::new);
    instanceSupplier = instanceSupplier.andThen(EmployeeControllerImpl__Autowiring::apply);
    beanDefinition.setInstanceSupplier(instanceSupplier);
    return beanDefinition;
  }
}
