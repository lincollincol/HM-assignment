package com.lincollincol.hmassignment.core.common.extensions

import java.util.Locale

fun String?.capitalized(locale: Locale = Locale.getDefault()) =
    this?.replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }