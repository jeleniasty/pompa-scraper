package com.pompa.pompascraper.model

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Technology categories")
enum class TechCategories(val id: Int) {
    @Suppress("unused")
    JAVA_SCRIPT(1),
    @Suppress("unused")
    HTML(2),
    @Suppress("unused")
    PHP(3),
    @Suppress("unused")
    RUBY(4),
    @Suppress("unused")
    PYTHON(5),
    @Suppress("unused")
    JAVA(6),
    @Suppress("unused")
    NET(7),
    @Suppress("unused")
    SCALA(8),
    @Suppress("unused")
    C(9),
    @Suppress("unused")
    MOBILE(10),
    @Suppress("unused")
    TESTING(11),
    @Suppress("unused")
    DEV_OPS(12),
    @Suppress("unused")
    ADMIN(13),
    @Suppress("unused")
    UX_UI(14),
    @Suppress("unused")
    PM(15),
    @Suppress("unused")
    GAME(16),
    @Suppress("unused")
    ANALYTICS(17),
    @Suppress("unused")
    SECURITY(18),
    @Suppress("unused")
    DATA(19),
    @Suppress("unused")
    GO(20),
    @Suppress("unused")
    SUPPORT(21),
    @Suppress("unused")
    ERP(22),
    @Suppress("unused")
    ARCHITECTURE(23),
    @Suppress("unused")
    OTHER(24),
    @Suppress("unused")
    AI_ML(25)
}