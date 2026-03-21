package com.pjasoft.libraryapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.pjasoft.libraryapp.models.books
import com.pjasoft.libraryapp.ui.theme.LibraryAppTheme

private val OliveGreen = Color(0xFF6B7C5A)  // Fondo verde del hero
private val CreamWhite = Color(0xFFF5F0E8)  // Texto claro sobre verde
private val ScreenBg   = Color(0xFFF5F0E8)  // Fondo general de la pantalla (crema)

@Composable
fun BookDetailScreen(
    innerPadding: PaddingValues,
    bookId: Int
) {
    // Buscamos el libro por ID en la lista de libros
    val book = books.firstOrNull { b -> b.id == bookId }

    // Contenedor principal con fondo crema y scroll vertical
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBg)       // 👈 Fondo crema que se mantiene
            .padding(innerPadding)
            .verticalScroll(rememberScrollState())
    ) {
        if (book != null) {

            // ══════════════════════════════════════════
            // SECCIÓN HERO: fondo verde con portada
            // ══════════════════════════════════════════
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = OliveGreen,
                        shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                    )
                    .padding(bottom = 32.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 48.dp)
                ) {


                    Card(
                        shape = RoundedCornerShape(8.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 16.dp),
                        modifier = Modifier
                            .width(140.dp)
                            .height(200.dp)
                    ) {
                        AsyncImage(
                            model = book.image,
                            contentDescription = "Portada de ${book.title}",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // ── Título del libro ──
                    Text(
                        text = book.title,
                        color = CreamWhite,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 24.dp)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // ── Autor del libro ──
                    Text(
                        text = book.author,
                        color = CreamWhite.copy(alpha = 0.85f),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
            // ══ FIN SECCIÓN HERO ══════════════════════

            // El fondo crema (ScreenBg) continúa aquí hacia abajo
            // Puedes agregar más contenido en esta zona

        } else {
            // ── Estado vacío: libro no encontrado ──
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(text = "Libro no encontrado")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BookDetailScreenPreview() {
    LibraryAppTheme {
        BookDetailScreen(
            innerPadding = PaddingValues(0.dp),
            bookId = 2
        )
    }
}