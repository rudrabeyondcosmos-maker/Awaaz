// Top-level build file. Configuration common to all sub-projects/modules
// goes here. Plugins are declared but not applied at the root.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
}
