package com.githubusers.presentation.users

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import com.githubusers.data.model.response.GithubUserDto
import com.githubusers.presentation.common.GithubAppTopBar
import com.githubusers.presentation.common.LoadingScreen
import com.githubusers.presentation.common.getCoilImageLoader
import com.githubusers.ui.theme.GithubUsersTheme
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

@Composable
fun UsersScreen(
    paddingValues: PaddingValues,
    onContainerClick: (GithubUserDto) -> Unit
) {
    val viewModel: UsersViewModel = hiltViewModel()
    val result = viewModel.usersFlow.collectAsStateWithLifecycle()
    when (val data = result.value) {
        is NetworkResult.Empty -> {}
        is NetworkResult.Error -> {}
        is NetworkResult.Loading -> LoadingScreen()
        is NetworkResult.Success -> {
            UsersScreenContent(
                modifier = Modifier.padding(paddingValues),
                githubUsers = data.data,
                onContainerClick = onContainerClick
            )
        }
    }
}

@Composable
private fun UsersScreenContent(
    modifier: Modifier = Modifier,
    githubUsers: List<GithubUserDto>,
    onContainerClick: (GithubUserDto) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier.fillMaxSize()
    ) {
        stickyHeader {
            GithubAppTopBar(
                modifier = Modifier.background(color = Color.White),
                startIcon = null
            )
        }
        items(githubUsers) { user ->
            GithubUserItem(
                modifier = Modifier.padding(horizontal = 16.dp),
                user = user,
                onContainerClick = onContainerClick
            )
        }
    }
}

@Composable
private fun GithubUserItem(
    modifier: Modifier = Modifier,
    user: GithubUserDto,
    onContainerClick: (GithubUserDto) -> Unit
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
private fun UsersScreenContentPreview() {
    GithubUsersTheme {
        UsersScreenContent(
            githubUsers = testUsersResponse(),
            onContainerClick = {}
        )
    }
}

private fun testUsersResponse(): List<GithubUserDto> {
    val json = """
        [
          {
            "login": "mojombo",
            "id": 1,
            "node_id": "MDQ6VXNlcjE=",
            "avatar_url": "https://avatars.githubusercontent.com/u/1?v=4",
            "gravatar_id": "",
            "url": "https://api.github.com/users/mojombo",
            "html_url": "https://github.com/mojombo",
            "followers_url": "https://api.github.com/users/mojombo/followers",
            "following_url": "https://api.github.com/users/mojombo/following{/other_user}",
            "gists_url": "https://api.github.com/users/mojombo/gists{/gist_id}",
            "starred_url": "https://api.github.com/users/mojombo/starred{/owner}{/repo}",
            "subscriptions_url": "https://api.github.com/users/mojombo/subscriptions",
            "organizations_url": "https://api.github.com/users/mojombo/orgs",
            "repos_url": "https://api.github.com/users/mojombo/repos",
            "events_url": "https://api.github.com/users/mojombo/events{/privacy}",
            "received_events_url": "https://api.github.com/users/mojombo/received_events",
            "type": "User",
            "user_view_type": "public",
            "site_admin": false
          },
          {
            "login": "defunkt",
            "id": 2,
            "node_id": "MDQ6VXNlcjI=",
            "avatar_url": "https://avatars.githubusercontent.com/u/2?v=4",
            "gravatar_id": "",
            "url": "https://api.github.com/users/defunkt",
            "html_url": "https://github.com/defunkt",
            "followers_url": "https://api.github.com/users/defunkt/followers",
            "following_url": "https://api.github.com/users/defunkt/following{/other_user}",
            "gists_url": "https://api.github.com/users/defunkt/gists{/gist_id}",
            "starred_url": "https://api.github.com/users/defunkt/starred{/owner}{/repo}",
            "subscriptions_url": "https://api.github.com/users/defunkt/subscriptions",
            "organizations_url": "https://api.github.com/users/defunkt/orgs",
            "repos_url": "https://api.github.com/users/defunkt/repos",
            "events_url": "https://api.github.com/users/defunkt/events{/privacy}",
            "received_events_url": "https://api.github.com/users/defunkt/received_events",
            "type": "User",
            "user_view_type": "public",
            "site_admin": false
          },
          {
            "login": "pjhyett",
            "id": 3,
            "node_id": "MDQ6VXNlcjM=",
            "avatar_url": "https://avatars.githubusercontent.com/u/3?v=4",
            "gravatar_id": "",
            "url": "https://api.github.com/users/pjhyett",
            "html_url": "https://github.com/pjhyett",
            "followers_url": "https://api.github.com/users/pjhyett/followers",
            "following_url": "https://api.github.com/users/pjhyett/following{/other_user}",
            "gists_url": "https://api.github.com/users/pjhyett/gists{/gist_id}",
            "starred_url": "https://api.github.com/users/pjhyett/starred{/owner}{/repo}",
            "subscriptions_url": "https://api.github.com/users/pjhyett/subscriptions",
            "organizations_url": "https://api.github.com/users/pjhyett/orgs",
            "repos_url": "https://api.github.com/users/pjhyett/repos",
            "events_url": "https://api.github.com/users/pjhyett/events{/privacy}",
            "received_events_url": "https://api.github.com/users/pjhyett/received_events",
            "type": "User",
            "user_view_type": "public",
            "site_admin": false
          },
          {
            "login": "wycats",
            "id": 4,
            "node_id": "MDQ6VXNlcjQ=",
            "avatar_url": "https://avatars.githubusercontent.com/u/4?v=4",
            "gravatar_id": "",
            "url": "https://api.github.com/users/wycats",
            "html_url": "https://github.com/wycats",
            "followers_url": "https://api.github.com/users/wycats/followers",
            "following_url": "https://api.github.com/users/wycats/following{/other_user}",
            "gists_url": "https://api.github.com/users/wycats/gists{/gist_id}",
            "starred_url": "https://api.github.com/users/wycats/starred{/owner}{/repo}",
            "subscriptions_url": "https://api.github.com/users/wycats/subscriptions",
            "organizations_url": "https://api.github.com/users/wycats/orgs",
            "repos_url": "https://api.github.com/users/wycats/repos",
            "events_url": "https://api.github.com/users/wycats/events{/privacy}",
            "received_events_url": "https://api.github.com/users/wycats/received_events",
            "type": "User",
            "user_view_type": "public",
            "site_admin": false
          }
        ]
    """.trimIndent()

    val gson = Gson()
    return gson.fromJson(json, object : TypeToken<List<GithubUserDto>>() {}.type)
}