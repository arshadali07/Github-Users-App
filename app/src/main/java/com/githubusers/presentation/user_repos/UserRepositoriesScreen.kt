package com.githubusers.presentation.user_repos

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import coil3.compose.AsyncImage
import com.githubusers.core.NetworkResult
import com.githubusers.data.model.response.GithubUserRepositoryDto
import com.githubusers.presentation.common.GithubAppTopBar
import com.githubusers.presentation.common.LoadingScreen
import com.githubusers.presentation.common.getCoilImageLoader

@Composable
fun UserRepositoriesScreen(
    paddingValues: PaddingValues,
    onBackClick: () -> Unit
) {
    val viewModel: UserRepositoriesViewModel = hiltViewModel()
    val result = viewModel.userRepositoriesFlow.collectAsStateWithLifecycle()

    when(val data = result.value) {
        is NetworkResult.Empty -> {}
        is NetworkResult.Error -> {}
        is NetworkResult.Loading -> LoadingScreen()
        is NetworkResult.Success -> {
            UserRepositoriesScreenContent(
                modifier = Modifier.padding(paddingValues),
                userRepos = data.data,
                onBackClick = onBackClick
            )
        }
    }
}

@Composable
private fun UserRepositoriesScreenContent(
    modifier: Modifier = Modifier,
    userRepos: List<GithubUserRepositoryDto>,
    onBackClick: () -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        stickyHeader {
            GithubAppTopBar(
                modifier = Modifier.background(color = Color.White),
                onStartNavClick = onBackClick
            )
        }
        items(userRepos) { userRepo ->
            GithubRepositoryItem(
                modifier = Modifier.padding(horizontal = 16.dp),
                userRepo = userRepo
            )
        }
    }
}

@Composable
private fun GithubRepositoryItem(
    modifier: Modifier = Modifier,
    userRepo: GithubUserRepositoryDto
) {
    val context = LocalContext.current
    val rowShape = RoundedCornerShape(20.dp)
    val userName = userRepo.name ?: ""

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.Black,
                shape = rowShape
            )
            .padding(16.dp)
    ) {
        AsyncImage(
            model = userRepo.url,
            contentDescription = "Committer Avatar",
            contentScale = ContentScale.FillBounds,
            imageLoader = getCoilImageLoader(context),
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
                text = "Account Type: ${userRepo.visibility}",
                fontSize = 14.sp,
                color = Color.Black.copy(alpha = 0.7f)
            )
        }
    }
}

@Preview
@Composable
private fun UserRepositoriesScreenContentPreview() {

}