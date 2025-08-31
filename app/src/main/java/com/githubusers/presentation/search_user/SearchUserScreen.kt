package com.githubusers.presentation.search_user

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.githubusers.data.model.response.GithubUserDetailDto
import com.githubusers.presentation.common.ErrorScreen
import com.githubusers.presentation.common.GithubAppButton
import com.githubusers.presentation.common.GithubAppTopBar
import com.githubusers.presentation.common.GithubUserInputField
import com.githubusers.presentation.common.getCoilImageLoader
import com.githubusers.ui.theme.GithubUsersTheme

@Composable
fun SearchUserScreen(
    onBackClick: () -> Unit,
    onContainerClick: (GithubUserDetailDto) -> Unit
) {
    val viewModel: SearchUserViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SearchUserScreenContent(
        uiState = uiState,
        onEvent = viewModel::onEvent,
        onBackClick = onBackClick,
        onContainerClick = onContainerClick
    )
}

@Composable
private fun SearchUserScreenContent(
    modifier: Modifier = Modifier,
    uiState: SearchUserUiState,
    onEvent: (SearchUserScreenEvent) -> Unit,
    onBackClick: () -> Unit,
    onContainerClick: (GithubUserDetailDto) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        GithubAppTopBar(
            headline = "Search User",
            imageVector = null,
            onStartNavClick = onBackClick
        )
        GithubUserInputField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            value = uiState.searchUserName,
            onValueChange = { onEvent(SearchUserScreenEvent.OnSearchUserNameChangeEvent(it)) },
            keyboardType = KeyboardType.Text,
            label = "Search username"
        )
        GithubAppButton(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            buttonText = "Search user",
            onClick = { onEvent(SearchUserScreenEvent.OnSearchUserClickEvent) },
            isLoading = uiState.isApiLoading,
            isEnabled = uiState.searchUserName.length > 3
        )
        uiState.userDto?.let { user ->
            GithubSearchUserItem(
                user = user,
                onContainerClick = onContainerClick,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
        AnimatedVisibility(visible = !uiState.errorMessage.isNullOrBlank()) {
            ErrorScreen(
                modifier = Modifier.weight(1f),
                errorMessage = uiState.errorMessage
            )
        }
    }
}

@Composable
private fun GithubSearchUserItem(
    modifier: Modifier = Modifier,
    user: GithubUserDetailDto,
    onContainerClick: (GithubUserDetailDto) -> Unit
) {
    val context = LocalContext.current
    val rowShape = RoundedCornerShape(20.dp)
    val userName = user.login?.replaceFirstChar { it.uppercase() } ?: ""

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
            .clip(shape = rowShape)
            .clickable { onContainerClick(user) }
            .padding(16.dp)
    ) {
        AsyncImage(
            model = user.avatarUrl,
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
                text = "Account Type: ${user.userViewType}",
                fontSize = 14.sp,
                color = Color.Black.copy(alpha = 0.7f)
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun SearchUserScreenContentPreview() {
    GithubUsersTheme {
        SearchUserScreenContent(
            uiState = SearchUserUiState(),
            onEvent = {},
            onBackClick = {},
            onContainerClick = {}
        )
    }
}