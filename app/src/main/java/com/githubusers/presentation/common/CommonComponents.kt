package com.githubusers.presentation.common

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.fastForEach
import com.githubusers.R
import com.githubusers.presentation.users.FilterType

@Preview(showBackground = true)
@Composable
fun GithubAppTopBar(
    modifier: Modifier = Modifier,
    headline: String? = "Users",
    textColor: Color = Color.Black,
    startIcon: Int? = R.drawable.ic_back_arrow_black_7_12_pixel,
    imageVector: ImageVector? = ImageVector.vectorResource(R.drawable.ic_filter),
    searchVector: ImageVector? = null,
    inputValue: String = "",
    onStartNavClick: () -> Unit = {},
    onValueChange: (String) -> Unit = {},
    selectedFilterType: FilterType = FilterType.NONE,
    filterTypes: List<FilterType> = FilterType.entries.toList(),
    onFilterChange: (FilterType) -> Unit = {},
    onApplyFilterClick: () -> Unit = {},
    onRemoveFilterClick: () -> Unit = {},
    onSearchClick: () -> Unit = {}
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
            if (startIcon != null) {
                GithubAppImageButton(
                    image = startIcon,
                    onClick = onStartNavClick,
                    modifier = Modifier
                )
            }
            if (!headline.isNullOrBlank()) {
                Text(
                    text = headline,
                    fontWeight = FontWeight(700),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = textColor
                    ),
                    modifier = Modifier.weight(1f)
                )
            }
            imageVector?.let {
                IconButton(
                    modifier = Modifier.size(40.dp),
                    onClick = { showSearchContent = !showSearchContent },
                    content = {
                        Icon(
                            imageVector = imageVector,
                            contentDescription = "Filter"
                        )
                    }
                )
            }
            searchVector?.let {
                IconButton(
                    modifier = Modifier.size(40.dp),
                    onClick = onSearchClick,
                    content = {
                        Icon(
                            imageVector = searchVector,
                            contentDescription = "Search"
                        )
                    }
                )
            }
        }
        if (showSearchContent) {
            if (selectedFilterType != FilterType.NONE) {
                val keyboardType = if (selectedFilterType == FilterType.SINCE) KeyboardType.Number
                else KeyboardType.Text
                val hintText = if (selectedFilterType == FilterType.SINCE) "Search with greater that ID"
                else "Search with username"
                GithubUserInputField(
                    modifier = Modifier.fillMaxWidth(),
                    label = hintText,
                    value = inputValue,
                    onValueChange = onValueChange,
                    keyboardType = keyboardType
                )
            }
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                val filterShape = RoundedCornerShape(40.dp)
                filterTypes.fastForEach { filter ->
                    val textBorderColor = if (selectedFilterType == filter) Color.Black
                    else Color.Black.copy(alpha = 0.2f)
                    Text(
                        text = filter.toString(),
                        fontSize = 12.sp,
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = textBorderColor,
                                shape = filterShape
                            )
                            .clip(shape = filterShape)
                            .clickable { onFilterChange(filter) }
                            .padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }
            }
            if (selectedFilterType == FilterType.SINCE) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val paddingValue =PaddingValues(vertical = 8.dp, horizontal = 20.dp)
                    GithubAppButton(
                        buttonText = "Apply Filter",
                        onClick = onApplyFilterClick,
                        paddingValues = paddingValue
                    )
                    GithubAppButton(
                        buttonText = "Remove Filter",
                        onClick = {
                            onRemoveFilterClick()
                            showSearchContent = false
                        },
                        textColor = Color.Black,
                        buttonColor = Color.Transparent,
                        borderStroke = BorderStroke(
                            width = 1.dp,
                            color = Color.Black
                        ),
                        paddingValues = paddingValue
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GithubAppImageButton(
    modifier: Modifier = Modifier,
    image: Int = R.drawable.ic_back_arrow_black_7_12_pixel,
    onClick: () -> Unit = {}
) {
    val shape = RoundedCornerShape(size = 8.dp)
    Icon(
        painter = painterResource(id = image),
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
    paddingValues: PaddingValues = PaddingValues(vertical = 12.dp, horizontal = 36.dp),
    textColor: Color = Color.White,
    buttonColor: Color = Color.Black,
    borderStroke: BorderStroke? = null,
    isLoading: Boolean = false,
    isEnabled: Boolean = true,
    content: (@Composable () -> Unit)? = null
) {
    Button(
        modifier = modifier,
        onClick = onClick,
        content = {
            if (isLoading) {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.size(30.dp)
                )
            } else {
                if (content != null) {
                    content()
                } else {
                    Text(
                        text = buttonText,
                        color = textColor
                    )
                }
            }
        },
        enabled = isEnabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = buttonColor
        ),
        border = borderStroke,
        contentPadding = paddingValues
    )
}

@Composable
fun ImageWithTextComponent(
    modifier: Modifier = Modifier,
    spacing: Dp = 5.dp,
    text: String = "",
    textAnnotatedString: AnnotatedString? = null,
    icon: ImageVector? = Icons.Default.Place,
    image: Int? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(spacing),
        modifier = modifier
    ) {
        if (image != null) {
            Icon(
                painter = painterResource(image),
                contentDescription = "Location Icon",
                tint = Color.White
            )
        } else if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = "Location Icon",
                tint = Color.White
            )
        }
        if (!textAnnotatedString.isNullOrBlank()) {
            Text(
                text = textAnnotatedString,
                fontSize = 14.sp,
                color = Color.White,
            )
        } else {
            Text(
                text = text,
                fontSize = 14.sp,
                color = Color.White,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GithubUserInputField(
    modifier: Modifier = Modifier,
    value: String = "Hello",
    onValueChange: (String) -> Unit = {},
    label: String? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Default
) {
    var isFocused by remember { mutableStateOf(false) }
    val borderColor = if (isFocused) Color.Black else Color.Black.copy(
        alpha = 0.2f
    )
    TextField(
        modifier = modifier
            .border(
                width = 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(16.dp)
            )
            .onFocusChanged { focusState -> isFocused = focusState.isFocused },
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        label = {
            if (!label.isNullOrBlank()) {
                Text(text = label)
            }
        },
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = keyboardType,
            imeAction = imeAction
        ),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            errorContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        )
    )
}