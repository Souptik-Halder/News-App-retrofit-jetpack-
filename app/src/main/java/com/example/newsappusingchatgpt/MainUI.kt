package com.example.newsappusingchatgpt

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter

@Composable
fun MainUI(viewModel: NewsViewModel= viewModel()){
    val articles by viewModel.articles.observeAsState(emptyList())
    LaunchedEffect(Unit) {
        viewModel.fetchNews("us", "65bfdd739b324394ad31a3eee142f1e1")
    }
    Column(modifier=Modifier.fillMaxSize()) {
        Box(
            modifier=Modifier.fillMaxWidth().padding(top = 55.dp).background(Color.Black),
            contentAlignment = Alignment.Center,

        ){

            Text(
                "Daily News",
                color = Color.White,
                fontStyle = FontStyle.Italic,
                fontFamily = FontFamily.Serif,
                style = MaterialTheme.typography.headlineMedium,
                modifier=Modifier.align(Alignment.Center),
            )

        }

        if(articles.isEmpty()){
            Text("Empty List")
        }else {
            LazyColumn {
                items(articles) { article ->
                    NewsCard(article)
                    println("📰 Rendering article: ${article.title}")

                }
            }
        }
    }

}

@Composable
fun NewsCard(article: Article){
    Card (
        modifier=Modifier.fillMaxWidth().wrapContentHeight(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ){
        Column (modifier=Modifier.padding(12.dp)){
            //box- for image
            Box(
                modifier=Modifier.fillMaxWidth(0.1f).height(20.dp)
                    .background(Color.LightGray)
            ){
                article.urlToImage?.let { imageUrl->
                    Image(
                        painter = rememberAsyncImagePainter(model = imageUrl),
                        contentDescription = null,
                        modifier=Modifier.fillMaxWidth().height(200.dp),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier=Modifier.height(5.dp))
                }
            }
                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    article.title?:"no title",
                    fontStyle = FontStyle.Italic,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            Spacer(modifier = Modifier.height(2.dp))

            Text(
                article.description?:"no description",
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )




        }
    }
}

