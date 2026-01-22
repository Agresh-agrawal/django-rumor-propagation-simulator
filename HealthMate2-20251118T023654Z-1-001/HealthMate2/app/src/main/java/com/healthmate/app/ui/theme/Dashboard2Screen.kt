package com.healthmate.app.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.healthmate.app.R
import com.healthmate.app.utils.HealthCalculator
import com.healthmate.app.views.MealViewModel

@Composable
fun Dashboard2Screen(
    mealVM: MealViewModel,
    heightCm: Int,
    weightKg: Int,
    age: Int,
) {
    MonthlyGoalsPanel(mealVM = mealVM, heightCm = heightCm, weightKg = weightKg, age = age)
}

@Composable
fun MonthlyGoalsPanel(
    mealVM: MealViewModel,
    heightCm: Int,
    weightKg: Int,
    age: Int,
) {
    val daysInMonth = java.time.YearMonth.now().lengthOfMonth()

    // MONTHLY TARGETS
    val caloriesTarget = HealthCalculator.calculateDailyCalories(heightCm, weightKg, age) * daysInMonth
    val proteinTarget = HealthCalculator.calculateDailyProteins(weightKg) * daysInMonth
    val fatsTarget = HealthCalculator.calculateDailyFats(weightKg) * daysInMonth
    val carbsTarget = (caloriesTarget * 0.50 / 4).toInt()

    // MONTHLY VALUES
    val calories = mealVM.monthlyCalories
    val carbs = mealVM.monthlyCarbs
    val protein = mealVM.monthlyProtein
    val fats = mealVM.monthlyFats

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        Text("Monthly Goals", fontSize = 22.sp)
        Text("You can edit this any time", fontSize = 14.sp, color = Color.Gray)

        Spacer(Modifier.height(20.dp))

        // Row 1
        Row(Modifier.fillMaxWidth()) {
            NutritionCard(
                title = "Calories",
                value = calories,
                target = caloriesTarget,
                icon = painterResource(id = R.drawable.fire),
                progressColor = Color.Black,
                modifier = Modifier.weight(1f),
                onEdit = {}
            )

            NutritionCard(
                title = "Carbs",
                value = carbs,
                target = carbsTarget,
                icon = painterResource(id = R.drawable.wheat),
                progressColor = Color(0xFFF29F58),
                modifier = Modifier.weight(1f),
                onEdit = {}
            )
        }

        // Row 2
        Row(Modifier.fillMaxWidth()) {
            NutritionCard(
                title = "Protein",
                value = protein,
                target = proteinTarget,
                icon = painterResource(id = R.drawable.chicken),
                progressColor = Color(0xFFE76F6F),
                modifier = Modifier.weight(1f),
                onEdit = {}
            )

            NutritionCard(
                title = "Fats",
                value = fats,
                target = fatsTarget,
                icon = painterResource(id = R.drawable.butter),
                progressColor = Color(0xFF4A90E2),
                modifier = Modifier.weight(1f),
                onEdit = {}
            )
        }
    }
}
