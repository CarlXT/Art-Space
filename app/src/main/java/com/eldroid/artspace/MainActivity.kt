package com.eldroid.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eldroid.artspace.ui.theme.ArtSpaceTheme


@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceTheme {
                // A surface container using the 'background' color from the theme
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val windowSizeClass = calculateWindowSizeClass(this)
                    ArtSpaceScreen(widthSizeClass = windowSizeClass.widthSizeClass)
                }
            }
        }
    }
}

@Composable
fun ArtSpaceScreen(modifier: Modifier = Modifier, widthSizeClass: WindowWidthSizeClass) {
    val firstArtwork = R.drawable.denji_face
    val secondArtwork = R.drawable.zero_two_face
    val thirdArtwork = R.drawable.sanji_face
    val fourthArtwork = R.drawable.naruto_face

    var title by remember {
        mutableIntStateOf(R.string.denji)
    }

    var year by remember {
        mutableIntStateOf(R.string.denji_year)
    }

    var currentArtwork by remember {
        mutableIntStateOf(firstArtwork)
    }

    val isCompact = widthSizeClass == WindowWidthSizeClass.Compact

    if (isCompact) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ArtworkDisplay(currentArtwork = currentArtwork)
            Spacer(modifier = Modifier.size(16.dp))
            ArtworkTitle(title = title, year = year)
            Spacer(modifier = Modifier.size(25.dp))
            Row(
                modifier = Modifier.padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
            ) {
                // Previous Button
                Button(
                    onClick = {
                        when (currentArtwork) {
                            firstArtwork -> {
                                currentArtwork = fourthArtwork
                                title = R.string.naruto
                                year = R.string.naruto_year
                            }
                            secondArtwork -> {
                                currentArtwork = firstArtwork
                                title = R.string.denji
                                year = R.string.denji_year
                            }
                            thirdArtwork -> {
                                currentArtwork = secondArtwork
                                title = R.string.zero_two
                                year = R.string.zero_two_year
                            }
                            else -> {
                                currentArtwork = thirdArtwork
                                title = R.string.sanji
                                year = R.string.sanji_year
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(id = R.color.gray_900)
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 1.dp,
                        pressedElevation = 0.dp,
                        focusedElevation = 0.dp
                    )
                ) {
                    Text(
                        text = "Previous",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = colorResource(id = R.color.blue_300)
                    )
                }

                // Next Button
                Button(
                    onClick = {
                        when (currentArtwork) {
                            firstArtwork -> {
                                currentArtwork = secondArtwork
                                title = R.string.zero_two
                                year = R.string.zero_two_year
                            }
                            secondArtwork -> {
                                currentArtwork = thirdArtwork
                                title = R.string.sanji
                                year = R.string.sanji_year
                            }
                            thirdArtwork -> {
                                currentArtwork = fourthArtwork
                                title = R.string.naruto
                                year = R.string.naruto_year
                            }
                            else -> {
                                currentArtwork = firstArtwork
                                title = R.string.denji
                                year = R.string.denji_year
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(id = R.color.blue_300)
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 1.dp,
                        pressedElevation = 0.dp,
                        focusedElevation = 0.dp
                    )
                ) {
                    Text(
                        text = "Next",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = colorResource(id = R.color.gray_900)
                    )
                }
            }
        }
    } else {
        Row(
            modifier = modifier.fillMaxSize().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                ArtworkDisplay(currentArtwork = currentArtwork)
            }
            Spacer(modifier = Modifier.width(32.dp))
            Column(modifier = Modifier.weight(1f)) {
                ArtworkTitle(title = title, year = year)
                Spacer(modifier = Modifier.height(25.dp))
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
                ) {
                    // Previous Button
                    Button(
                        onClick = {
                            when (currentArtwork) {
                                firstArtwork -> {
                                    currentArtwork = fourthArtwork
                                    title = R.string.naruto
                                    year = R.string.naruto_year
                                }
                                secondArtwork -> {
                                    currentArtwork = firstArtwork
                                    title = R.string.denji
                                    year = R.string.denji_year
                                }
                                thirdArtwork -> {
                                    currentArtwork = secondArtwork
                                    title = R.string.zero_two
                                    year = R.string.zero_two_year
                                }
                                else -> {
                                    currentArtwork = thirdArtwork
                                    title = R.string.sanji
                                    year = R.string.sanji_year
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorResource(id = R.color.gray_900)
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 1.dp,
                            pressedElevation = 0.dp,
                            focusedElevation = 0.dp
                        )
                    ) {
                        Text(
                            text = "Previous",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = colorResource(id = R.color.blue_300)
                        )
                    }

                    // Next Button
                    Button(
                        onClick = {
                            when (currentArtwork) {
                                firstArtwork -> {
                                    currentArtwork = secondArtwork
                                    title = R.string.zero_two
                                    year = R.string.zero_two_year
                                }
                                secondArtwork -> {
                                    currentArtwork = thirdArtwork
                                    title = R.string.sanji
                                    year = R.string.sanji_year
                                }
                                thirdArtwork -> {
                                    currentArtwork = fourthArtwork
                                    title = R.string.naruto
                                    year = R.string.naruto_year
                                }
                                else -> {
                                    currentArtwork = firstArtwork
                                    title = R.string.denji
                                    year = R.string.denji_year
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorResource(id = R.color.blue_300)
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 1.dp,
                            pressedElevation = 0.dp,
                            focusedElevation = 0.dp
                        )
                    ) {
                        Text(
                            text = "Next",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = colorResource(id = R.color.gray_900)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ArtworkDisplay(
    modifier: Modifier = Modifier,
    @DrawableRes currentArtwork: Int
) {
    Image(
        painter = painterResource(currentArtwork),
        contentDescription = stringResource(id = R.string.zero_two),
        modifier = modifier.fillMaxWidth(),
        contentScale = ContentScale.FillWidth
    )
}

@Composable
fun ArtworkTitle(
    @StringRes title: Int,
    @StringRes year: Int
) {
    Column (
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Artwork title
        Text(
            text = stringResource(id = title),
            fontWeight = FontWeight.Bold,
            color = colorResource(id = R.color.blue_100),
            fontSize = 32.sp
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            // Artwork artist
            Text(
                text = stringResource(id = R.string.artist),
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = colorResource(id = R.color.gray_300),
            )

            // Artwork year
            Text(
                text = " — ${stringResource(id = year)} —",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = colorResource(id = R.color.gray_300)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    ArtSpaceTheme {
        ArtSpaceScreen(widthSizeClass = WindowWidthSizeClass.Compact)
    }
}

@Preview(showBackground = true, widthDp = 700)
@Composable
fun DefaultPreviewLarge() {
    ArtSpaceTheme {
        ArtSpaceScreen(widthSizeClass = WindowWidthSizeClass.Medium)
    }
}