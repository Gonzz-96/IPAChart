package dev.gonz.ipachart

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform