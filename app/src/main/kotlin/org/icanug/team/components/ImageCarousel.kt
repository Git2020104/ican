package org.icanug.team.components

import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import org.icanug.team.DarkText
import org.icanug.team.PrimaryOrange
import org.icanug.team.model.QuoteItem
import org.icanug.team.R

@Composable
fun ImageCarousel(
    modifier: Modifier = Modifier,
    quotes: List<QuoteItem> = remember { defaultQuotes },
    autoScrollDelayMillis: Long = 4000L
) {
    val pagerState = rememberPagerState(pageCount = { quotes.size })

    // Auto-scroll loop
    LaunchedEffect(pagerState, quotes.size) {
        if (quotes.size <= 1) return@LaunchedEffect
        while (true) {
            delay(autoScrollDelayMillis)
            if (!pagerState.isScrollInProgress) {
                val nextPage = (pagerState.currentPage + 1) % quotes.size
                pagerState.animateScrollToPage(
                    page = nextPage,
                    animationSpec = tween(durationMillis = 600)
                )
            }
        }
    }

    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(horizontal = 25.dp),
        pageSpacing = 16.dp,
        modifier = modifier.fillMaxWidth()
    ) { page ->
        val item = quotes[page]

        Card(
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = item.imageRes),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                )
                
                /* 
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    val quoteText = stringResource(id = item.quote)
                    val referenceText = stringResource(id = item.reference)

                    // Combining quote & styled reference in a single AnnotatedString
                    val styledText = remember(quoteText, referenceText) {
                        buildAnnotatedString {
                            append("“$quoteText”\n")
                            withStyle(
                                style = SpanStyle(
                                    color = PrimaryOrange,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp
                                )
                            ) {
                                append(referenceText)
                            }
                        }
                    }

                    Text(
                        text = styledText,
                        textAlign = TextAlign.Center,
                        fontSize = 17.sp,
                        lineHeight = 24.sp,
                        color = DarkText
                    )
                }
                */
            }
        }
    }
}

// Default fallback list
private val defaultQuotes = listOf(
    QuoteItem(
        imageRes = R.drawable.good_shepherd,
        quote = R.string.quote_one,
        reference = R.string.bible_ref_one
    ),
    QuoteItem(
        imageRes = R.drawable.you_mirrior,
        quote = R.string.quote_one,
        reference = R.string.bible_ref_one
    ),
    QuoteItem(
        imageRes = R.drawable.my_faith,
        quote = R.string.quote_one,
        reference = R.string.bible_ref_one
    ),
    QuoteItem(
        imageRes = R.drawable.jesus_is_truth,
        quote = R.string.quote_one,
        reference = R.string.bible_ref_one
    ),
    QuoteItem(
        imageRes = R.drawable.a_lone,
        quote = R.string.quote_one,
        reference = R.string.bible_ref_one
    )
)