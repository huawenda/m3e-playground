package io.github.huawenda.m3e.sample.ui.registry

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * 注册表的结构约束。这类断言不依赖 Android framework，可在 JVM 上直接跑，
 * 用来防止「加组件时忘了改 key」或「key 重复导致 LazyColumn 状态错乱」。
 */
class SectionRegistryTest {

    @Test
    fun `registry is not empty`() {
        assertTrue("注册表至少应有一个区块", sections.isNotEmpty())
    }

    @Test
    fun `keys are unique and kebab-case`() {
        val keys = sections.map { it.key }
        assertEquals("key 必须唯一，否则 LazyColumn 会复用错位", keys.size, keys.toSet().size)
        keys.forEach { key ->
            assertTrue("key 需为 kebab-case：$key", Regex("^[a-z][a-z0-9-]*$").matches(key))
        }
    }

    @Test
    fun `titles and notes are filled`() {
        sections.forEach { section ->
            assertTrue("${section.key} 缺少 title", section.title.isNotBlank())
            assertTrue("${section.key} 缺少 note", section.note.isNotBlank())
        }
    }

    @Test
    fun `core showcase is the first section`() {
        assertEquals("core-showcase", sections.first().key)
    }
}
