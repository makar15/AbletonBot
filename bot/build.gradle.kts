plugins {
    kotlin("jvm")
    application
}

dependencies {
    implementation("org.telegram:telegrambots:6.9.7.1")
    implementation("org.slf4j:slf4j-simple:2.0.17")
}

application {
    mainClass.set("org.makar.bot.ableton.MainKt")
}
