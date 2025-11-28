package com.example.myapplication.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.unit.sp

@Composable
fun Popular(){
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Popular Events",
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            fontSize = 20.sp, // Added for better visibility
            textAlign = TextAlign.Start
        )

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(top = 8.dp)
        ) {
            Card(
                modifier = Modifier
                    .width(300.dp)
                    .height(200.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ){
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "16 July 2020",
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Project Presentation"
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Card(
                modifier = Modifier
                    .width(300.dp)
                    .height(200.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ){
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "18 July 2020",
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Team Outing"
                    )
                }
            }
        }
    }
}
