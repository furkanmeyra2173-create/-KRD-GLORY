package com.krdesport.glory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg=Color(0xFF090909); private val Panel=Color(0xFF141416); private val Red=Color(0xFFE31B35)
data class Player(val name:String,val glory:Int,val matches:Int)
class MainActivity:ComponentActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{KrdApp()}}}
@Composable fun KrdApp(){
 var players by remember { mutableStateOf(listOf(Player("KRD Furkan",1240,18),Player("KRD Sefkan",980,14),Player("KRD Shadow",760,11),Player("KRD Viper",540,9))) }
 var show by remember{mutableStateOf(false)}; var name by remember{mutableStateOf("")}; var glory by remember{mutableStateOf("0")}
 val total=players.sumOf{it.glory}
 MaterialTheme(colorScheme=darkColorScheme(primary=Red,background=Bg,surface=Panel)){
  Surface(Modifier.fillMaxSize(),color=Bg){Column(Modifier.fillMaxSize().padding(20.dp)){
   Text("KRD GLORY",color=Color.White,fontSize=22.sp,fontWeight=FontWeight.Black,letterSpacing=3.sp)
   Text("ESPORT COMMAND  /  DEMO",color=Color.Gray,fontSize=10.sp,letterSpacing=2.sp)
   Spacer(Modifier.height(24.dp))
   Card(colors=CardDefaults.cardColors(containerColor=Color(0xFF1D1013)),shape=RoundedCornerShape(14.dp)){Column(Modifier.fillMaxWidth().padding(22.dp)){Text("KRD ESPORT",color=Red,fontSize=11.sp,letterSpacing=3.sp);Spacer(Modifier.height(12.dp));Text("Disiplin. Performans. Zafer için hazır.",fontSize=25.sp,fontWeight=FontWeight.Bold,color=Color.White);Text("Oyuncu ve Glory takibini yönet.",color=Color.LightGray,fontSize=12.sp)}}
   Spacer(Modifier.height(16.dp)); Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){Metric("TOPLAM GLORY",total.toString(),Modifier.weight(1f));Metric("OYUNCULAR",players.size.toString(),Modifier.weight(1f))}
   Spacer(Modifier.height(20.dp));Row(verticalAlignment=Alignment.CenterVertically){Text("OYUNCU PERFORMANSI",fontWeight=FontWeight.Bold,modifier=Modifier.weight(1f));Button(onClick={show=!show},colors=ButtonDefaults.buttonColors(containerColor=Red)){Text("Oyuncu ekle")}}
   if(show){OutlinedTextField(name,{name=it},label={Text("Oyuncu adı")},singleLine=true);OutlinedTextField(glory,{glory=it},label={Text("Glory")},singleLine=true);Button(onClick={if(name.isNotBlank()){players=players+Player(name,glory.toIntOrNull()?.coerceAtLeast(0)?:0,0);name="";glory="0";show=false}}){Text("Kaydet")}}
   Spacer(Modifier.height(8.dp));LazyColumn {items(players.sortedByDescending{it.glory}){p->Card(Modifier.fillMaxWidth().padding(vertical=5.dp),colors=CardDefaults.cardColors(containerColor=Panel)){Row(Modifier.padding(15.dp),verticalAlignment=Alignment.CenterVertically){Column(Modifier.weight(1f)){Text(p.name,color=Color.White,fontWeight=FontWeight.SemiBold);Text("${p.matches} maç kaydı",color=Color.Gray,fontSize=10.sp)};Text(p.glory.toString(),color=Red,fontWeight=FontWeight.Bold,fontSize=18.sp)}}}}
   Spacer(Modifier.height(10.dp));Text("Bilgi: Demo kayıtlarıdır; oyun sunucusundan veri alınmaz.",color=Color.Gray,fontSize=10.sp)
  }}
 }
}
@Composable fun Metric(label:String,value:String,modifier:Modifier){Card(modifier,colors=CardDefaults.cardColors(containerColor=Panel)){Column(Modifier.padding(14.dp)){Text(label,color=Color.Gray,fontSize=9.sp);Text(value,color=Color.White,fontSize=23.sp,fontWeight=FontWeight.Bold)}}}