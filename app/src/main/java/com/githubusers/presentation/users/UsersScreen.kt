package com.githubusers.presentation.users

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.ColorImage
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.request.crossfade
import com.githubusers.R
import com.githubusers.core.NetworkResult
import com.githubusers.data.model.response.GithubUserDto
import com.githubusers.presentation.common.GithubAppTopBar
import com.githubusers.ui.theme.GithubUsersTheme

@Composable
fun UsersScreen() {
    val viewModel: UsersViewModel = hiltViewModel()
    val result by viewModel.usersFlow.collectAsStateWithLifecycle()
    when (result) {
        is NetworkResult.Empty -> {}
        is NetworkResult.Error -> {}
        is NetworkResult.Loading -> LoadingScreen()
        is NetworkResult.Success -> UsersScreenContent(githubUsers = (result as NetworkResult.Success<List<GithubUserDto>>).data)
    }
}

@Composable
fun LoadingScreen(
    modifier: Modifier = Modifier,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize()
    ) {
        CircularProgressIndicator(
            color = Color.Black
        )
    }
}

@Composable
private fun UsersScreenContent(
    modifier: Modifier = Modifier,
    githubUsers: List<GithubUserDto>
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        stickyHeader {
            GithubAppTopBar(
                modifier = Modifier.background(color = Color.White)
            )
        }
        items(githubUsers) { user ->
            GithubUserItem(
                modifier = Modifier.padding(horizontal = 16.dp),
                user = user
            )
        }
    }
}

@Composable
private fun GithubUserItem(
    modifier: Modifier = Modifier,
    user: GithubUserDto,
) {
    val context = LocalContext.current

    val imageLoader = ImageLoader.Builder(context)
        .crossfade(true)
        .placeholder(ColorImage(color = R.color.white))
        .build()

    val userName = user.login?.replaceFirstChar { it.uppercase() } ?: ""

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.Black,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(16.dp)
    ) {
        AsyncImage(
            model = user.avatarUrl,
            contentDescription = "Committer Avatar",
            contentScale = ContentScale.FillBounds,
            imageLoader = imageLoader,
            modifier = Modifier
                .fillMaxWidth(0.2f)
                .aspectRatio(1f)
                .clip(shape = CircleShape)
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .weight(1f)
                .animateContentSize()
        ) {
            Text(
                text = userName,
                fontSize = 16.sp,
                fontWeight = FontWeight(500)
            )
            Text(
                text = "Account Type: ${user.userViewType}",
                fontSize = 14.sp,
                color = Color.Black.copy(alpha = 0.7f)
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun UsersScreenContentPreview() {
    GithubUsersTheme {

    }
}