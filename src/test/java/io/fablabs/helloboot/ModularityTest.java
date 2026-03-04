package io.fablabs.helloboot;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

class ModularityTest {

    // 1. Analyze the application structure starting from the main class
    ApplicationModules modules = ApplicationModules.of(HelloBootApplication.class);

    @Test
    void verifiesModularStructure() {
        // 2. This checks for cyclic dependencies and encapsulation violations
        modules.verify();
    }

    @Test
    void createModuleDocumentation() {
        // 3. This generates architectural diagrams (PlantUML) and a "Canvas" 
        // in the 'target/modulith-docs' folder.
        new Documenter(modules).writeDocumentation();
    }
}
