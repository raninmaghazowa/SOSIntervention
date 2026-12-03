package isimm.ing1x.sosintervention

import android.os.Bundle
import android.content.Intent
import android.widget.CheckBox
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// écran pricipale : eli olista mt3 les experts
class MainActivity : AppCompatActivity() {


    private lateinit var tousLesExperts: ArrayList<Expert>

    private lateinit var adapter: ExpertAdapter

    private lateinit var listView: ListView
    private lateinit var cbDisponibles: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //  pour éviter que le contenu yt5aba t7t el barre d'état eli fi l'écran lfou9
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        // rabt les éléments bl id mt3hom

        listView = findViewById(R.id.listViewExperts)
        cbDisponibles = findViewById(R.id.cbDisponibles)

        // télécharger 12 experts fi mémoire

        tousLesExperts = ExpertData.getExperts()
        adapter = ExpertAdapter(this, ArrayList(tousLesExperts))
        listView.adapter = adapter
        cbDisponibles.setOnCheckedChangeListener { _, estCoche ->
            val liste = if (estCoche) {
                tousLesExperts.filter { it.estDisponible }
            } else {
                tousLesExperts
            }
            adapter.mettreAJour(liste)
        }
        // ki tenzel tt7alk  DetailActivity (Intent )
        listView.setOnItemClickListener { _, _, position, _ ->
            // el expert el mewjoud fi position hethi mn lista twa
            val expert = adapter.getItem(position)!!

            //  Intent
            val intent = Intent(this@MainActivity, DetailActivity::class.java)

            // enjoyer les infos mt3 el expert
            intent.putExtra("RM_EXPERT_NOM", expert.nom)
            intent.putExtra("RM_EXPERT_SPECIALITE", expert.specialite)
            intent.putExtra("RM_EXPERT_TARIF", expert.tarifHoraire)
            intent.putExtra("RM_EXPERT_TELEPHONE", expert.telephone)
            intent.putExtra("RM_EXPERT_EMAIL", expert.email)
            intent.putExtra("RM_EXPERT_LATITUDE", expert.latitude)
            intent.putExtra("RM_EXPERT_LONGITUDE", expert.longitude)
            intent.putExtra("RM_EXPERT_DISPONIBLE", expert.estDisponible)
            intent.putExtra("RM_EXPERT_ICONE", expert.iconeResId)

            // tartib les experts fi lista
            intent.putExtra("RM_EXPERT_POSITION", position + 1)
            intent.putExtra("RM_EXPERT_TOTAL", adapter.count)

            startActivity(intent)
        }
    }

}