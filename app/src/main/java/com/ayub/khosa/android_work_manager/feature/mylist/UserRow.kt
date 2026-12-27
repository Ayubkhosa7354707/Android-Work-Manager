package com.ayub.khosa.android_work_manager.feature.mylist


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ayub.khosa.android_work_manager.database.entity.HeroEntity

@Composable
fun UserRow(user: HeroEntity, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = ""+user.id, style = MaterialTheme.typography.titleMedium)
            Text(text = user.name, style = MaterialTheme.typography.titleMedium)
            Text(text = ""+user.slug, style = MaterialTheme.typography.titleMedium)
        }
    }
}