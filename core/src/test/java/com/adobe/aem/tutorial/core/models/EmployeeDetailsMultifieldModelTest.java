package com.adobe.aem.tutorial.core.models;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.factory.ModelFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import io.wcm.testing.mock.aem.junit5.AemContext;
import io.wcm.testing.mock.aem.junit5.AemContextExtension;

@ExtendWith(AemContextExtension.class)
public class EmployeeDetailsMultifieldModelTest {
    
    private final AemContext aemContext = new AemContext();

    EmployeeDetailsMultifieldModel employeeDetailsMultifieldModel;

    @BeforeEach
    void setup() throws Exception { 
        aemContext.addModelsForClasses(EmployeeDetailsMultifieldModel.class);
        aemContext.load().json("/components/employeedetailsmultifieldcomponent/employeedetailslist.json", "/Component");
        Resource resource = aemContext.resourceResolver().getResource("/Component/data");
        employeeDetailsMultifieldModel = aemContext.getService(ModelFactory.class).createModel(resource, EmployeeDetailsMultifieldModel.class);
    }

    @Test
    void testGetname(){
        String expected="Tirumalla";
        String actual=employeeDetailsMultifieldModel.getName();
        assertEquals(expected, actual);
    }

    @Test
    void testGetage(){
        String expected="28";
        String actual=employeeDetailsMultifieldModel.getAge();
        assertEquals(expected, actual);
    }

    @Test
    void testGetphonenumber(){
        String expected="8555861198";
        String actual=employeeDetailsMultifieldModel.getPhonenumber();
        assertEquals(expected, actual);
    }

    @Test
    void testGetcompany(){
        String expected="Accenture";
        String actual=employeeDetailsMultifieldModel.getCompany();
        assertEquals(expected, actual);
    }

    @Test
    void testGetdesignation(){
        String expected="Software";
        String actual=employeeDetailsMultifieldModel.getDesignation();
        assertEquals(expected, actual);
    }   

    @Test
    void testGetskills(){
        String expected="AEM";
        String actual=employeeDetailsMultifieldModel.getSkills().getChild("item0").getValueMap().get("skill", String.class);
        assertEquals(expected, actual);
    }

}
