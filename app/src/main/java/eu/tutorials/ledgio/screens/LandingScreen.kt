package eu.tutorials.ledgio.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import eu.tutorials.ledgio.R

@Composable
fun LandingScreen(username: String, profilePicRes: Int, navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF191919))
            .padding(16.dp)
    ) {
        // Welcome Back + Profile
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text("Welcome back", color = Color.White, fontSize = 24.sp)
                Text(username, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 26.sp)
            }
            Image(
                painter = painterResource(profilePicRes),
                contentDescription = "Profile Pic",
                modifier = Modifier
                    .size(44.dp)
                    .background(Color.Gray, shape = CircleShape)
            )
        }
        Spacer(modifier = Modifier.height(22.dp))
        // Scan Bill Button
        Button(
            shape = RoundedCornerShape(32.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF22426B)),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            onClick = { navController.navigate("scan_cart") }
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.ic_scan), // use your scan icon
                    contentDescription = "Scan Icon",
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(14.dp))
                Text("SCAN BILL", fontWeight = FontWeight.Bold, fontSize = 21.sp, color = Color.White)
            }
        }
        Spacer(Modifier.height(18.dp))
        // Inventory Button
        Button(
            shape = RoundedCornerShape(32.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF22426B)),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            onClick = { navController.navigate("inventory") }
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.ic_inventory), // use your inventory icon
                    contentDescription = "Inventory Icon",
                    modifier = Modifier.size(26.dp)
                )
                Spacer(Modifier.width(14.dp))
                Text("INVENTORY", fontWeight = FontWeight.Bold, fontSize = 21.sp, color = Color.White)
            }
        }
        Spacer(Modifier.height(22.dp))
        // Row of Icon Buttons
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            LandingIconButton(R.drawable.ic_accounts, "Accounts")
            LandingIconButton(R.drawable.ic_request, "Request")
            LandingIconButton(R.drawable.ic_khata, "Khata")
            LandingIconButton(R.drawable.ic_swap, "Swap")
            LandingIconButton(R.drawable.ic_more, "More")
        }
        Spacer(Modifier.height(18.dp))
        // Search Bar
        Row(
            Modifier
                .fillMaxWidth()
                .height(44.dp)
                .background(Color(0xFF232323), RoundedCornerShape(12.dp)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(10.dp))
            Icon(painterResource(R.drawable.ic_search), null, tint = Color.White)
            Spacer(Modifier.width(8.dp))
            Text("Search here", color = Color(0xFF828282), fontSize = 15.sp)
            Spacer(Modifier.weight(1f))
            Icon(
                painter = painterResource(R.drawable.ic_sort),
                null,
                tint = Color.White,
                modifier = Modifier.size(22.dp).padding(end = 10.dp)
            )
        }
        Spacer(Modifier.height(12.dp))
        // SALES Header
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("SALES", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("Sort by Latest", color = Color(0xFF828282), fontSize = 15.sp)
        }
        Spacer(Modifier.height(8.dp))
        // Sales List
        Column {
            LandingSalesItem("Fauget Cafe", "May 4th, 2024", "Payment", "Success", true)
            LandingSalesItem("Larana, Inc.", "May 3rd, 2024", "Payment", "Success", true)
            LandingSalesItem("Claudia Alves", "May 2nd, 2024", "Transfer", "Khata", false)
            LandingSalesItem("Borcelle Cafe", "May 1st, 2024", "Payment", "Success", true)
            LandingSalesItem("Avery Clinic", "May 1st, 2024", "Transfer", "Success", true)
        }
        Spacer(Modifier.weight(1f))
        // Bottom Navigation Bar
        Row(
            Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(Color(0xFF22426B), RoundedCornerShape(30.dp)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            BottomNavItem(R.drawable.ic_dashboard, "Dashboard", Color.White)
            BottomNavItem(R.drawable.ic_bar, "", Color.White)
            BottomNavItem(R.drawable.ic_sales, "", Color.White)
            BottomNavItem(R.drawable.ic_profile, "", Color.White)
        }
    }
}

// Icon Button
@Composable
fun LandingIconButton(icon: Int, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(54.dp)) {
        Icon(painterResource(icon), label, tint = Color.White, modifier = Modifier.size(32.dp))
        Spacer(Modifier.height(4.dp))
        Text(label, color = Color.White, fontSize = 12.sp)
    }
}

// Sales Item
@Composable
fun LandingSalesItem(name: String, date: String, type: String, status: String, isSuccess: Boolean) {
    Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(R.drawable.ic_store), // use your icon
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(32.dp)
        )
        Column(Modifier.padding(start = 10.dp)) {
            Text(name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
            Text(date, color = Color(0xFF828282), fontSize = 13.sp)
        }
        Spacer(Modifier.weight(1f))
        Text(type, color = Color.White, fontSize = 14.sp)
        Spacer(Modifier.width(10.dp))
        Text(
            status,
            color = if (isSuccess) Color(0xFF57ED81) else Color(0xFFE24444),
            fontSize = 13.sp, fontWeight = FontWeight.Bold
        )
    }
}

// Bottom Nav Item
@Composable
fun BottomNavItem(icon: Int, label: String, tint: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(painterResource(icon), label, tint = tint, modifier = Modifier.size(26.dp))
        if (label.isNotEmpty()) {
            Spacer(Modifier.width(6.dp))
            Text(label, color = tint, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}