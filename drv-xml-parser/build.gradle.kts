plugins {
    alias(libs.plugins.kotlin)
}

dependencies {
    api(project(":drv-xml-model"))

    implementation(libs.bundles.jackson.xml)

    testImplementation(testFixtures(project(":common-test")))
    testImplementation(libs.bundles.test)
}
