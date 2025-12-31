package com.pompa.pompascraper

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class PompaScraperApplication

fun main(args: Array<String>) {
    runApplication<PompaScraperApplication>(*args)
}
