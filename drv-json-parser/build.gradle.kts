plugins {
    alias(libs.plugins.kotlin)
}

dependencies {
    api(project(":drv-json-model"))

    implementation(libs.jackson.module.kotlin)

    testImplementation(testFixtures(project(":common-test")))
    testImplementation(libs.bundles.test)
}
