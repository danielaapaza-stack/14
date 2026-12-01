package com.example.lab14

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionParametersOf
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle

// Receiver: la "puerta" por donde Android pide el widget
class ClinicaWidget : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = ClinicaWidgetContent()
}

// Clave del parámetro que se envía como extra del Intent a ClinicaActivity
val SeccionKey = ActionParameters.Key<String>("seccion")

data class Cita(val hora: String, val paciente: String, val motivo: String)

class ClinicaWidgetContent : GlanceAppWidget() {

    // Datos de ejemplo (en el proyecto real vendrían de la API Django)
    private val citasHoy = listOf(
        Cita("09:00", "Ana Quispe", "Limpieza"),
        Cita("11:30", "Luis Condori", "Ortodoncia"),
        Cita("16:00", "María Flores", "Extracción")
    )

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            GlanceTheme {
                Contenido()
            }
        }
    }

    @Composable
    private fun Contenido() {
        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(GlanceTheme.colors.widgetBackground)
                .cornerRadius(16.dp)
                .padding(12.dp)
        ) {
            // Encabezado: nombre de la app + dato resumen
            Text(
                text = "🦷 Clínica Dental",
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = GlanceTheme.colors.primary
                )
            )
            Text(
                text = "Citas de hoy: ${citasHoy.size}",
                style = TextStyle(fontSize = 12.sp, color = GlanceTheme.colors.onSurfaceVariant)
            )

            Spacer(GlanceModifier.height(8.dp))

            // Información a primera vista: agenda del día
            citasHoy.forEach { cita ->
                Row(
                    modifier = GlanceModifier.fillMaxWidth().padding(vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = cita.hora,
                        modifier = GlanceModifier.width(52.dp),
                        style = TextStyle(fontWeight = FontWeight.Bold, color = GlanceTheme.colors.primary)
                    )
                    Text(
                        text = "${cita.paciente} · ${cita.motivo}",
                        style = TextStyle(fontSize = 13.sp, color = GlanceTheme.colors.onSurface),
                        maxLines = 1
                    )
                }
            }

            Spacer(GlanceModifier.defaultWeight())

            // Accesos directos a las funciones principales
            Row(modifier = GlanceModifier.fillMaxWidth()) {
                Button(
                    text = "Pacientes",
                    onClick = actionStartActivity<ClinicaActivity>(
                        actionParametersOf(SeccionKey to "Pacientes")
                    ),
                    modifier = GlanceModifier.defaultWeight()
                )
                Spacer(GlanceModifier.width(8.dp))
                Button(
                    text = "Nueva cita",
                    onClick = actionStartActivity<ClinicaActivity>(
                        actionParametersOf(SeccionKey to "Nueva cita")
                    ),
                    modifier = GlanceModifier.defaultWeight()
                )
            }
        }
    }
}