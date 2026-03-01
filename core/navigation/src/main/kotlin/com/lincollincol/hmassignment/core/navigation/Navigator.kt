package com.lincollincol.hmassignment.core.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

class Navigator(val stack: NavBackStack<NavKey>) {

    fun navigate(key: NavKey) = stack.add(key)

    fun back() = stack.removeLastOrNull()

}