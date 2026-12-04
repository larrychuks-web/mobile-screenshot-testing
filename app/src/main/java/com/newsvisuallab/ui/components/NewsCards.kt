package com.newsvisuallab.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.newsvisuallab.domain.Advertisement
import com.newsvisuallab.domain.Article
import com.newsvisuallab.domain.BreakingNews
import com.newsvisuallab.domain.FeedItem
import com.newsvisuallab.domain.LiveTicker
import com.newsvisuallab.domain.PremiumStory
import com.newsvisuallab.domain.VideoStory

@Composable
fun BreakingBanner(
    news: BreakingNews,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .semantics { contentDescription = "breaking-news-banner" }
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.primary)
            .padding(horizontal = 18.dp, vertical = 32.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(Color.White),
            )
            Text(
                text = "EILMELDUNG",
                modifier = Modifier.padding(start = 8.dp),
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.15.sp,
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = news.publishedLabel,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.88f),
                fontSize = 11.sp,
            )
        }
        Spacer(Modifier.height(9.dp))
        Text(
            text = news.headline,
            color = MaterialTheme.colorScheme.onPrimary,
            fontSize = 21.sp,
            lineHeight = 26.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 4,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun LiveTickerCard(
    ticker: LiveTicker,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color(0xFFDA342C))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                ) {
                    Text(
                        "LIVE",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.8.sp,
                    )
                }
                Text(
                    "Liveticker",
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    "·",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 18.sp,
                )
                Text(
                    "Aktualisiert",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp,
                )
            }
            Spacer(Modifier.height(7.dp))
            ticker.items.forEachIndexed { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = if (index == 0) 0.dp else 9.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    Text(
                        item.timeLabel,
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 2.dp, end = 10.dp),
                    )
                    Text(
                        item.headline,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 13.sp,
                        lineHeight = 18.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
fun ArticleTeaserCard(
    article: Article,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(Modifier.padding(14.dp)) {
            article.illustration?.let {
                EditorialIllustration(
                    illustration = it,
                    label = "MORGEN REPORT",
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(Modifier.height(13.dp))
            }
            StoryMetadata(article.category, article.publishedLabel)
            Spacer(Modifier.height(6.dp))
            Text(
                text = article.headline,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 19.sp,
                lineHeight = 24.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(5.dp))
            Text(
                text = article.summary,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 13.sp,
                lineHeight = 19.sp,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun VideoTeaserCard(
    video: VideoStory,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(Modifier.padding(14.dp)) {
            Box(contentAlignment = Alignment.Center) {
                EditorialIllustration(
                    illustration = video.illustration,
                    modifier = Modifier.fillMaxWidth(),
                )
                Box(
                    Modifier
                        .clip(CircleShape)
                        .background(Color(0xE6172127))
                        .padding(horizontal = 17.dp, vertical = 11.dp),
                ) {
                    Text("▶", color = Color.White, fontSize = 18.sp)
                }
                Text(
                    video.duration,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(9.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color(0xE6172127))
                        .padding(horizontal = 6.dp, vertical = 3.dp),
                    color = Color.White,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }
            Spacer(Modifier.height(11.dp))
            StoryMetadata(video.category, video.publishedLabel)
            Spacer(Modifier.height(6.dp))
            Text(
                video.headline,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 18.sp,
                lineHeight = 23.sp,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Composable
fun AdvertisementCard(
    advertisement: Advertisement,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE9EFE9)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "ANZEIGE",
                    color = Color(0xFF52655B),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                )
                Spacer(Modifier.weight(1f))
                Text("MORGEN PARTNER", color = Color(0xFF52655B), fontSize = 9.sp)
            }
            Spacer(Modifier.height(9.dp))
            Text(
                advertisement.headline,
                color = Color(0xFF1E342A),
                fontSize = 18.sp,
                lineHeight = 23.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(5.dp))
            Text(advertisement.sponsor, color = Color(0xFF52655B), fontSize = 12.sp)
        }
    }
}

@Composable
fun PremiumTeaserCard(
    story: PremiumStory,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "MORGEN+",
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color(0xFFB88A42))
                        .padding(horizontal = 8.dp, vertical = 5.dp),
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.7.sp,
                )
                Spacer(Modifier.weight(1f))
                StoryMetadata(story.category, story.publishedLabel)
            }
            story.illustration?.let {
                Spacer(Modifier.height(11.dp))
                EditorialIllustration(
                    illustration = it,
                    label = "HINTERGRUND",
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                story.headline,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 19.sp,
                lineHeight = 24.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(5.dp))
            Text(
                story.summary,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 13.sp,
                lineHeight = 19.sp,
            )
        }
    }
}

@Composable
fun FeedItemCard(
    item: FeedItem,
    modifier: Modifier = Modifier,
) {
    when (item) {
        is Article -> ArticleTeaserCard(item, modifier)
        is VideoStory -> VideoTeaserCard(item, modifier)
        is Advertisement -> AdvertisementCard(item, modifier)
        is PremiumStory -> PremiumTeaserCard(item, modifier)
    }
}

@Composable
private fun StoryMetadata(category: String, publishedLabel: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            category,
            color = MaterialTheme.colorScheme.primary,
            fontSize = 10.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 0.85.sp,
        )
        if (publishedLabel.isNotBlank()) {
            Text(
                "  ·  $publishedLabel",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp,
            )
        }
    }
}
