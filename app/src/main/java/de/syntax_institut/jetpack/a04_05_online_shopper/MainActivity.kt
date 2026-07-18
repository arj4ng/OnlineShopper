package de.syntax_institut.jetpack.a04_05_online_shopper

// app/src/main/java/de/syntax_institut/jetpack/a04_05_online_shopper/MainActivity.kt
// MainActivity
//
// Created by Arjang Khademi on 18.07.2026
/*
  ╔════════════════════════════════════════════════════════╗
  ║  █████╗ ██████╗      ██╗ ██╗  ██╗ ███╗   ██╗  ██████╗  ║
  ║ ██╔══██╗██╔══██╗     ██║ ██║  ██║ ████╗  ██║ ██╔════╝  ║
  ║ ███████║██████╔╝     ██║ ███████║ ██╔██╗ ██║ ██║  ███╗ ║
  ║ ██╔══██║██╔══██╗██   ██║ ╚════██║ ██║╚██╗██║ ██║   ██║ ║
  ║ ██║  ██║██║  ██║╚█████╔╝      ██║ ██║ ╚████║ ╚██████╔╝ ║
  ║ ╚═╝  ╚═╝╚═╝  ╚═╝ ╚════╝       ╚═╝ ╚═╝  ╚═══╝  ╚═════╝  ║
  ╚═════════════════════════════════════════ [ DEV TAG ] ══╝
*/

// TODO: ╔══ [ OnlineShopper ] ══╗
// TODO: ║     MainActivity.kt   ║
// TODO: ╚═══════════════════════╝

import android.os.Bundle
import android.graphics.Color as AndroidColor
import androidx.activity.SystemBarStyle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.SubcomposeAsyncImage
import de.syntax_institut.jetpack.a04_05_online_shopper.data.model.Product
import de.syntax_institut.jetpack.a04_05_online_shopper.ui.ShopViewModel
import de.syntax_institut.jetpack.a04_05_online_shopper.ui.theme.AppTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                AndroidColor.TRANSPARENT,
                AndroidColor.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
                AndroidColor.TRANSPARENT,
                AndroidColor.TRANSPARENT
            )
        )
        setContent {
            AppTheme {
                ShopScreen()
            }
        }
    }
}

@Composable
fun ShopScreen(shopViewModel: ShopViewModel = viewModel()) {
    val products = shopViewModel.products
    val isLoading = shopViewModel.isLoading
    val errorMessage = shopViewModel.errorMessage
    val limitInput = shopViewModel.limitInput
    val selectedCategoryName = shopViewModel.selectedCategoryName
    val catImageUrl = shopViewModel.catImageUrl

    // TODO: ┏━ TASK #2.2 | #640
    // TODO: ┗━ UI und ViewModel erstellen

    // Hier zeigt UI Artikel aus API
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF8FF))
            .padding(top = 48.dp)
    ) {
        FilterRow(
            selectedCategoryName = selectedCategoryName,
            limitInput = limitInput,
            onCategoryClick = shopViewModel::updateCategory,
            onLimitChange = shopViewModel::updateLimit
        )

        Box(
            modifier = Modifier.weight(1f)
        ) {
            when {
                isLoading -> {
                    LoadingView()
                }

                else -> {
                    ProductList(
                        products = products,
                        catImageUrl = catImageUrl
                    )
                }
            }

            if (errorMessage != null) {
                ErrorDialog(
                    message = errorMessage,
                    onConfirm = shopViewModel::dismissError
                )
            }
        }
    }
}

@Composable
fun CatImageCard(catImageUrl: String) {
    // TODO: ┏━ TASK #4.5 | #651
    // TODO: ┗━ Cat API mit API Key

    // Hier zeigt UI Katzenbild
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 0.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE5E7F0)
        )
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Katzenbonus",
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF003A70),
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            SubcomposeAsyncImage(
                model = catImageUrl,
                contentDescription = "Katzenbild",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White),
                contentScale = ContentScale.Crop,
                loading = {
                    ImageLoadingView()
                },
                error = {
                    Image(
                        painter = painterResource(R.drawable.ic_image_error),
                        contentDescription = "Katzenbild konnte nicht geladen werden",
                        modifier = Modifier.fillMaxSize()
                    )
                }
            )
        }
    }
}

@Composable
fun FilterRow(
    selectedCategoryName: String,
    limitInput: String,
    onCategoryClick: (String) -> Unit,
    onLimitChange: (String) -> Unit
) {
    // TODO: ┏━ TASK #4.4 | #650
    // TODO: ┗━ UI updaten: Kategorie auswählen

    // Hier zeigt UI Filter oben
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CategoryDropDown(
            selectedCategoryName = selectedCategoryName,
            onCategoryClick = onCategoryClick
        )

        LimitInputField(
            limitInput = limitInput,
            onLimitChange = onLimitChange,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun CategoryDropDown(
    selectedCategoryName: String,
    onCategoryClick: (String) -> Unit
) {
    val categories = listOf(
        "Herrenmode",
        "Frauenmode",
        "Schmuck",
        "Elektronische Geräte",
        "Alles"
    )
    val isMenuOpen = remember { mutableStateOf(false) }

    // Hier öffnet User Kategorie Auswahl
    Box {
        Button(
            onClick = {
                isMenuOpen.value = true
            },
            modifier = Modifier
                .width(150.dp)
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF314A82),
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(28.dp)
        ) {
            Text(
                text = selectedCategoryName,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 15.sp,
                maxLines = 2,
                textAlign = TextAlign.Center
            )
        }

        DropdownMenu(
            expanded = isMenuOpen.value,
            onDismissRequest = {
                isMenuOpen.value = false
            }
        ) {
            categories.forEach { categoryName ->
                DropdownMenuItem(
                    text = {
                        Text(text = categoryName)
                    },
                    onClick = {
                        isMenuOpen.value = false
                        onCategoryClick(categoryName)
                    }
                )
            }
        }
    }
}

@Composable
fun LimitInputField(
    limitInput: String,
    onLimitChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // TODO: ┏━ TASK #4.2 | #648
    // TODO: ┗━ UI Updaten: Limit festlegen

    // Hier gibt User Artikel Limit ein
    OutlinedTextField(
        value = limitInput,
        onValueChange = onLimitChange,
        modifier = modifier,
        label = {
            Text(text = "Gib ein Limit ein")
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number
        )
    )
}

@Composable
fun ProductList(
    products: List<Product>,
    catImageUrl: String
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(28.dp),
        contentPadding = PaddingValues(
            start = 20.dp,
            top = 8.dp,
            end = 20.dp,
            bottom = 24.dp
        )
    ) {
        if (catImageUrl.isNotBlank()) {
            item {
                CatImageCard(catImageUrl = catImageUrl)
            }
        }

        items(products) { product ->
            ProductCard(product = product)
        }
    }
}

@Composable
fun ProductCard(product: Product) {
    val priceText = String.format(Locale.US, "%.2f€", product.price)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE5E7F0)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = product.title,
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF003A70),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 29.sp,
                textAlign = TextAlign.Center
            )

            // TODO: ┏━ TASK #3.1 | #643
            // TODO: ┗━ Bilder mit Async Image laden

            // TODO: ┏━ TASK #3.2 | #644
            // TODO: ┗━ Placeholder und Error Images implementieren

            // TODO: ┏━ TASK #3.4 | #646
            // TODO: ┗━ Ladeanimation hinzufügen

            // Hier lädt Bild mit Animation
            SubcomposeAsyncImage(
                model = product.image,
                contentDescription = product.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(Color.White),
                contentScale = ContentScale.Fit,
                loading = {
                    ImageLoadingView()
                },
                error = {
                    Image(
                        painter = painterResource(R.drawable.ic_image_error),
                        contentDescription = "Bild konnte nicht geladen werden",
                        modifier = Modifier.fillMaxSize()
                    )
                }
            )

            Text(
                text = "Preis: $priceText",
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF003A70),
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun LoadingView() {
    // TODO: ┏━ TASK #3.4 | #646
    // TODO: ┗━ Ladeanimation hinzufügen

    // Hier zeigt App Ladeanimation
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = Color(0xFF003A70)
        )
    }
}

@Composable
fun ImageLoadingView() {
    // Hier zeigt Bild Ladeanimation
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = Color(0xFF003A70)
        )
    }
}

@Composable
fun MessageText(message: String) {
    Text(
        text = message,
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        color = MaterialTheme.colorScheme.primary,
        textAlign = TextAlign.Center
    )
}

@Composable
fun ErrorDialog(
    message: String,
    onConfirm: () -> Unit
) {
    // TODO: ┏━ TASK #2.4 | #642
    // TODO: ┗━ Fehlerbehandlung einrichten

    // Hier informiert Dialog über Fehler
    AlertDialog(
        onDismissRequest = onConfirm,
        title = {
            Text(text = "Fehler")
        },
        text = {
            Text(text = message)
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF314A82)
                )
            ) {
                Text(text = "OK")
            }
        },
        containerColor = Color(0xFFE5E7F0),
        shape = RoundedCornerShape(28.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun ProductCardPreview() {
    AppTheme {
        ProductCard(
            product = Product(
                id = 1,
                title = "Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops",
                price = 109.95,
                image = ""
            )
        )
    }
}
