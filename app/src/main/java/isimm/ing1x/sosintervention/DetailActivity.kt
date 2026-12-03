package isimm.ing1x.sosintervention

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // el 7ajet el mab3othin mn MainActivity
        val nom = intent.getStringExtra("RM_EXPERT_NOM") ?: ""
        val specialite = intent.getStringExtra("RM_EXPERT_SPECIALITE") ?: ""
        val tarif = intent.getDoubleExtra("RM_EXPERT_TARIF", 0.0)
        val telephone = intent.getStringExtra("RM_EXPERT_TELEPHONE") ?: ""
        val email = intent.getStringExtra("RM_EXPERT_EMAIL") ?: ""
        val latitude = intent.getDoubleExtra("RM_EXPERT_LATITUDE", 0.0)
        val longitude = intent.getDoubleExtra("RM_EXPERT_LONGITUDE", 0.0)
        val disponible = intent.getBooleanExtra("RM_EXPERT_DISPONIBLE", false)
        val icone = intent.getIntExtra("RM_EXPERT_ICONE", R.drawable.ic_key)
        val position = intent.getIntExtra("RM_EXPERT_POSITION", 1)
        val total = intent.getIntExtra("RM_EXPERT_TOTAL", 1)

       // norbtouhom bl id
        val tvRang = findViewById<TextView>(R.id.tvRang)
        val ivIcone = findViewById<ImageView>(R.id.ivIconeDetail)
        val tvNom = findViewById<TextView>(R.id.tvNomDetail)
        val tvSpecialite = findViewById<TextView>(R.id.tvSpecialiteDetail)
        val tvTarif = findViewById<TextView>(R.id.tvTarifDetail)
        val tvDispo = findViewById<TextView>(R.id.tvDisponibiliteDetail)
        val tvTelephone = findViewById<TextView>(R.id.tvTelephoneDetail)
        val tvEmail = findViewById<TextView>(R.id.tvEmailDetail)
        val btnAppeler = findViewById<Button>(R.id.btnAppeler)
        val btnLocaliser = findViewById<Button>(R.id.btnLocaliser)
        val btnDevis = findViewById<Button>(R.id.btnDevis)

        // el affichage 3al ecran
        tvRang.text = "Intervenant n°$position sur $total"
        ivIcone.setImageResource(icone)
        tvNom.text = nom
        tvSpecialite.text = specialite
        val tarifTexte = if (tarif == tarif.toInt().toDouble()) tarif.toInt().toString() else tarif.toString()
        tvTarif.text = "Tarif horaire : $tarifTexte DT/h"
        tvTelephone.text = "Téléphone : $telephone"
        tvEmail.text = "Email : $email"

        // affichage mt3 el disponibilité a7mer wala a5ther
        if (disponible) {
            tvDispo.text = "Disponible"
            tvDispo.setTextColor(Color.parseColor("#2E7D32"))
        } else {
            tvDispo.text = "Indisponible"
            tvDispo.setTextColor(Color.RED)
        }

        // button mt3 appel : Intent bech t7l el app mt3 appel w ybda already maktoub fiha el numero
        btnAppeler.setOnClickListener {
            val appel = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$telephone"))
            lancerIntent(appel, "Impossible de passer un appel : aucune application disponible")
        }

        // 8 - button mt3 localisation: Intent ضt7lk el app mt3 maps w todherlk blast el expert
        btnLocaliser.setOnClickListener {
            val uriCarte = Uri.parse("geo:$latitude,$longitude?q=$latitude,$longitude(${Uri.encode(nom)})")
            val carte = Intent(Intent.ACTION_VIEW, uriCarte)
            lancerIntent(carte, "Impossible d'ouvrir la carte : aucune application de cartographie disponible")
        }

        // button mt3 devis : Intent y7elk el app mt3 email bech tb3athlo email toul
        btnDevis.setOnClickListener {
            val sujet = "Demande de devis - $specialite"
            // el email youfa b esmk w la9abk
            val corps = "Bonjour $nom,\n\n" +
                    "Je souhaite obtenir un devis pour une intervention en tant que $specialite.\n\n" +
                    "Cordialement,\n" +
                    "Ranin Maghazowa"

            val mail = Intent(Intent.ACTION_SENDTO)
            mail.data = Uri.parse("mailto:")
            mail.putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            mail.putExtra(Intent.EXTRA_SUBJECT, sujet)
            mail.putExtra(Intent.EXTRA_TEXT, corps)
            lancerIntent(mail, "Impossible d'envoyer un email : aucune application de messagerie disponible")
        }
    }

    // bech tvirifi eli fama el app eli bech tt7al kima app mt3 email wla maps
    private fun lancerIntent(action: Intent, messageErreur: String) {
        if (action.resolveActivity(packageManager) != null) {
            startActivity(action)
        } else {
            // ken mafamch app yetla3lk el message hetha
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show()
        }
    }
}