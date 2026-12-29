package com.adobe.aem.tutorial.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.factory.ModelFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import io.wcm.testing.mock.aem.junit5.AemContext;
import io.wcm.testing.mock.aem.junit5.AemContextExtension;

@ExtendWith(AemContextExtension.class)
class SlingEmployeeDetailsModelTest {
    
    private final AemContext aemContext = new AemContext();
    SlingEmployeeDetailsModel slingEmployeeDetailsModel;
 
    @BeforeEach
    void setUp() {
         aemContext.addModelsForClasses(SlingEmployeeDetailsModel.class);
        aemContext.load().json("/components/slingEmployeeDetails/slingEmployeeDetailsModel.json", "/Component");
        Resource resource = aemContext.resourceResolver().getResource("/Component/data");
        slingEmployeeDetailsModel = aemContext.getService(ModelFactory.class).createModel(resource, SlingEmployeeDetailsModel.class);
    }

    @Test
    void testGetName() {
        String expected = "Sindhu";
        String actual = slingEmployeeDetailsModel.getName();
        org.junit.jupiter.api.Assertions.assertEquals(expected, actual);
    }

    @Test
    void testGetAge() {
        String expected = "25";
        String actual = slingEmployeeDetailsModel.getAge();
        org.junit.jupiter.api.Assertions.assertEquals(expected, actual);
    }

    @Test
    void testGetPhonenumber() {
        String expected = "9789393933";
        String actual = slingEmployeeDetailsModel.getPhonenumber();
        org.junit.jupiter.api.Assertions.assertEquals(expected, actual);
    }

    @Test
    void testGetCompany() {
        String expected = "Accenture";
        String actual = slingEmployeeDetailsModel.getCompany();
        org.junit.jupiter.api.Assertions.assertEquals(expected, actual);
    }

    @Test
    void testGetDesignation() {
        String expected = "Software";
        String actual = slingEmployeeDetailsModel.getDesignation();
        org.junit.jupiter.api.Assertions.assertEquals(expected, actual);
    }
}
