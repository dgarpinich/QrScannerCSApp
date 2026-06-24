package com.garpinich.qrscannercsapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.garpinich.qrscannercsapp.data.model.ScanResult
import androidx.compose.material3.Icon
import org.jetbrains.compose.resources.painterResource
import qrscannercsapp.shared.generated.resources.Res
import qrscannercsapp.shared.generated.resources.ic_delete

@Composable
fun ScanResultCard(
    result: ScanResult,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = result.rawValue,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = result.type.name,
                style = MaterialTheme.typography.labelSmall
            )
        }
        IconButton(onClick = onDelete) {
            Icon(
                painter = painterResource(Res.drawable.ic_delete),
                contentDescription = "Delete"
            )
        }
    }
}