version = "1.0.0-SNAPSHOT"

dependencies {
    compileOnly(project(":paper-api"))
    compileOnly("net.fabricmc:sponge-mixin:0.17.5+mixin.0.8.7")
}

tasks.processResources {
    val props = mapOf(
        "version" to project.version,
        "apiversion" to "\"${rootProject.providers.gradleProperty("apiVersion").get()}\"",
    )
    inputs.properties(props)
    filesMatching("paper-plugin.yml") {
        expand(props)
    }
}
