package com.example.lesson1assignment

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun LayoutComponents(nav: NavController, name: String = " Gbenge", count: Int?) {
    val list = List(count ?:0) { "Item $it" }
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()

            ) {
            stickyHeader {
                Row(
                    modifier = Modifier
                        .padding(30.dp)
                        .background(color = Color.Green)
                        .fillMaxWidth(),
                    Arrangement.SpaceEvenly,
                ) {
                    Text("ID $count")
                    Text("Name $name")
                }
            }
            items(items = list) { item ->
                Item(item)
            }
        }


}

@Composable
fun Item(item: String) {
    Card( modifier = Modifier.padding(10.dp)) {
        Row(modifier = Modifier
            .padding(start = 30.dp, end = 30.dp, top = 10.dp, bottom = 10.dp)){
            Text(item)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LayoutPreview() {
    //LayoutComponents(nav = NavController()  ,"Agbenge")
}
