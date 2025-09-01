package com.example.newsapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.ui.theme.NewsAppTheme
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun HomeScreen(innerPadding : PaddingValues) {
    val noticias = listOf(
        "El presidente de EE.UU. no muestra signos de arrepentimiento...",
        "Nuevo hallazgo arquitectónico en Egipto",
        "La computadora cuántica esta cada vez más cerca",
        "Lionel Messi podría jugar su útlimo partido en Argentina"
    )

    val newList = listOf(
        " ", " ", " ", " "
    )
    //Columna principal
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp)
            .padding(end = 16.dp)
    ) {
        //Caja de texto
        TextField()

        //Textos de pestañas
        UpTexts()

        //Texto de Últimas noticias
        Row(
            modifier = Modifier
                .padding(top = 18.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Últimas noticias",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
        }

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 22.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(noticias) {titulo ->
                NewsCard(
                    title = titulo,
                    dateText = "Agosto, 2025"
                )
            }
        }

        //Texto de alrededor del mundo
        Row(
            modifier = Modifier
                .padding(top = 18.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Alrededor del mundo",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
        }

        //Tarjetas de abajo
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(top = 22.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            items(newList) {
                NewsCardDown()
            }
        }
    }
}

@Composable
fun TextField() {
    var value by remember {
        mutableStateOf("")
    }

    //Caja de texto
    Row(
        modifier = Modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(25.dp),
            value = value,
            onValueChange = {
                value = it
            },
            placeholder = {
                Text(
                    text = "Buscar noticia"
                )
            },
            shape = RoundedCornerShape(20.dp),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = null
                )
            }
        )
    }
}

@Composable
fun UpTexts() {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Noticias",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,

                )
            Box(
                modifier = Modifier
                    .height(5.dp) // grosor de la línea
                    .width(40.dp) // ancho de la línea
                    .background(Color(0xFF5B5CFB))
            )
        }
        Text(
            text = "Eventos",
            fontSize = 22.sp,
            fontWeight = FontWeight.Light,
            color = Color.LightGray
        )
        Text(
            text = "Clima",
            fontSize = 22.sp,
            fontWeight = FontWeight.Light,
            color = Color.LightGray
        )
    }
}

@Composable
fun NewsCard(title: String,
             dateText: String,
             modifier: Modifier = Modifier) {
    Card(
        modifier = Modifier
            .width(280.dp)
            .height(180.dp),
        shape = RoundedCornerShape(25.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF5B5CFB)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            //Título de noticia
            Text(
                text = title,
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 28.sp,
                maxLines = 3
            )
            //Texto de abajo o fecha
            Text(
                text = dateText,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun NewsCardDown() {
    Card(
        modifier = Modifier
            .width(100.dp)
            .height(220.dp)
            .padding(start = 10.dp)
            .padding(end = 10.dp),
        shape = RoundedCornerShape(25.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Gray
        )
    ) {

    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun HomeScreenPreview(){
    NewsAppTheme {
        HomeScreen(
            innerPadding = PaddingValues(25.dp),

        )
    }
}