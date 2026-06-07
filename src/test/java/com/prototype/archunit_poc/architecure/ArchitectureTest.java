package com.prototype.archunit_poc.architecure;

import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

@AnalyzeClasses(packages = "com.prototype.archunit_poc")
public class ArchitectureTest {

    @ArchTest
    static final ArchRule controllers_should_not_access_repositories =
            classes()
                    .that().resideInAPackage("..controller..")
                    .should().onlyAccessClassesThat()
                    .resideInAnyPackage(
                            "..controller..",
                            "..service..",
                            "java.."
                    );
    @ArchTest
    static final ArchRule services_should_not_access_controllers =
            classes()
                    .that().resideInAPackage("..service..")
                    .should().onlyAccessClassesThat()
                    .resideInAnyPackage(
                            "..service..",
                            "..repository..",
                            "..model..",
                            "java.."
                    );

    //stricter rule:
    @ArchTest
    static final ArchRule controllers_should_not_access_repositories_version_2 =
            noClasses()
                    .that().resideInAPackage("..controller..")
                    .should().dependOnClassesThat()
                    .resideInAPackage("..repository..");

    //enterprise level:

    @ArchTest
    static final ArchRule getLayered_architecture = layeredArchitecture()
            .consideringOnlyDependenciesInLayers()
            .layer("Controller").definedBy("..controller..")
            .layer("Service").definedBy("..service..")
            .layer("Repository").definedBy("..repository..")
            .layer("Model").definedBy("..model..")

            .whereLayer("Controller").mayOnlyAccessLayers("Service", "Model")
            .whereLayer("Service").mayOnlyAccessLayers("Repository", "Model")
            .whereLayer("Repository").mayOnlyAccessLayers("Model")
            .whereLayer("Model").mayNotAccessAnyLayer();

}
