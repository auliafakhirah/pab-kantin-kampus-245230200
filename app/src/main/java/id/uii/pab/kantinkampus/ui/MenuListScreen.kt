
package id.uii.pab.kantinkampus.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.uii.pab.kantinkampus.model.Menu
import java.text.NumberFormat
import java.util.Locale

@Composable
fun MenuListScreen(
    menus: List<Menu>,
    isLoading: Boolean,
    onMenuClick: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Daftar Menu",
            style = MaterialTheme.typography.headlineSmall
        )

        if (isLoading) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(menus) { menu ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onMenuClick(menu.id)
                            }
                            .padding(vertical = 12.dp)
                    ) {
                        Text(
                            text = menu.name,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = formatRupiah(menu.price),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    HorizontalDivider()
                }
            }
        }
    }
}

fun formatRupiah(price: Int): String =
    "Rp" + NumberFormat
        .getNumberInstance(Locale.forLanguageTag("id-ID"))
        .format(price)
