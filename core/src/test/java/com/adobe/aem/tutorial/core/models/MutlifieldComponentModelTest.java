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
class MutlifieldComponentModelTest {

    private final AemContext aemContext = new AemContext();
    MultifieldComponentModel multifieldComponentModel;

    @BeforeEach
    void setup() throws Exception { 
        aemContext.addModelsForClasses(MulifieldComponentListModel.class);
        aemContext.load().json("/components/multifieldComponent/multifieldcomponentlist.json", "/Component");
        Resource resource = aemContext.resourceResolver().getResource("/Component/data");
        multifieldComponentModel = aemContext.getService(ModelFactory.class).createModel(resource, MultifieldComponentModel.class);
    }

    @Test
    void testGetTitle() {
        String expected="Ashok";
        String actual=multifieldComponentModel.getTitle();
        assertEquals(expected, actual);
    }

    @Test
    void testGetText() {
        String expected="some text";
        String actual=multifieldComponentModel.getText();
        assertEquals(expected, actual);
    }

    @Test
    void testGetMultifieldList() {
        String expectedEyebrow="eyebrow1";
        String actualEyebrow=multifieldComponentModel.getMultifieldList().get(0).getEyebrow();
        assertEquals(expectedEyebrow, actualEyebrow);
        String expectedHeader="header1";
        String actualHeader=multifieldComponentModel.getMultifieldList().get(0).getHeader();
        assertEquals(expectedHeader, actualHeader);
    }

}