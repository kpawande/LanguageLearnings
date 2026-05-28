package com.example.learninglanguages.rules

import android.annotation.SuppressLint
import androidx.annotation.VisibleForTesting
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.rules.TestWatcher
import org.junit.runner.Description

@ExperimentalCoroutinesApi
@VisibleForTesting
class CoroutinesDispatcherTestRule(val dispatcher: TestDispatcher = StandardTestDispatcher()): TestWatcher() {
    @SuppressLint("VisibleForTests")
    override fun starting(description: Description?) {
        Dispatchers.setMain(dispatcher)
    }

    @SuppressLint("VisibleForTests")
    override fun finished(description: Description?) {
        Dispatchers.resetMain()
    }
}
