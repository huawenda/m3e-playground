package io.github.huawenda.m3e.sample.ui.sections

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.components.M3EContentCard

/** 搜索：1.5.0 的 slot + SearchBarState 用法。 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchCards() {
    M3EContentCard(
        title = "SearchBar",
        description = "输入框由 SearchBarDefaults.InputField 提供；AppBarWithSearch 的尾部参数是 scrollBehavior，不是结果区",
    ) {
        val barState = androidx.compose.material3.rememberSearchBarState()
        Box(Modifier.fillMaxWidth().height(120.dp)) {
            SearchBar(
                state = barState,
                inputField = {
                    SearchBarDefaults.InputField(
                        searchBarState = barState,
                        textFieldState = rememberTextFieldState(),
                        onSearch = {},
                    )
                },
            )
            Column {}
        }
    }
}
