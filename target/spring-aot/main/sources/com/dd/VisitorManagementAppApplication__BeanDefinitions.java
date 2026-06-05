package com.dd;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link VisitorManagementAppApplication}.
 */
@Generated
public class VisitorManagementAppApplication__BeanDefinitions {
  /**
   * Get the bean definition for 'visitorManagementAppApplication'.
   */
  public static BeanDefinition getVisitorManagementAppApplicationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(VisitorManagementAppApplication.class);
    beanDefinition.setInstanceSupplier(VisitorManagementAppApplication::new);
    return beanDefinition;
  }
}
