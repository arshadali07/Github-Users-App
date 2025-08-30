package com.githubusers.presentation.common

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.githubusers.R

@Preview(showBackground = true)
@Composable
fun GithubAppTopBar(
    modifier: Modifier = Modifier,
    headline: String? = "Users",
    onStartNavClick: () -> Unit = {},
) {
    var showSearchContent by remember { mutableStateOf(false) }
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(all = 16.dp)
            .animateContentSize()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            GithubAppImageButton(
                onClick = onStartNavClick,
                modifier = Modifier
            )
            if (!headline.isNullOrBlank()) {
                Text(
                    text = headline,
                    fontWeight = FontWeight(700),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f)
                )
            }
            IconButton(
                modifier = Modifier.size(40.dp),
                onClick = { showSearchContent = !showSearchContent },
                content = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search"
                    )
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GithubAppImageButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val shape = RoundedCornerShape(size = 8.dp)
    Icon(
        painter = painterResource(R.drawable.ic_back_arrow_black_7_12_pixel),
        contentDescription = "Back Icon",
        modifier = modifier
            .size(size = 30.dp)
            .background(
                color = Color.White.copy(alpha = 0.5f),
                shape = shape
            )
            .shadow(
                elevation = 1.dp,
                shape = shape,
                spotColor = Color.Black.copy(
                    alpha = 0.4f
                )
            )
            .padding(vertical = 8.dp)
            .padding(start = 8.dp, end = 9.dp)
            .clip(shape = shape)
            .clickable(onClick = onClick)
    )
}

@Preview(showBackground = true)
@Composable
fun GithubAppButton(
    modifier: Modifier = Modifier,
    buttonText: String = "Check Repositories",
    onClick: () -> Unit = {},
    paddingValues: PaddingValues = PaddingValues(vertical = 12.dp, horizontal = 36.dp)
) {
    Button(
        modifier = modifier,
        onClick = onClick,
        content = {
            Text(
                text = buttonText,
                color = Color.White
            )
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Black
        ),
        contentPadding = paddingValues
    )
}