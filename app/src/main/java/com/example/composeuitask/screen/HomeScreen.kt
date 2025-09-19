package com.example.composeuitask.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composeuitask.R
import com.example.composeuitask.factory.dataList
import com.example.composeuitask.factory.tabRowList
import com.example.composeuitask.model.CategoryItemModel
import com.example.composeuitask.ui.theme.LightGray1
import com.example.composeuitask.ui.theme.Red1

@Preview
@Composable
fun HomeScreen() {

    var selected by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .padding(20.dp)
    ) {
        PageTitleHeader()
        SpendSection()
        TabRowSection(tabRowList()) {
            selected = it
        }
        when (selected) {
            0 -> {
                LazyColumn(modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)) {
                    items(dataList().size) {
                        CategoryListItem(dataList()[it])
                    }
                }
            }

            1 -> MerchantsScreen()

            2 -> TransactionScreen()
        }
    }
}

@Composable
fun PageTitleHeader() {
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .weight(0.4f)
                .padding(top = 8.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = "back button",
                modifier = Modifier
                    .size(40.dp)
            )
        }
        Row(
            modifier = Modifier
                .weight(0.6f)
                .padding(top = 16.dp)
        )
        {
            Text(
                text = "Page Title",
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.barlow_bold)),
                color = Color.Black
            )
        }
    }
}

@Composable
fun SpendSection() {
    Row(modifier = Modifier.padding(top = 40.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = "Spend by",
            fontSize = 14.sp,
            fontFamily = FontFamily(Font(R.font.barlow_semibold)),
            color = Color.Black,
        )

        Card(
            modifier = Modifier
                .padding(start = 8.dp)
                .width(100.dp)
                .height(30.dp)
                .align(Alignment.CenterVertically),
            colors = CardDefaults.cardColors(
                containerColor = Color.White,
            ),
            shape = RoundedCornerShape(8.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 5.dp
            )

        ) {
            Text(
                text = "Debit 123",
                color = Color.Black,
                fontSize = 14.sp,
                fontFamily = FontFamily(Font(R.font.barlow_bold)),
                modifier = Modifier
                    .fillMaxSize()
                    .wrapContentSize(Alignment.Center)
            )
        }
    }
}

@Composable
fun TabRowSection(
    tabNamesList: List<String>,
    onTabSelected: (selectedIndex: Int) -> Unit
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    TabRow(
        selectedTabIndex = selectedTabIndex,
        containerColor = LightGray1,
        contentColor = Color.Black,
        indicator = {},
        divider = {},
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .padding(top = 16.dp)
            .clip(RoundedCornerShape(8.dp))
    ) {
        tabNamesList.forEachIndexed { index, item ->
            Tab(
                selected = index == selectedTabIndex,
                selectedContentColor = Color.White,
                unselectedContentColor = Color.Black,
                onClick = {
                    selectedTabIndex = index
                    onTabSelected.invoke(index)
                },
            ) {
                Text(
                    text = item,
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(R.font.barlow_bold)),
                    modifier = Modifier
                        .padding(start = 4.dp)
                        .height(38.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (selectedTabIndex == index) Red1 else Color.Transparent)
                        .wrapContentSize(Alignment.Center)
                )
            }
        }
    }
}

@Composable
fun CategoryListItem(item: CategoryItemModel) {
    Card(
        modifier = Modifier
            .padding(top = 12.dp, bottom = 2.dp)
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        colors = CardDefaults.cardColors(
            containerColor = Color.White,
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(modifier = Modifier.weight(0.5f)) {
                Image(
                    painter = painterResource(id = R.drawable.ic_flight),
                    contentDescription = "icon",
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                )

                Text(
                    buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(
                                color = Color.Black,
                                fontSize = 12.sp,
                                fontFamily = FontFamily(Font(R.font.barlow_bold))
                            )
                        ) {
                            append(item.name)
                        }

                        withStyle(
                            style = SpanStyle(
                                color = Color.Gray,
                                fontSize = 10.sp,
                                fontFamily = FontFamily(Font(R.font.barlow_semibold))
                            )
                        ) {
                            append(item.percent)
                        }


                    }, modifier = Modifier
                        .padding(6.dp)
                        .fillMaxHeight()
                        .wrapContentSize(Alignment.Center)
                )

                Text(
                    text = "",
                    color = Color.Black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(6.dp)
                        .fillMaxHeight()
                        .wrapContentSize(Alignment.Center)
                )
            }
            Row(
                modifier = Modifier
                    .weight(0.5f)
                    .padding(top = 2.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        buildAnnotatedString {

                            withStyle(
                                style = SpanStyle(
                                    color = Color.Gray,
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.barlow_regular))
                                )
                            ) {
                                append("EGP")
                            }

                            withStyle(
                                style = SpanStyle(
                                    color = Color.Black,
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily(Font(R.font.barlow_bold))
                                )
                            ) {
                                append(item.count)
                            }
                        }
                    )

                    Text(
                        text = item.transaction,
                        color = Color.Gray,
                        fontSize = 12.sp,
                        fontFamily = FontFamily(Font(R.font.barlow_semibold)),
                        modifier = Modifier.padding(top = 4.dp)
                    )

                }
            }
        }
    }
}