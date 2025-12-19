plugins {
    // Tidak menambahkan plugin yang memerlukan repositories di sini
}

// contoh task global
tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
