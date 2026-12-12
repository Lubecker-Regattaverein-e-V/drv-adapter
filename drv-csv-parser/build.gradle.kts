plugins {
    alias(libs.plugins.kotlin)
}

dependencies {
    api(project(":drv-csv-model"))

    implementation(libs.bundles.jackson.csv)

    testImplementation(testFixtures(project(":common-test")))
    testImplementation(libs.bundles.test)
}
