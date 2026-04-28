package com.merinikolayan.intellij.changelisttest

import com.intellij.ide.starter.driver.engine.runIdeWithDriver
import com.intellij.ide.starter.junit5.hyphenateWithClass
import com.intellij.ide.starter.models.IdeInfo
import com.intellij.ide.starter.models.TestCase
import com.intellij.ide.starter.project.GitHubProject
import com.intellij.ide.starter.runner.CurrentTestMethod
import com.intellij.ide.starter.runner.Starter
import com.intellij.ide.starter.sdk.JdkDownloaderFacade.jdk21
import org.junit.jupiter.api.Test
import kotlin.time.Duration.Companion.minutes
import com.intellij.driver.sdk.ui.components.common.ideFrame
import com.intellij.driver.sdk.ui.components.settings.settingsDialog
import com.intellij.driver.sdk.ui.components.elements.button
import com.intellij.driver.sdk.ui.components.elements.checkBoxWithName
import com.intellij.driver.sdk.ui.components.elements.tree
import java.awt.event.KeyEvent

class ChangelistUiTest {
    @Test
    fun enableCreateChangelistsAutomatically() {
        val ideInfo = IdeInfo(
            executableFileName = "idea", // or "idea.exe" for Windows
            fullName = "IntelliJ IDEA Ultimate Edition",
            platformPrefix = "Idea",
            productCode = "IU"
        )

        val testContext = Starter
            .newContext(
                CurrentTestMethod.hyphenateWithClass(),
                TestCase(
                    ideInfo,
                    GitHubProject.fromGithub(
                        branchName = "master",
                        repoRelativeUrl = "JetBrains/kotlin-examples.git"
                    )
                )
            )
            .setupSdk(jdk21.toSdk())
            .prepareProjectCleanImport()

        testContext.runIdeWithDriver().useDriverAndCloseIde {
            ideFrame {
                waitForIndicators(5.minutes)
                // Open Settings
                keyboard {
                    hotKey(KeyEvent.VK_META, KeyEvent.VK_COMMA) // macOS
                    // hotKey(KeyEvent.VK_CONTROL, KeyEvent.VK_ALT, KeyEvent.VK_S) // Windows/Linux
                }
                settingsDialog {
                    // Choose "Version Control" and then "Changelists"
                    tree().clickPath("Version Control", "Changelists")
                    // Select the checkbox that is called "Create changelists automatically"
                    val checkbox = checkBoxWithName("Create changelists automatically")
                    if (!checkbox.isSelected()) {
                        checkbox.click()
                    }
                    //  Check that it is selected
                    check(checkbox.isSelected()) { "Checkbox should be checked" }
                    // Click on the OK button
                    button("OK").click()
                }
            }
        }
    }
}