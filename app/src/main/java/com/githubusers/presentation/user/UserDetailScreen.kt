package com.githubusers.presentation.user

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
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
import com.githubusers.data.model.response.GithubUserDetailDto
import com.githubusers.presentation.common.GithubAppButton
import com.githubusers.presentation.common.GithubAppTopBar
import com.githubusers.presentation.common.LoadingScreen
import com.githubusers.presentation.common.getCoilImageLoader
import com.githubusers.ui.theme.GithubUsersTheme
import com.google.gson.Gson

@Composable
fun UserDetailScreen(
    onBackClick: () -> Unit,
    onCheckRepoClick: (GithubUserDetailDto) -> Unit
) {
    val viewModel: UserDetailsViewModel = hiltViewModel()
    val result = viewModel.userDetailsFlow.collectAsStateWithLifecycle()

    when(val data = result.value) {
        is NetworkResult.Empty -> {}
        is NetworkResult.Error -> {}
        is NetworkResult.Loading -> LoadingScreen()
        is NetworkResult.Success -> {
            UserDetailScreenContent(
                user = data.data,
                onBackClick = onBackClick,
                onCheckRepoClick = onCheckRepoClick
            )
        }
    }
}

@Composable
private fun UserDetailScreenContent(
    modifier: Modifier = Modifier,
    user: GithubUserDetailDto,
    onBackClick: () -> Unit,
    onCheckRepoClick: (GithubUserDetailDto) -> Unit
) {
    val context = LocalContext.current
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        GithubAppTopBar(
            modifier = Modifier,
            onStartNavClick = onBackClick
        )
        AsyncImage(
            model = user.avatarUrl,
            contentDescription = "Committer Avatar",
            contentScale = ContentScale.FillBounds,
            imageLoader = getCoilImageLoader(context),
            modifier = Modifier
                .fillMaxWidth(0.5f)
                .aspectRatio(1f)
                .clip(shape = CircleShape)
        )
        Text(
            text = user.name ?: "",
            fontSize = 16.sp,
            fontWeight = FontWeight(500)
        )
        Text(
            text = "Account Type: ${user.userViewType}",
            fontSize = 14.sp,
            color = Color.Black.copy(alpha = 0.7f)
        )
        Spacer(modifier = Modifier.weight(1f))
        GithubAppButton(
            onClick = { onCheckRepoClick(user) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun UserDetailScreenContentPreview() {
    GithubUsersTheme {
        UserDetailScreenContent(
            user = testUserResponse(),
            onBackClick = {},
            onCheckRepoClick = {}
        )
    }
}

private fun testUserResponse(): GithubUserDetailDto {
    val json = """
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
            "site_admin": false,
            "name": "Tom Preston-Werner",
            "company": "@chatterbugapp, @redwoodjs, @preston-werner-ventures ",
            "blog": "http://tom.preston-werner.com",
            "location": "San Francisco",
            "email": null,
            "hireable": null,
            "bio": null,
            "twitter_username": "mojombo",
            "public_repos": 66,
            "public_gists": 62,
            "followers": 24311,
            "following": 11,
            "created_at": "2007-10-20T05:24:19Z",
            "updated_at": "2025-08-19T02:13:46Z"
        }
    """.trimIndent()

    val gson = Gson()
    return gson.fromJson(json, GithubUserDetailDto::class.java)
}