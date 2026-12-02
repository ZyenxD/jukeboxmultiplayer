package com.neigapps.jukeboxmultiplayer

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform