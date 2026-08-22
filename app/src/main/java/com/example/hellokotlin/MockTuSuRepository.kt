package com.example.hellokotlin

object MockTuSuRepository {
    val tuSuList = listOf(
        TuSu(
            id = 1,
            name = "青龙屠苏",
            description = "以青龙草为主料，辅以七味药材，具有清热解毒之效",
            category = "解毒类",
            potency = 85
        ),
        TuSu(
            id = 2,
            name = "白虎屠苏",
            description = "取白虎骨粉与三十六种草药配制，可强身健体，延年益寿",
            category = "补益类",
            potency = 92
        ),
        TuSu(
            id = 3,
            name = "朱雀屠苏",
            description = "融合朱雀火精与九种珍稀药材，专治寒症，温阳散寒",
            category = "温阳类",
            potency = 78
        )
    )
}