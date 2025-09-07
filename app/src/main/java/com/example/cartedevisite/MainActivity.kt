package com.example.cartedevisite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cartedevisite.ui.theme.CarteDeVisiteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CarteDeVisiteTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF073042)
                ) {
                    CarteDeVisiteApp()
                }
            }
        }
    }
}

@Composable
fun CarteDeVisiteApp() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(1f))
        InfosPersonnelles(
            nom = stringResource(R.string.nom),
            titre = stringResource(R.string.profession)
        )
        Spacer(modifier = Modifier.weight(1f))
        Coordonnees()
    }
}

@Composable
fun InfosPersonnelles(nom: String, titre: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.android_logo),
            contentDescription = "Logo Android",
            modifier = Modifier
                .width(300.dp)
                .height(300.dp),
                 contentScale = ContentScale.Fit
        )
        Text(
            text = nom,
            fontSize = 32.sp,
            fontWeight = FontWeight.Light,
            color=Color(0xFF3ddc84),
            modifier = Modifier.padding(top = 16.dp)
        )
        Text(
            text = titre,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color=Color(0xFFF2F2F2)
        )
    }
}

@Composable
fun Coordonnees() {
    Column(
        modifier = Modifier.padding(bottom = 40.dp) // Un peu d'espace en bas
    ) {
        LigneInfo(
            icone = Icons.Rounded.Phone,
            texte = stringResource(R.string.numero_telephone)
        )
        LigneInfo(
            icone = Icons.Rounded.Share,
            texte = stringResource(R.string.lien_portfolio)
        )
        LigneInfo(
            icone = Icons.Rounded.Email,
            texte = stringResource(R.string.mail)
        )
    }
}

@Composable
fun LigneInfo(icone: ImageVector, texte: String) {
    val androidGreen = Color(0xFF3DDC84)
    Row(
        modifier = Modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icone,
            contentDescription = null,
            tint = androidGreen,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = texte,
            color = Color.White,
            fontSize = 16.sp
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CarteDeVisitePreview() {
    CarteDeVisiteTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF073042)
        ) {
            CarteDeVisiteApp()
        }
    }
}