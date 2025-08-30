package com.githubusers.presentation.common

import android.content.Context
import coil3.ColorImage
import coil3.ImageLoader
import coil3.request.crossfade
import com.githubusers.R

fun getCoilImageLoader(context: Context): ImageLoader {
    return ImageLoader.Builder(context)
        .crossfade(true)
        .placeholder(ColorImage(color = R.color.white))
        .build()
}