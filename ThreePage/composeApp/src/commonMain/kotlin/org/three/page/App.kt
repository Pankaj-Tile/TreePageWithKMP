package org.three.page

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.material3.Button
import threepage.composeapp.generated.resources.Res
import threepage.composeapp.generated.resources.pineapple
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import threepage.composeapp.generated.resources.filter_list
import threepage.composeapp.generated.resources.fruit_basket_image
import threepage.composeapp.generated.resources.shopping_basket
import org.jetbrains.compose.resources.DrawableResource
import threepage.composeapp.generated.resources.food_1
import threepage.composeapp.generated.resources.food_2

@Composable
@Preview
fun App() {
    MaterialTheme {

//        SplashScreen()
//        WelcomeScreen()
        HomeScreen()
//        RecommendedComboCard("samosa","200", imageRes = Res.drawable.food_1)
    }

}

@Composable
fun SplashScreen(){
    Column(
        modifier=Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(painter=painterResource(Res.drawable.pineapple),null,
        modifier=Modifier.size(184.dp,206.dp))

    }
}
@Composable
fun WelcomeScreen(modifier : Modifier = Modifier){
    Column(modifier=Modifier.fillMaxSize().background(color = Color.White)){
        Box(modifier=Modifier.fillMaxWidth().weight(0.65f).background(
            brush = Brush.verticalGradient
                (colors = listOf(Color(0xFFFF8C42),Color(0xFFFF7A2B)))
            )
            ,Alignment.Center ){

            Box(Modifier.size(280.dp).background(color = Color.White.copy(0.1f), shape=CircleShape),
                Alignment.Center){

                Image(
                    painterResource(Res.drawable.fruit_basket_image), null,
                    modifier = Modifier.size(184.dp, 206.dp)
                )

            }

        }
        Column(Modifier.fillMaxWidth()
            .weight(0.35f)
            .background(color = Color.White)
            .padding(24.dp,32.dp),

            Arrangement.Center,
                 Alignment.CenterHorizontally){
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Welcome to food app" , fontSize = 20.sp ,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF272140) ,
                    textAlign= TextAlign.Center,
                    lineHeight=28.sp)
                Spacer(modifier=Modifier.height(16.dp))

                Text("Have a best meal of your life" ,
                    fontSize = 16.sp,
                    color = Color(0xFF50577E),
                    textAlign = TextAlign.Center,
                    lineHeight = 24.sp)

                Spacer(modifier=Modifier.height(26.dp))


                Button(onClick = {},modifier=modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor= Color(0xFFFF8C42)),
                    shape = RoundedCornerShape(16.dp)
                ){
                    Text("Let's Continue",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White)
                }
            }



        }
    }
}

@Composable
fun HomeScreen( ){
    Column(modifier=Modifier.fillMaxWidth().
        background(color = Color.White)
        .padding(vertical = 16.dp)
        ){
        Row(modifier= Modifier.fillMaxWidth()
            .padding()
            , Arrangement.SpaceBetween
            , verticalAlignment = Alignment.CenterVertically)
        {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = null,
                tint = Color(0xFF272140),
                modifier = Modifier.size(24.dp)
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(Res.drawable.shopping_basket),
                    contentDescription = null,

                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))

                Text("My Basket", fontSize = 12.sp, color = Color(0xFF2721))
            }
        }
            //
            Text("Hellow Bro, What fruit today??" ,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF2721),
                lineHeight = 28.sp,
                modifier = Modifier.padding(bottom = 24.dp))
            //Search Bar
            Row(modifier = Modifier.fillMaxWidth().
            background(color = Color(0xFFF3F1F1),
                shape=RoundedCornerShape(16.dp)).padding(16.dp),
                verticalAlignment = Alignment.CenterVertically){

                Icon(imageVector = Icons.Default.Search,contentDescription = null,
                    tint = Color(0xFF86869E),
                    modifier = Modifier.size(24.dp))

                Spacer(modifier = Modifier.width(24.dp))

                Text("Search for fruit", fontSize = 14.sp,
                    color = Color(0xFF86869E))

                Spacer(modifier = Modifier.weight(1f))

                Image(painter=painterResource(
                    Res.drawable.filter_list
                ),contentDescription = null,
                    modifier = Modifier.height(20.dp))
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text("Recommended Combo", fontSize = 24.sp,
            fontWeight = FontWeight.Medium, color = Color.Black
            , modifier = Modifier.padding(bottom = 16.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(bottom = 16.dp)){
            items(count = 2){
                index->
                RecommendedComboCard(
                    name= if(index==0) "honey limb combo" else "berry mongo combo",
                    price = if(index==0) "$ 200" else "$ 300",
                    imageRes = if(index==0) Res.drawable.food_1 else Res.drawable.food_2

                )

            }

        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            val categories = listOf("Hot", "Popular", "New", "Top")

            items(categories) { category ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE0B2))
                ) {
                    Text(
                        text = category,
                        color = Color.Black,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }

    }
}
@Composable
fun RecommendedComboCard(name:String,price:String,imageRes:DrawableResource){
    Card(
        modifier = Modifier.width(152.dp),
            shape=RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation=CardDefaults.cardElevation(defaultElevation = 4.dp),

    ) {
        Column(modifier= Modifier.padding(start = 26.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End){
                Icon(imageVector = Icons.Default.FavoriteBorder, contentDescription = null, tint = Color(0xFFFF8C42), modifier = Modifier.size(20.dp))

            }
            Image(painter=painterResource(resource = imageRes),contentDescription = null,
                modifier = Modifier.size(80.dp)
            )
            Spacer( modifier = Modifier.height(12.dp))
            Text(text=name, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.Black)
            Spacer( modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically){
                    Text(text = price
                    , fontSize = 14.sp
                    , fontWeight= FontWeight.Bold
                    , color= Color(0xFFFF8C42)  )
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        tint=Color(0xFFFF8C42),
                        modifier=Modifier.size(24.dp).background(Color(0xFFFFF2E7),
                            shape = CircleShape).padding(4.dp)
                    )
            }

        }
    }
}