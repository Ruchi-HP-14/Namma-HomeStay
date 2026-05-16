package com.example.nammahomestay

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            LoginScreen()
        }
    }
}

data class HomeStay(

    val homeName: String = "",
    val village: String = "",
    val menu: String = "",
    val attractions: String = "",
    val price: String = "",
    val contact: String = ""
)

@Composable
fun LoginScreen() {

    var username by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("Guest") }
    var screen by remember { mutableStateOf("login") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF1B5E20),
                        Color(0xFF81C784)
                    )
                )
            )
    ) {

        Card(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth()
                .align(Alignment.Center),

            shape = RoundedCornerShape(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    "🌿 Namma-HomeStay",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "Experience Rural Karnataka",
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = username,
                    onValueChange = {
                        username = it
                    },
                    label = {
                        Text("Username")
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row {

                    Button(
                        onClick = {
                            role = "Guest"
                        }
                    ) {
                        Text("Guest")
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Button(
                        onClick = {
                            role = "Host"
                        }
                    ) {
                        Text("Host")
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {

                        screen =
                            if (role == "Guest")
                                "guest"
                            else
                                "host"
                    }
                ) {

                    Text("Login")
                }
            }
        }
    }

    when(screen) {

        "guest" -> GuestScreen()

        "host" -> HostScreen()
    }
}

@Composable
fun GuestScreen() {

    val homestays = listOf(

        HomeStay(
            "Green Valley Stay",
            "Chikmagalur",
            "Akki Rotti & Chicken Curry",
            "Waterfalls & Trekking",
            "1500",
            "9876543210"
        ),

        HomeStay(
            "River Side Home",
            "Coorg",
            "Fish Fry & Neer Dosa",
            "River Boating",
            "2000",
            "9876543211"
        )
    )

    LazyColumn(
        modifier = Modifier.padding(10.dp)
    ) {

        items(homestays) { home ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF1F8E9)
                )
            ) {

                Column(
                    modifier = Modifier.padding(15.dp)
                ) {

                    Text(
                        home.homeName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("📍 ${home.village}")

                    Text("🍲 Daily Menu: ${home.menu}")

                    Text("🌿 Attractions: ${home.attractions}")

                    Text("💰 ₹${home.price}")

                    Text("📞 ${home.contact}")

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        "🤖 AI Recommendation: Best for eco-tourism lovers",
                        color = Color(0xFF2E7D32)
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Row {

                        Button(onClick = {}) {
                            Text("Book")
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Button(onClick = {}) {
                            Text("Inquiry")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HostScreen() {

    val db = FirebaseFirestore.getInstance()

    var homeName by remember { mutableStateOf("") }
    var village by remember { mutableStateOf("") }
    var menu by remember { mutableStateOf("") }
    var attractions by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            "🏡 My Home Profile",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = homeName,
            onValueChange = {
                homeName = it
            },
            label = {
                Text("HomeStay Name")
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = village,
            onValueChange = {
                village = it
            },
            label = {
                Text("Village")
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = menu,
            onValueChange = {
                menu = it
            },
            label = {
                Text("Daily Menu")
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = attractions,
            onValueChange = {
                attractions = it
            },
            label = {
                Text("Nearby Attractions")
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = price,
            onValueChange = {
                price = it
            },
            label = {
                Text("Price")
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = contact,
            onValueChange = {
                contact = it
            },
            label = {
                Text("Contact Number")
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                val home = hashMapOf(

                    "homeName" to homeName,
                    "village" to village,
                    "menu" to menu,
                    "attractions" to attractions,
                    "price" to price,
                    "contact" to contact
                )

                db.collection("homestays")
                    .add(home)
                    .addOnSuccessListener {

                        Toast.makeText(
                            null,
                            "HomeStay Added",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            }
        ) {

            Text("Add HomeStay")
        }
    }
}