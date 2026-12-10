package org.jqassistant.plugin.xmi;

import java.io.File;
import java.util.Map;

import com.buschmais.jqassistant.core.store.api.model.Descriptor;
import com.buschmais.jqassistant.core.test.plugin.AbstractPluginIT;
import com.buschmais.jqassistant.plugin.xml.api.model.XmlFileDescriptor;

import org.junit.jupiter.api.BeforeEach;

import static com.buschmais.jqassistant.core.scanner.api.DefaultScope.NONE;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Abstract base class for ITs using the XMI file "uml-elements.xmi".
 */
abstract class AbstractUMLPluginIT extends AbstractPluginIT {

    protected static final String UML_ELEMENTS_XMI_FILE = "/uml-elements.xmi";

    @Override
    protected Map<String, Object> getScannerProperties() {
        return Map.of("xml.file.include", "**.xmi");
    }

    /**
     * Scan the resource
     */
    @BeforeEach
    void scan() {
        File xmiFile = new File(getClassesDirectory(AbstractUMLPluginIT.class), UML_ELEMENTS_XMI_FILE);
        Descriptor descriptor = getScanner().scan(xmiFile, UML_ELEMENTS_XMI_FILE, NONE);
        assertThat(descriptor).isNotNull()
                .isInstanceOf(XmlFileDescriptor.class);
    }
}
