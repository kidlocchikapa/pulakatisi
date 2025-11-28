package com.example.myapplication.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R

@Composable
fun PastEvents(){
    // It's better to use a layout composable like Column to structure your UI elements.
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Past Events",
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            fontSize = 20.sp, // Added for better visibility
            textAlign = TextAlign.Start
        )


        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ){
            Column {
                Image(
                    painter = painterResource(id = R.drawable.photo),
                    contentDescription = "Past event image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    contentScale = ContentScale.Crop
                )
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "16 July 2020",
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Project Presentation",
                        fontWeight = FontWeight.Light

                    )
                }
            }
        }
    }
}