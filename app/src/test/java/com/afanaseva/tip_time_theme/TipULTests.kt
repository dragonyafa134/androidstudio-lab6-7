package com.afanaseva.tip_time_theme

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import com.afanaseva.tip_time_theme.ui.theme.Tip_Time_ThemeTheme
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat


class TipULTests {
    @get:Rule
    val composeTestRule = createComposeRule()


    @Test
    fun calculate_20_percent_tip(){
        composeTestRule.setContent{
            Tip_Time_ThemeTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TipTimeLayout()
                }
            }
        }
        composeTestRule.onNodeWithText("Bill Amount")
            .performTextInput("10")
        composeTestRule.onNodeWithText("Tip Percentage")
            .performTextInput("20")
        val expectedTip = NumberFormat.getNumberInstance().format(2)
        composeTestRule.onNodeWithText("Tip Amount $expectedTip").assertExists("no node with thist")
    }
}