package io.github.huawenda.m3e.components.toggle

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * 选择逻辑的纯函数测试：组件本身只负责渲染，选中集合怎么变由这里保证。
 */
class NextSelectionTest {

    @Test
    fun `multi select adds and removes`() {
        assertEquals(setOf("a", "b"), nextSelection(setOf("a"), "b", multiSelect = true))
        assertEquals(setOf("b"), nextSelection(setOf("a", "b"), "a", multiSelect = true))
    }

    @Test
    fun `single select replaces previous`() {
        assertEquals(setOf("b"), nextSelection(setOf("a"), "b", multiSelect = false))
    }

    @Test
    fun `single select keeps value when deselect is disabled`() {
        assertEquals(setOf("a"), nextSelection(setOf("a"), "a", multiSelect = false))
    }

    @Test
    fun `single select clears when deselect is allowed`() {
        assertEquals(
            emptySet<String>(),
            nextSelection(setOf("a"), "a", multiSelect = false, allowDeselect = true),
        )
    }

    @Test
    fun `selecting from empty set works`() {
        assertEquals(setOf("x"), nextSelection(emptySet(), "x", multiSelect = false))
    }
}
