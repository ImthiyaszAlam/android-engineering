package com.imthiyas.githubexplorer.composable

import android.widget.Space
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.imthiyas.githubexplorer.data.RepoDto

@Composable
fun RepoCard(
    repo: RepoDto,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp)
            .border(1.dp, color = Color.Red, shape = RoundedCornerShape(5.dp))
    ) {

        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {

            Text(text = repo.full_name)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = repo.description ?: "")
            Spacer(modifier = Modifier.height(4.dp))

            Row() {
                Text(text = repo.default_branch, modifier = Modifier.weight(1f))
                Text(text = repo.created_at, modifier = Modifier.weight(1f))
            }


        }

    }
}