// ... (mantén los mismos imports de antes)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Estado para controlar en qué pantalla estamos
            var pantallaActual by remember { mutableStateOf("login") }

            Surface(modifier = Modifier.fillMaxSize(), color = RosaFondo) {
                when (pantallaActual) {
                    "login" -> LoginScreen(onLoginSuccess = { pantallaActual = "dashboard" })
                    "dashboard" -> DashboardScreen(
                        onVerServicios = { pantallaActual = "servicios" },
                        onVerPromos = { pantallaActual = "promos" }, // Nueva acción
                        onLogout = { pantallaActual = "login" }
                    )
                    "servicios" -> PantallaServicios(onVolver = { pantallaActual = "dashboard" })
                    "promos" -> PantallaPromos(onVolver = { pantallaActual = "dashboard" }) // Nueva pantalla
                }
            }
        }
    }
}

// --- ACTUALIZACIÓN DEL DASHBOARD (Colores de botones) ---
@Composable
fun DashboardScreen(onVerServicios: () -> Unit, onVerPromos: () -> Unit, onLogout: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Hola, Robin", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = RosaOscuro)
            IconButton(onClick = onLogout) { Icon(Icons.Default.ExitToApp, contentDescription = null, tint = RosaOscuro) }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = RosaPrincipal),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Tu próxima cita:", color = Color.White, fontSize = 16.sp)
                Text("Corte de Cabello", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text("Hoy - 5:00 PM", color = Color.White.copy(alpha = 0.8f))
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        Text("Accesos Rápidos", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = onVerServicios,
                modifier = Modifier.weight(1f).height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = RosaOscuro) // COLOR ROSA
            ) {
                Text("Servicios")
            }
            Button(
                onClick = onVerPromos,
                modifier = Modifier.weight(1f).height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = RosaOscuro) // COLOR ROSA
            ) {
                Text("Promos")
            }
        }
    }
}

// --- NUEVA PANTALLA DE PROMOS ---
@Composable
fun PantallaPromos(onVolver: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        IconButton(onClick = onVolver) { Icon(Icons.Default.ArrowBack, contentDescription = null) }
        Text("Promociones Locas 🎀", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = RosaOscuro)

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)) // Amarillo suave
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("2x1 en Manicura", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text("Válido solo los días martes")
            }
        }
    }
}