/*
 * Copyright (C) 2026 FlorisBoard contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.patrickgold.florisboard.ime.nlp.han

/**
 * Small offline starter codebook for standard Xiaohe/Flypy double-pinyin.
 * Keys are concatenated two-key syllables; this is not a full language model.
 */
internal object FlypyCodebook {
    private val entries = mapOf(
        "ni" to listOf("你", "呢", "泥", "拟"),
        "hk" to listOf("好", "号", "豪", "浩"),
        "nihk" to listOf("你好"),
        "wo" to listOf("我", "窝", "握"),
        "de" to listOf("的", "得", "地"),
        "wode" to listOf("我的"),
        "ma" to listOf("吗", "妈", "马"),
        "bu" to listOf("不", "部", "步"),
        "ui" to listOf("是", "时", "事", "市"),
        "ta" to listOf("他", "她", "它"),
        "mf" to listOf("们", "门"),
        "womf" to listOf("我们"),
        "rf" to listOf("人", "任"),
        "vs" to listOf("中", "种", "重"),
        "go" to listOf("国", "过"),
        "vsgo" to listOf("中国"),
        "zl" to listOf("在", "再"),
        "jm" to listOf("见", "间", "件"),
        "zljm" to listOf("再见"),
        "xx" to listOf("谢", "些"),
        "xxxx" to listOf("谢谢"),
        "bz" to listOf("北", "被"),
        "jy" to listOf("京", "经"),
        "bzjy" to listOf("北京"),
        "uh" to listOf("上", "商"),
        "hl" to listOf("海", "还"),
        "uhhl" to listOf("上海"),
        "qy" to listOf("请", "情", "清"),
        "is" to listOf("重", "充"),
        "isqy" to listOf("重庆"),
        "dv" to listOf("对"),
        "qi" to listOf("起", "气", "期"),
        "dvbuqi" to listOf("对不起"),
        "xm" to listOf("先", "现"),
        "tm" to listOf("天", "田"),
        "xmtm" to listOf("先天"),
        "my" to listOf("明", "名"),
        "mytm" to listOf("明天"),
        "zk" to listOf("早", "找"),
        "zkuhhk" to listOf("早上好"),
        "gs" to listOf("工", "公"),
        "zo" to listOf("做", "作"),
        "gszo" to listOf("工作"),
        "yb" to listOf("有", "又"),
        "dm" to listOf("点", "电"),
        "ub" to listOf("手", "收"),
        "ji" to listOf("机", "几"),
        "jq" to listOf("就", "九"),
        "ke" to listOf("可", "科"),
        "yi" to listOf("一", "以", "已"),
        "ba" to listOf("吧", "八"),
        "da" to listOf("大", "打"),
        "xc" to listOf("小"),
        "xn" to listOf("新", "心"),
        "pg" to listOf("朋"),
        "jw" to listOf("家", "加"),
        "wf" to listOf("问", "文"),
        "tr" to listOf("提", "题"),
        "uu" to listOf("书", "输"),
        "zi" to listOf("字", "自"),
        "dvbuqi" to listOf("对不起"),
        "xmzl" to listOf("现在"),
        "bzjy" to listOf("北京"),
        "uhhl" to listOf("上海"),
        "gszo" to listOf("工作")
    )

    fun lookup(code: String): List<String> = entries[code] ?: emptyList()
}
