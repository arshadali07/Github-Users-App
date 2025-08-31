package com.githubusers.presentation.user

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.githubusers.R
import com.githubusers.core.NetworkResult
import com.githubusers.data.model.response.GithubUserDetailDto
import com.githubusers.data.model.response.toFollowersFormat
import com.githubusers.presentation.common.GithubAppButton
import com.githubusers.presentation.common.GithubAppTopBar
import com.githubusers.presentation.common.ImageWithTextComponent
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
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        HeaderComponent(
            modifier = Modifier,
            user = user,
            onBackClick = onBackClick
        )
        Spacer(modifier = Modifier.weight(1f))
        if (user.publicRepos?.let { it > 0 } == true) {
            GithubAppButton(
                onClick = { onCheckRepoClick(user) },
                content = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_repository),
                            contentDescription = "Location Icon",
                            colorFilter = ColorFilter.tint(color = Color.White),
                            modifier = Modifier.size(width = 32.dp, height = 20.dp)
                        )
                        Text(
                            text = "Repositories",
                            fontSize = 14.sp,
                            color = Color.White,
                        )
                        Text(
                            text = user.publicRepos.toString(),
                            fontSize = 10.sp,
                            color = Color.White,
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .background(
                                    color = Color.White.copy(alpha = 0.5f),
                                    shape = CircleShape
                                )
                                .padding(horizontal = 8.dp)
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            )
        }
    }
}

@Composable
private fun HeaderComponent(
    modifier: Modifier = Modifier,
    user: GithubUserDetailDto,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = Color.Black,
                shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)
            )
            .padding(bottom = 24.dp)
    ) {
        GithubAppTopBar(
            modifier = Modifier,
            headline = "Details",
            textColor = Color.White,
            onStartNavClick = onBackClick
        )
        AsyncImage(
            model = user.avatarUrl,
            contentDescription = "Committer Avatar",
            contentScale = ContentScale.FillBounds,
            imageLoader = getCoilImageLoader(context),
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(0.3f)
                .aspectRatio(1f)
                .border(
                    width = 1.dp,
                    color = Color.White.copy(alpha = 0.5f),
                    shape = CircleShape
                )
                .clip(shape = CircleShape)
        )
        val userName = user.login?.replaceFirstChar { it.uppercase() } ?: ""
        val name = user.name ?: userName
        if (name.isNotBlank()) {
            Text(
                text = name,
                fontSize = 16.sp,
                fontWeight = FontWeight(500),
                color = Color.White,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
        if (!name.equals(userName, true)) {
            Text(
                text = userName,
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.6f),
                modifier = Modifier
            )
        }
        if (!user.bio.isNullOrBlank()) {
            Text(
                text = user.bio,
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, start = 16.dp, end = 16.dp)
            )
        }
        if (user.followers?.let { it > 0 } == true) {
            val stringBuilder = buildAnnotatedString {
                withStyle(style = SpanStyle(fontWeight = FontWeight(800))) {
                    append(user.followers.toFollowersFormat())
                }
                val text = if (user.followers == 1) " follower" else " followers"
                append(text)

                if (user.following?.let { it >= 1 } == true) {
                    withStyle(style = SpanStyle(fontWeight = FontWeight(800))) {
                        append(" • ")
                        append(user.following.toFollowersFormat())
                    }
                    append(" following")
                }
            }
            ImageWithTextComponent(
                image = R.drawable.ic_follow_us,
                textAnnotatedString = stringBuilder,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        if (!user.email.isNullOrBlank()) {
            ImageWithTextComponent(
                text = user.email,
                icon = Icons.Default.Email,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        if (!user.location.isNullOrBlank()) {
            ImageWithTextComponent(
                text = user.location,
                icon = Icons.Default.Place,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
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
            "bio": "I post awesome Android stuff on my Instagram page @_philipplackner_ and on my YouTube channel Philipp Lackner.",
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