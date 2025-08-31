package com.githubusers.presentation.user_repos

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.githubusers.R
import com.githubusers.core.NetworkResult
import com.githubusers.data.model.response.GithubUserRepositoryDto
import com.githubusers.data.model.response.toReadableDateFormat
import com.githubusers.presentation.common.GithubAppTopBar
import com.githubusers.presentation.common.LoadingScreen
import com.githubusers.ui.theme.GithubUsersTheme
import com.githubusers.ui.theme.cLanguageColor
import com.githubusers.ui.theme.cPPLanguageColor
import com.githubusers.ui.theme.cSharpLanguageColor
import com.githubusers.ui.theme.cssLanguageColor
import com.githubusers.ui.theme.dartLanguageColor
import com.githubusers.ui.theme.goLanguageColor
import com.githubusers.ui.theme.htmlLanguageColor
import com.githubusers.ui.theme.javaLanguageColor
import com.githubusers.ui.theme.javaScriptLanguageColor
import com.githubusers.ui.theme.kotlinLanguageColor
import com.githubusers.ui.theme.powerShellLanguageColor
import com.githubusers.ui.theme.pythonLanguageColor
import com.githubusers.ui.theme.rubyLanguageColor
import com.githubusers.ui.theme.rustLanguageColor
import com.githubusers.ui.theme.swiftLanguageColor
import com.githubusers.ui.theme.typeScriptLanguageColor
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

@Composable
fun UserRepositoriesScreen(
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
                onStartNavClick = onBackClick,
                headline = "Repositories",
                imageVector = null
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
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = userRepo.name ?: "",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight(600),
                color = Color.Blue
            )
            Text(
                text = userRepo.visibility?.replaceFirstChar { it.uppercase() } ?: "",
                style = MaterialTheme.typography.labelSmall,
                color = Color.Black.copy(alpha = 0.8f),
                modifier = Modifier
                    .border(
                        width = 1.dp,
                        color = Color.Black.copy(alpha = 0.5f),
                        shape = CircleShape
                    )
                    .padding(vertical = 1.dp, horizontal = 6.dp)
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            if (!userRepo.language.isNullOrBlank()) {
                Text(
                    text = userRepo.language,
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.Black.copy(alpha = 0.8f),
                    modifier = Modifier
                        .padding(start = 23.dp)
                        .drawBehind {
                            drawCircle(
                                color = getLanguageColor(language = userRepo.language),
                                center = Offset(
                                    x = -40f,
                                    y = this.center.y
                                )
                            )
                        }
                )
            }
            DetailWithImageText(
                text = userRepo.stargazersCount?.toString() ?: "",
                icon = R.drawable.ic_star
            )
            DetailWithImageText(
                text = userRepo.forksCount?.toString() ?: "",
                icon = R.drawable.ic_fork
            )
            val formattedDate = userRepo.updatedAt?.toReadableDateFormat() ?: ""
            val updatedAt = "Updated on $formattedDate"
            Text(
                text = updatedAt,
                style = MaterialTheme.typography.labelSmall,
                color = Color.Black.copy(alpha = 0.8f)
            )
        }
        HorizontalDivider(
            modifier = Modifier
        )
    }
}

@Composable
private fun DetailWithImageText(
    modifier: Modifier = Modifier,
    text: String,
    icon: Int
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Image(
            painter = painterResource(icon),
            contentDescription = "Icon",
            colorFilter = ColorFilter.tint(color = Color.Black.copy(0.5f))
        )
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = Color.Black.copy(alpha = 0.8f)
        )
    }
}

private fun getLanguageColor(language: String): Color {
    return when(language) {
        "Kotlin" -> kotlinLanguageColor
        "Java" -> javaLanguageColor
        "C" -> cLanguageColor
        "C#" -> cSharpLanguageColor
        "C++" -> cPPLanguageColor
        "Swift" -> swiftLanguageColor
        "Python" -> pythonLanguageColor
        "JavaScript" -> javaScriptLanguageColor
        "Go" -> goLanguageColor
        "Dart" -> dartLanguageColor
        "PowerShell" -> powerShellLanguageColor
        "HTML" -> htmlLanguageColor
        "TypeScript" -> typeScriptLanguageColor
        "Rust" -> rustLanguageColor
        "Ruby" -> rubyLanguageColor
        "CSS" -> cssLanguageColor
        else -> Color.Black
    }
}

@Preview(showSystemUi = true)
@Composable
private fun UserRepositoriesScreenContentPreview() {
    GithubUsersTheme {
        UserRepositoriesScreenContent(
            userRepos = getTestRepositories(),
            onBackClick = {}
        )
    }
}

private fun getTestRepositories(): List<GithubUserRepositoryDto> {
    val json = """
        [
          {
    "id": 492274523,
    "node_id": "R_kgDOHVeDWw",
    "name": "BottomSheetCompose",
    "full_name": "philipplackner/BottomSheetCompose",
    "private": false,
    "owner": {
      "login": "philipplackner",
      "id": 53933333,
      "node_id": "MDQ6VXNlcjUzOTMzMzMz",
      "avatar_url": "https://avatars.githubusercontent.com/u/53933333?v=4",
      "gravatar_id": "",
      "url": "https://api.github.com/users/philipplackner",
      "html_url": "https://github.com/philipplackner",
      "followers_url": "https://api.github.com/users/philipplackner/followers",
      "following_url": "https://api.github.com/users/philipplackner/following{/other_user}",
      "gists_url": "https://api.github.com/users/philipplackner/gists{/gist_id}",
      "starred_url": "https://api.github.com/users/philipplackner/starred{/owner}{/repo}",
      "subscriptions_url": "https://api.github.com/users/philipplackner/subscriptions",
      "organizations_url": "https://api.github.com/users/philipplackner/orgs",
      "repos_url": "https://api.github.com/users/philipplackner/repos",
      "events_url": "https://api.github.com/users/philipplackner/events{/privacy}",
      "received_events_url": "https://api.github.com/users/philipplackner/received_events",
      "type": "User",
      "user_view_type": "public",
      "site_admin": false
    },
    "html_url": "https://github.com/philipplackner/BottomSheetCompose",
    "description": null,
    "fork": false,
    "url": "https://api.github.com/repos/philipplackner/BottomSheetCompose",
    "forks_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/forks",
    "keys_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/keys{/key_id}",
    "collaborators_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/collaborators{/collaborator}",
    "teams_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/teams",
    "hooks_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/hooks",
    "issue_events_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/issues/events{/number}",
    "events_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/events",
    "assignees_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/assignees{/user}",
    "branches_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/branches{/branch}",
    "tags_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/tags",
    "blobs_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/git/blobs{/sha}",
    "git_tags_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/git/tags{/sha}",
    "git_refs_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/git/refs{/sha}",
    "trees_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/git/trees{/sha}",
    "statuses_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/statuses/{sha}",
    "languages_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/languages",
    "stargazers_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/stargazers",
    "contributors_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/contributors",
    "subscribers_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/subscribers",
    "subscription_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/subscription",
    "commits_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/commits{/sha}",
    "git_commits_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/git/commits{/sha}",
    "comments_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/comments{/number}",
    "issue_comment_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/issues/comments{/number}",
    "contents_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/contents/{+path}",
    "compare_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/compare/{base}...{head}",
    "merges_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/merges",
    "archive_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/{archive_format}{/ref}",
    "downloads_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/downloads",
    "issues_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/issues{/number}",
    "pulls_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/pulls{/number}",
    "milestones_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/milestones{/number}",
    "notifications_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/notifications{?since,all,participating}",
    "labels_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/labels{/name}",
    "releases_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/releases{/id}",
    "deployments_url": "https://api.github.com/repos/philipplackner/BottomSheetCompose/deployments",
    "created_at": "2022-05-14T16:53:04Z",
    "updated_at": "2024-07-29T03:10:56Z",
    "pushed_at": "2022-05-14T16:53:11Z",
    "git_url": "git://github.com/philipplackner/BottomSheetCompose.git",
    "ssh_url": "git@github.com:philipplackner/BottomSheetCompose.git",
    "clone_url": "https://github.com/philipplackner/BottomSheetCompose.git",
    "svn_url": "https://github.com/philipplackner/BottomSheetCompose",
    "homepage": null,
    "size": 98,
    "stargazers_count": 6,
    "watchers_count": 6,
    "language": "Kotlin",
    "has_issues": true,
    "has_projects": true,
    "has_downloads": true,
    "has_wiki": true,
    "has_pages": false,
    "has_discussions": false,
    "forks_count": 1,
    "mirror_url": null,
    "archived": false,
    "disabled": false,
    "open_issues_count": 0,
    "license": null,
    "allow_forking": true,
    "is_template": false,
    "web_commit_signoff_required": false,
    "topics": [],
    "visibility": "public",
    "forks": 1,
    "open_issues": 0,
    "watchers": 6,
    "default_branch": "master"
  },
          {
            "id": 17358646,
            "node_id": "MDEwOlJlcG9zaXRvcnkxNzM1ODY0Ng==",
            "name": "asteroids",
            "full_name": "mojombo/asteroids",
            "private": false,
            "owner": {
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
            "html_url": "https://github.com/mojombo/asteroids",
            "description": "Destroy your Atom editor, Asteroids style!",
            "fork": false,
            "url": "https://api.github.com/repos/mojombo/asteroids",
            "forks_url": "https://api.github.com/repos/mojombo/asteroids/forks",
            "keys_url": "https://api.github.com/repos/mojombo/asteroids/keys{/key_id}",
            "collaborators_url": "https://api.github.com/repos/mojombo/asteroids/collaborators{/collaborator}",
            "teams_url": "https://api.github.com/repos/mojombo/asteroids/teams",
            "hooks_url": "https://api.github.com/repos/mojombo/asteroids/hooks",
            "issue_events_url": "https://api.github.com/repos/mojombo/asteroids/issues/events{/number}",
            "events_url": "https://api.github.com/repos/mojombo/asteroids/events",
            "assignees_url": "https://api.github.com/repos/mojombo/asteroids/assignees{/user}",
            "branches_url": "https://api.github.com/repos/mojombo/asteroids/branches{/branch}",
            "tags_url": "https://api.github.com/repos/mojombo/asteroids/tags",
            "blobs_url": "https://api.github.com/repos/mojombo/asteroids/git/blobs{/sha}",
            "git_tags_url": "https://api.github.com/repos/mojombo/asteroids/git/tags{/sha}",
            "git_refs_url": "https://api.github.com/repos/mojombo/asteroids/git/refs{/sha}",
            "trees_url": "https://api.github.com/repos/mojombo/asteroids/git/trees{/sha}",
            "statuses_url": "https://api.github.com/repos/mojombo/asteroids/statuses/{sha}",
            "languages_url": "https://api.github.com/repos/mojombo/asteroids/languages",
            "stargazers_url": "https://api.github.com/repos/mojombo/asteroids/stargazers",
            "contributors_url": "https://api.github.com/repos/mojombo/asteroids/contributors",
            "subscribers_url": "https://api.github.com/repos/mojombo/asteroids/subscribers",
            "subscription_url": "https://api.github.com/repos/mojombo/asteroids/subscription",
            "commits_url": "https://api.github.com/repos/mojombo/asteroids/commits{/sha}",
            "git_commits_url": "https://api.github.com/repos/mojombo/asteroids/git/commits{/sha}",
            "comments_url": "https://api.github.com/repos/mojombo/asteroids/comments{/number}",
            "issue_comment_url": "https://api.github.com/repos/mojombo/asteroids/issues/comments{/number}",
            "contents_url": "https://api.github.com/repos/mojombo/asteroids/contents/{+path}",
            "compare_url": "https://api.github.com/repos/mojombo/asteroids/compare/{base}...{head}",
            "merges_url": "https://api.github.com/repos/mojombo/asteroids/merges",
            "archive_url": "https://api.github.com/repos/mojombo/asteroids/{archive_format}{/ref}",
            "downloads_url": "https://api.github.com/repos/mojombo/asteroids/downloads",
            "issues_url": "https://api.github.com/repos/mojombo/asteroids/issues{/number}",
            "pulls_url": "https://api.github.com/repos/mojombo/asteroids/pulls{/number}",
            "milestones_url": "https://api.github.com/repos/mojombo/asteroids/milestones{/number}",
            "notifications_url": "https://api.github.com/repos/mojombo/asteroids/notifications{?since,all,participating}",
            "labels_url": "https://api.github.com/repos/mojombo/asteroids/labels{/name}",
            "releases_url": "https://api.github.com/repos/mojombo/asteroids/releases{/id}",
            "deployments_url": "https://api.github.com/repos/mojombo/asteroids/deployments",
            "created_at": "2014-03-03T07:40:00Z",
            "updated_at": "2025-08-15T21:00:03Z",
            "pushed_at": "2015-03-10T18:18:16Z",
            "git_url": "git://github.com/mojombo/asteroids.git",
            "ssh_url": "git@github.com:mojombo/asteroids.git",
            "clone_url": "https://github.com/mojombo/asteroids.git",
            "svn_url": "https://github.com/mojombo/asteroids",
            "homepage": null,
            "size": 185,
            "stargazers_count": 95,
            "watchers_count": 95,
            "language": "JavaScript",
            "has_issues": true,
            "has_projects": true,
            "has_downloads": true,
            "has_wiki": true,
            "has_pages": false,
            "has_discussions": false,
            "forks_count": 14,
            "mirror_url": null,
            "archived": false,
            "disabled": false,
            "open_issues_count": 3,
            "license": {
              "key": "other",
              "name": "Other",
              "spdx_id": "NOASSERTION",
              "url": null,
              "node_id": "MDc6TGljZW5zZTA="
            },
            "allow_forking": true,
            "is_template": false,
            "web_commit_signoff_required": false,
            "topics": [],
            "visibility": "public",
            "forks": 14,
            "open_issues": 3,
            "watchers": 95,
            "default_branch": "master"
          },
          {
            "id": 29941343,
            "node_id": "MDEwOlJlcG9zaXRvcnkyOTk0MTM0Mw==",
            "name": "benbalter.github.com",
            "full_name": "mojombo/benbalter.github.com",
            "private": false,
            "owner": {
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
            "html_url": "https://github.com/mojombo/benbalter.github.com",
            "description": "The personal website of Ben Balter. Built using Jekyll and GitHub Pages. See humans.txt for more infos.",
            "fork": true,
            "url": "https://api.github.com/repos/mojombo/benbalter.github.com",
            "forks_url": "https://api.github.com/repos/mojombo/benbalter.github.com/forks",
            "keys_url": "https://api.github.com/repos/mojombo/benbalter.github.com/keys{/key_id}",
            "collaborators_url": "https://api.github.com/repos/mojombo/benbalter.github.com/collaborators{/collaborator}",
            "teams_url": "https://api.github.com/repos/mojombo/benbalter.github.com/teams",
            "hooks_url": "https://api.github.com/repos/mojombo/benbalter.github.com/hooks",
            "issue_events_url": "https://api.github.com/repos/mojombo/benbalter.github.com/issues/events{/number}",
            "events_url": "https://api.github.com/repos/mojombo/benbalter.github.com/events",
            "assignees_url": "https://api.github.com/repos/mojombo/benbalter.github.com/assignees{/user}",
            "branches_url": "https://api.github.com/repos/mojombo/benbalter.github.com/branches{/branch}",
            "tags_url": "https://api.github.com/repos/mojombo/benbalter.github.com/tags",
            "blobs_url": "https://api.github.com/repos/mojombo/benbalter.github.com/git/blobs{/sha}",
            "git_tags_url": "https://api.github.com/repos/mojombo/benbalter.github.com/git/tags{/sha}",
            "git_refs_url": "https://api.github.com/repos/mojombo/benbalter.github.com/git/refs{/sha}",
            "trees_url": "https://api.github.com/repos/mojombo/benbalter.github.com/git/trees{/sha}",
            "statuses_url": "https://api.github.com/repos/mojombo/benbalter.github.com/statuses/{sha}",
            "languages_url": "https://api.github.com/repos/mojombo/benbalter.github.com/languages",
            "stargazers_url": "https://api.github.com/repos/mojombo/benbalter.github.com/stargazers",
            "contributors_url": "https://api.github.com/repos/mojombo/benbalter.github.com/contributors",
            "subscribers_url": "https://api.github.com/repos/mojombo/benbalter.github.com/subscribers",
            "subscription_url": "https://api.github.com/repos/mojombo/benbalter.github.com/subscription",
            "commits_url": "https://api.github.com/repos/mojombo/benbalter.github.com/commits{/sha}",
            "git_commits_url": "https://api.github.com/repos/mojombo/benbalter.github.com/git/commits{/sha}",
            "comments_url": "https://api.github.com/repos/mojombo/benbalter.github.com/comments{/number}",
            "issue_comment_url": "https://api.github.com/repos/mojombo/benbalter.github.com/issues/comments{/number}",
            "contents_url": "https://api.github.com/repos/mojombo/benbalter.github.com/contents/{+path}",
            "compare_url": "https://api.github.com/repos/mojombo/benbalter.github.com/compare/{base}...{head}",
            "merges_url": "https://api.github.com/repos/mojombo/benbalter.github.com/merges",
            "archive_url": "https://api.github.com/repos/mojombo/benbalter.github.com/{archive_format}{/ref}",
            "downloads_url": "https://api.github.com/repos/mojombo/benbalter.github.com/downloads",
            "issues_url": "https://api.github.com/repos/mojombo/benbalter.github.com/issues{/number}",
            "pulls_url": "https://api.github.com/repos/mojombo/benbalter.github.com/pulls{/number}",
            "milestones_url": "https://api.github.com/repos/mojombo/benbalter.github.com/milestones{/number}",
            "notifications_url": "https://api.github.com/repos/mojombo/benbalter.github.com/notifications{?since,all,participating}",
            "labels_url": "https://api.github.com/repos/mojombo/benbalter.github.com/labels{/name}",
            "releases_url": "https://api.github.com/repos/mojombo/benbalter.github.com/releases{/id}",
            "deployments_url": "https://api.github.com/repos/mojombo/benbalter.github.com/deployments",
            "created_at": "2015-01-27T23:54:05Z",
            "updated_at": "2023-11-29T23:19:06Z",
            "pushed_at": "2015-01-27T23:54:33Z",
            "git_url": "git://github.com/mojombo/benbalter.github.com.git",
            "ssh_url": "git@github.com:mojombo/benbalter.github.com.git",
            "clone_url": "https://github.com/mojombo/benbalter.github.com.git",
            "svn_url": "https://github.com/mojombo/benbalter.github.com",
            "homepage": "http://ben.balter.com",
            "size": 20836,
            "stargazers_count": 6,
            "watchers_count": 6,
            "language": "CSS",
            "has_issues": false,
            "has_projects": true,
            "has_downloads": true,
            "has_wiki": false,
            "has_pages": false,
            "has_discussions": false,
            "forks_count": 6,
            "mirror_url": null,
            "archived": false,
            "disabled": false,
            "open_issues_count": 0,
            "license": null,
            "allow_forking": true,
            "is_template": false,
            "web_commit_signoff_required": false,
            "topics": [],
            "visibility": "public",
            "forks": 6,
            "open_issues": 0,
            "watchers": 6,
            "default_branch": "master"
          },
          {
            "id": 330651,
            "node_id": "MDEwOlJlcG9zaXRvcnkzMzA2NTE=",
            "name": "bert",
            "full_name": "mojombo/bert",
            "private": false,
            "owner": {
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
            "html_url": "https://github.com/mojombo/bert",
            "description": "BERT (Binary ERlang Term) serialization library for Ruby.",
            "fork": false,
            "url": "https://api.github.com/repos/mojombo/bert",
            "forks_url": "https://api.github.com/repos/mojombo/bert/forks",
            "keys_url": "https://api.github.com/repos/mojombo/bert/keys{/key_id}",
            "collaborators_url": "https://api.github.com/repos/mojombo/bert/collaborators{/collaborator}",
            "teams_url": "https://api.github.com/repos/mojombo/bert/teams",
            "hooks_url": "https://api.github.com/repos/mojombo/bert/hooks",
            "issue_events_url": "https://api.github.com/repos/mojombo/bert/issues/events{/number}",
            "events_url": "https://api.github.com/repos/mojombo/bert/events",
            "assignees_url": "https://api.github.com/repos/mojombo/bert/assignees{/user}",
            "branches_url": "https://api.github.com/repos/mojombo/bert/branches{/branch}",
            "tags_url": "https://api.github.com/repos/mojombo/bert/tags",
            "blobs_url": "https://api.github.com/repos/mojombo/bert/git/blobs{/sha}",
            "git_tags_url": "https://api.github.com/repos/mojombo/bert/git/tags{/sha}",
            "git_refs_url": "https://api.github.com/repos/mojombo/bert/git/refs{/sha}",
            "trees_url": "https://api.github.com/repos/mojombo/bert/git/trees{/sha}",
            "statuses_url": "https://api.github.com/repos/mojombo/bert/statuses/{sha}",
            "languages_url": "https://api.github.com/repos/mojombo/bert/languages",
            "stargazers_url": "https://api.github.com/repos/mojombo/bert/stargazers",
            "contributors_url": "https://api.github.com/repos/mojombo/bert/contributors",
            "subscribers_url": "https://api.github.com/repos/mojombo/bert/subscribers",
            "subscription_url": "https://api.github.com/repos/mojombo/bert/subscription",
            "commits_url": "https://api.github.com/repos/mojombo/bert/commits{/sha}",
            "git_commits_url": "https://api.github.com/repos/mojombo/bert/git/commits{/sha}",
            "comments_url": "https://api.github.com/repos/mojombo/bert/comments{/number}",
            "issue_comment_url": "https://api.github.com/repos/mojombo/bert/issues/comments{/number}",
            "contents_url": "https://api.github.com/repos/mojombo/bert/contents/{+path}",
            "compare_url": "https://api.github.com/repos/mojombo/bert/compare/{base}...{head}",
            "merges_url": "https://api.github.com/repos/mojombo/bert/merges",
            "archive_url": "https://api.github.com/repos/mojombo/bert/{archive_format}{/ref}",
            "downloads_url": "https://api.github.com/repos/mojombo/bert/downloads",
            "issues_url": "https://api.github.com/repos/mojombo/bert/issues{/number}",
            "pulls_url": "https://api.github.com/repos/mojombo/bert/pulls{/number}",
            "milestones_url": "https://api.github.com/repos/mojombo/bert/milestones{/number}",
            "notifications_url": "https://api.github.com/repos/mojombo/bert/notifications{?since,all,participating}",
            "labels_url": "https://api.github.com/repos/mojombo/bert/labels{/name}",
            "releases_url": "https://api.github.com/repos/mojombo/bert/releases{/id}",
            "deployments_url": "https://api.github.com/repos/mojombo/bert/deployments",
            "created_at": "2009-10-08T06:06:25Z",
            "updated_at": "2025-08-22T16:58:57Z",
            "pushed_at": "2023-10-31T17:14:29Z",
            "git_url": "git://github.com/mojombo/bert.git",
            "ssh_url": "git@github.com:mojombo/bert.git",
            "clone_url": "https://github.com/mojombo/bert.git",
            "svn_url": "https://github.com/mojombo/bert",
            "homepage": "",
            "size": 186,
            "stargazers_count": 208,
            "watchers_count": 208,
            "language": "Ruby",
            "has_issues": true,
            "has_projects": true,
            "has_downloads": true,
            "has_wiki": true,
            "has_pages": false,
            "has_discussions": false,
            "forks_count": 58,
            "mirror_url": null,
            "archived": false,
            "disabled": false,
            "open_issues_count": 11,
            "license": {
              "key": "mit",
              "name": "MIT License",
              "spdx_id": "MIT",
              "url": "https://api.github.com/licenses/mit",
              "node_id": "MDc6TGljZW5zZTEz"
            },
            "allow_forking": true,
            "is_template": false,
            "web_commit_signoff_required": false,
            "topics": [],
            "visibility": "public",
            "forks": 58,
            "open_issues": 11,
            "watchers": 208,
            "default_branch": "master"
          },
          {
            "id": 444244,
            "node_id": "MDEwOlJlcG9zaXRvcnk0NDQyNDQ=",
            "name": "bert.erl",
            "full_name": "mojombo/bert.erl",
            "private": false,
            "owner": {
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
            "html_url": "https://github.com/mojombo/bert.erl",
            "description": "Erlang BERT encoder/decoder",
            "fork": false,
            "url": "https://api.github.com/repos/mojombo/bert.erl",
            "forks_url": "https://api.github.com/repos/mojombo/bert.erl/forks",
            "keys_url": "https://api.github.com/repos/mojombo/bert.erl/keys{/key_id}",
            "collaborators_url": "https://api.github.com/repos/mojombo/bert.erl/collaborators{/collaborator}",
            "teams_url": "https://api.github.com/repos/mojombo/bert.erl/teams",
            "hooks_url": "https://api.github.com/repos/mojombo/bert.erl/hooks",
            "issue_events_url": "https://api.github.com/repos/mojombo/bert.erl/issues/events{/number}",
            "events_url": "https://api.github.com/repos/mojombo/bert.erl/events",
            "assignees_url": "https://api.github.com/repos/mojombo/bert.erl/assignees{/user}",
            "branches_url": "https://api.github.com/repos/mojombo/bert.erl/branches{/branch}",
            "tags_url": "https://api.github.com/repos/mojombo/bert.erl/tags",
            "blobs_url": "https://api.github.com/repos/mojombo/bert.erl/git/blobs{/sha}",
            "git_tags_url": "https://api.github.com/repos/mojombo/bert.erl/git/tags{/sha}",
            "git_refs_url": "https://api.github.com/repos/mojombo/bert.erl/git/refs{/sha}",
            "trees_url": "https://api.github.com/repos/mojombo/bert.erl/git/trees{/sha}",
            "statuses_url": "https://api.github.com/repos/mojombo/bert.erl/statuses/{sha}",
            "languages_url": "https://api.github.com/repos/mojombo/bert.erl/languages",
            "stargazers_url": "https://api.github.com/repos/mojombo/bert.erl/stargazers",
            "contributors_url": "https://api.github.com/repos/mojombo/bert.erl/contributors",
            "subscribers_url": "https://api.github.com/repos/mojombo/bert.erl/subscribers",
            "subscription_url": "https://api.github.com/repos/mojombo/bert.erl/subscription",
            "commits_url": "https://api.github.com/repos/mojombo/bert.erl/commits{/sha}",
            "git_commits_url": "https://api.github.com/repos/mojombo/bert.erl/git/commits{/sha}",
            "comments_url": "https://api.github.com/repos/mojombo/bert.erl/comments{/number}",
            "issue_comment_url": "https://api.github.com/repos/mojombo/bert.erl/issues/comments{/number}",
            "contents_url": "https://api.github.com/repos/mojombo/bert.erl/contents/{+path}",
            "compare_url": "https://api.github.com/repos/mojombo/bert.erl/compare/{base}...{head}",
            "merges_url": "https://api.github.com/repos/mojombo/bert.erl/merges",
            "archive_url": "https://api.github.com/repos/mojombo/bert.erl/{archive_format}{/ref}",
            "downloads_url": "https://api.github.com/repos/mojombo/bert.erl/downloads",
            "issues_url": "https://api.github.com/repos/mojombo/bert.erl/issues{/number}",
            "pulls_url": "https://api.github.com/repos/mojombo/bert.erl/pulls{/number}",
            "milestones_url": "https://api.github.com/repos/mojombo/bert.erl/milestones{/number}",
            "notifications_url": "https://api.github.com/repos/mojombo/bert.erl/notifications{?since,all,participating}",
            "labels_url": "https://api.github.com/repos/mojombo/bert.erl/labels{/name}",
            "releases_url": "https://api.github.com/repos/mojombo/bert.erl/releases{/id}",
            "deployments_url": "https://api.github.com/repos/mojombo/bert.erl/deployments",
            "created_at": "2009-12-21T02:10:34Z",
            "updated_at": "2025-04-03T15:10:33Z",
            "pushed_at": "2010-01-08T00:12:10Z",
            "git_url": "git://github.com/mojombo/bert.erl.git",
            "ssh_url": "git@github.com:mojombo/bert.erl.git",
            "clone_url": "https://github.com/mojombo/bert.erl.git",
            "svn_url": "https://github.com/mojombo/bert.erl",
            "homepage": "",
            "size": 246,
            "stargazers_count": 99,
            "watchers_count": 99,
            "language": "Erlang",
            "has_issues": true,
            "has_projects": true,
            "has_downloads": true,
            "has_wiki": true,
            "has_pages": false,
            "has_discussions": false,
            "forks_count": 43,
            "mirror_url": null,
            "archived": false,
            "disabled": false,
            "open_issues_count": 5,
            "license": {
              "key": "mit",
              "name": "MIT License",
              "spdx_id": "MIT",
              "url": "https://api.github.com/licenses/mit",
              "node_id": "MDc6TGljZW5zZTEz"
            },
            "allow_forking": true,
            "is_template": false,
            "web_commit_signoff_required": false,
            "topics": [],
            "visibility": "public",
            "forks": 43,
            "open_issues": 5,
            "watchers": 99,
            "default_branch": "master"
          },
          {
            "id": 204457,
            "node_id": "MDEwOlJlcG9zaXRvcnkyMDQ0NTc=",
            "name": "bertrpc",
            "full_name": "mojombo/bertrpc",
            "private": false,
            "owner": {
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
            "html_url": "https://github.com/mojombo/bertrpc",
            "description": "BERTRPC is a Ruby BERT-RPC client library.",
            "fork": false,
            "url": "https://api.github.com/repos/mojombo/bertrpc",
            "forks_url": "https://api.github.com/repos/mojombo/bertrpc/forks",
            "keys_url": "https://api.github.com/repos/mojombo/bertrpc/keys{/key_id}",
            "collaborators_url": "https://api.github.com/repos/mojombo/bertrpc/collaborators{/collaborator}",
            "teams_url": "https://api.github.com/repos/mojombo/bertrpc/teams",
            "hooks_url": "https://api.github.com/repos/mojombo/bertrpc/hooks",
            "issue_events_url": "https://api.github.com/repos/mojombo/bertrpc/issues/events{/number}",
            "events_url": "https://api.github.com/repos/mojombo/bertrpc/events",
            "assignees_url": "https://api.github.com/repos/mojombo/bertrpc/assignees{/user}",
            "branches_url": "https://api.github.com/repos/mojombo/bertrpc/branches{/branch}",
            "tags_url": "https://api.github.com/repos/mojombo/bertrpc/tags",
            "blobs_url": "https://api.github.com/repos/mojombo/bertrpc/git/blobs{/sha}",
            "git_tags_url": "https://api.github.com/repos/mojombo/bertrpc/git/tags{/sha}",
            "git_refs_url": "https://api.github.com/repos/mojombo/bertrpc/git/refs{/sha}",
            "trees_url": "https://api.github.com/repos/mojombo/bertrpc/git/trees{/sha}",
            "statuses_url": "https://api.github.com/repos/mojombo/bertrpc/statuses/{sha}",
            "languages_url": "https://api.github.com/repos/mojombo/bertrpc/languages",
            "stargazers_url": "https://api.github.com/repos/mojombo/bertrpc/stargazers",
            "contributors_url": "https://api.github.com/repos/mojombo/bertrpc/contributors",
            "subscribers_url": "https://api.github.com/repos/mojombo/bertrpc/subscribers",
            "subscription_url": "https://api.github.com/repos/mojombo/bertrpc/subscription",
            "commits_url": "https://api.github.com/repos/mojombo/bertrpc/commits{/sha}",
            "git_commits_url": "https://api.github.com/repos/mojombo/bertrpc/git/commits{/sha}",
            "comments_url": "https://api.github.com/repos/mojombo/bertrpc/comments{/number}",
            "issue_comment_url": "https://api.github.com/repos/mojombo/bertrpc/issues/comments{/number}",
            "contents_url": "https://api.github.com/repos/mojombo/bertrpc/contents/{+path}",
            "compare_url": "https://api.github.com/repos/mojombo/bertrpc/compare/{base}...{head}",
            "merges_url": "https://api.github.com/repos/mojombo/bertrpc/merges",
            "archive_url": "https://api.github.com/repos/mojombo/bertrpc/{archive_format}{/ref}",
            "downloads_url": "https://api.github.com/repos/mojombo/bertrpc/downloads",
            "issues_url": "https://api.github.com/repos/mojombo/bertrpc/issues{/number}",
            "pulls_url": "https://api.github.com/repos/mojombo/bertrpc/pulls{/number}",
            "milestones_url": "https://api.github.com/repos/mojombo/bertrpc/milestones{/number}",
            "notifications_url": "https://api.github.com/repos/mojombo/bertrpc/notifications{?since,all,participating}",
            "labels_url": "https://api.github.com/repos/mojombo/bertrpc/labels{/name}",
            "releases_url": "https://api.github.com/repos/mojombo/bertrpc/releases{/id}",
            "deployments_url": "https://api.github.com/repos/mojombo/bertrpc/deployments",
            "created_at": "2009-05-19T02:44:01Z",
            "updated_at": "2025-08-22T16:59:00Z",
            "pushed_at": "2014-08-11T20:59:15Z",
            "git_url": "git://github.com/mojombo/bertrpc.git",
            "ssh_url": "git@github.com:mojombo/bertrpc.git",
            "clone_url": "https://github.com/mojombo/bertrpc.git",
            "svn_url": "https://github.com/mojombo/bertrpc",
            "homepage": "",
            "size": 260,
            "stargazers_count": 167,
            "watchers_count": 167,
            "language": "Ruby",
            "has_issues": true,
            "has_projects": true,
            "has_downloads": true,
            "has_wiki": true,
            "has_pages": false,
            "has_discussions": false,
            "forks_count": 21,
            "mirror_url": null,
            "archived": false,
            "disabled": false,
            "open_issues_count": 0,
            "license": {
              "key": "mit",
              "name": "MIT License",
              "spdx_id": "MIT",
              "url": "https://api.github.com/licenses/mit",
              "node_id": "MDc6TGljZW5zZTEz"
            },
            "allow_forking": true,
            "is_template": false,
            "web_commit_signoff_required": false,
            "topics": [],
            "visibility": "public",
            "forks": 21,
            "open_issues": 0,
            "watchers": 167,
            "default_branch": "master"
          },
          {
            "id": 6664329,
            "node_id": "MDEwOlJlcG9zaXRvcnk2NjY0MzI5",
            "name": "bower",
            "full_name": "mojombo/bower",
            "private": false,
            "owner": {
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
            "html_url": "https://github.com/mojombo/bower",
            "description": "A package manager for the web",
            "fork": true,
            "url": "https://api.github.com/repos/mojombo/bower",
            "forks_url": "https://api.github.com/repos/mojombo/bower/forks",
            "keys_url": "https://api.github.com/repos/mojombo/bower/keys{/key_id}",
            "collaborators_url": "https://api.github.com/repos/mojombo/bower/collaborators{/collaborator}",
            "teams_url": "https://api.github.com/repos/mojombo/bower/teams",
            "hooks_url": "https://api.github.com/repos/mojombo/bower/hooks",
            "issue_events_url": "https://api.github.com/repos/mojombo/bower/issues/events{/number}",
            "events_url": "https://api.github.com/repos/mojombo/bower/events",
            "assignees_url": "https://api.github.com/repos/mojombo/bower/assignees{/user}",
            "branches_url": "https://api.github.com/repos/mojombo/bower/branches{/branch}",
            "tags_url": "https://api.github.com/repos/mojombo/bower/tags",
            "blobs_url": "https://api.github.com/repos/mojombo/bower/git/blobs{/sha}",
            "git_tags_url": "https://api.github.com/repos/mojombo/bower/git/tags{/sha}",
            "git_refs_url": "https://api.github.com/repos/mojombo/bower/git/refs{/sha}",
            "trees_url": "https://api.github.com/repos/mojombo/bower/git/trees{/sha}",
            "statuses_url": "https://api.github.com/repos/mojombo/bower/statuses/{sha}",
            "languages_url": "https://api.github.com/repos/mojombo/bower/languages",
            "stargazers_url": "https://api.github.com/repos/mojombo/bower/stargazers",
            "contributors_url": "https://api.github.com/repos/mojombo/bower/contributors",
            "subscribers_url": "https://api.github.com/repos/mojombo/bower/subscribers",
            "subscription_url": "https://api.github.com/repos/mojombo/bower/subscription",
            "commits_url": "https://api.github.com/repos/mojombo/bower/commits{/sha}",
            "git_commits_url": "https://api.github.com/repos/mojombo/bower/git/commits{/sha}",
            "comments_url": "https://api.github.com/repos/mojombo/bower/comments{/number}",
            "issue_comment_url": "https://api.github.com/repos/mojombo/bower/issues/comments{/number}",
            "contents_url": "https://api.github.com/repos/mojombo/bower/contents/{+path}",
            "compare_url": "https://api.github.com/repos/mojombo/bower/compare/{base}...{head}",
            "merges_url": "https://api.github.com/repos/mojombo/bower/merges",
            "archive_url": "https://api.github.com/repos/mojombo/bower/{archive_format}{/ref}",
            "downloads_url": "https://api.github.com/repos/mojombo/bower/downloads",
            "issues_url": "https://api.github.com/repos/mojombo/bower/issues{/number}",
            "pulls_url": "https://api.github.com/repos/mojombo/bower/pulls{/number}",
            "milestones_url": "https://api.github.com/repos/mojombo/bower/milestones{/number}",
            "notifications_url": "https://api.github.com/repos/mojombo/bower/notifications{?since,all,participating}",
            "labels_url": "https://api.github.com/repos/mojombo/bower/labels{/name}",
            "releases_url": "https://api.github.com/repos/mojombo/bower/releases{/id}",
            "deployments_url": "https://api.github.com/repos/mojombo/bower/deployments",
            "created_at": "2012-11-13T02:32:34Z",
            "updated_at": "2023-11-29T23:19:06Z",
            "pushed_at": "2012-11-13T02:34:11Z",
            "git_url": "git://github.com/mojombo/bower.git",
            "ssh_url": "git@github.com:mojombo/bower.git",
            "clone_url": "https://github.com/mojombo/bower.git",
            "svn_url": "https://github.com/mojombo/bower",
            "homepage": "http://twitter.github.com/bower/",
            "size": 333,
            "stargazers_count": 6,
            "watchers_count": 6,
            "language": "JavaScript",
            "has_issues": false,
            "has_projects": true,
            "has_downloads": true,
            "has_wiki": true,
            "has_pages": false,
            "has_discussions": false,
            "forks_count": 3,
            "mirror_url": null,
            "archived": false,
            "disabled": false,
            "open_issues_count": 0,
            "license": {
              "key": "mit",
              "name": "MIT License",
              "spdx_id": "MIT",
              "url": "https://api.github.com/licenses/mit",
              "node_id": "MDc6TGljZW5zZTEz"
            },
            "allow_forking": true,
            "is_template": false,
            "web_commit_signoff_required": false,
            "topics": [],
            "visibility": "public",
            "forks": 3,
            "open_issues": 0,
            "watchers": 6,
            "default_branch": "master"
          }
        ]
    """.trimIndent()
    val gson = Gson()
    return gson.fromJson(json, object : TypeToken<List<GithubUserRepositoryDto>>() {}.type)
}