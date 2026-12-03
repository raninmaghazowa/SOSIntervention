package isimm.ing1x.sosintervention

import android.content.Context
import android.graphics.Color
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

// adapter mta3 liste l'experts men ArrayAdapter
class ExpertAdapter(context: Context, experts: ArrayList<Expert>) :
    ArrayAdapter<Expert>(context, 0, experts) {

    // nsaviou couleur par defaut mta3 texte bech narj3oulou ki yelzem
    private var couleurParDefaut: Int = Color.BLACK

    // el fonction hedhi tabni ligne wa7da mel liste
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        //ken famaech ligne 7adhra lel isti3mal nasn3ou wa7da jdida men item_expert
        val vue: View
        if (convertView == null) {
            vue = LayoutInflater.from(context).inflate(R.layout.item_expert, parent, false)
            // nsaviou couleur par defaut mel ligne jdida
            couleurParDefaut = vue.findViewById<TextView>(R.id.tvTarif).currentTextColor
        } else {
            vue = convertView
        }

        //njibou l'expert li mawjoud fi position hedhi
        val expert = getItem(position)!!

        // narbtou les vues bel id mta3hom
        val ivIcon = vue.findViewById<ImageView>(R.id.ivIcon)
        val tvNom = vue.findViewById<TextView>(R.id.tvNom)
        val tvSpecialite = vue.findViewById<TextView>(R.id.tvSpecialite)
        val tvTarif = vue.findViewById<TextView>(R.id.tvTarif)
        val vDispo = vue.findViewById<View>(R.id.vDispo)

        //n3abiw les vues b les donnees mta3 l'expert
        ivIcon.setImageResource(expert.iconeResId)
        tvNom.text = expert.nom
        tvSpecialite.text = expert.specialite

        //naffichiw soum blech virgule kenou entier (par exemple: 45 DT/h)
        val tarif = expert.tarifHoraire
        val tarifTexte = if (tarif == tarif.toInt().toDouble()) tarif.toInt().toString() else tarif.toString()
        tvTarif.text = "$tarifTexte DT/h"

        // point mta3 disponibilite: akhdhar ken disponible w a7mar ken mouch disponible
        if (expert.estDisponible) {
            vDispo.setBackgroundResource(R.drawable.dot_green)
        } else {
            vDispo.setBackgroundResource(R.drawable.dot_red)
        }

        // regle speciale: mouch disponible w tarif akbar strictement men 50
        if (!expert.estDisponible && expert.tarifHoraire > 50) {
            // fond gris clair w soum bel a7mar w mchatebinou
            vue.setBackgroundColor(Color.parseColor("#E0E0E0"))
            tvTarif.setTextColor(Color.RED)
            tvTarif.paintFlags = tvTarif.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            //fel 7alet lokhrin narj3ou style par defaut (mohim barcha 3la 5ater recyclage mta3 les lignes)
            vue.setBackgroundColor(Color.TRANSPARENT)
            tvTarif.setTextColor(couleurParDefaut)
            tvTarif.paintFlags = tvTarif.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

        // narj3ou el ligne eli already 7adhra
        return vue
    }

    // mise a jour mta3 liste blech manasn3ouch adapter jdid!!!
    fun mettreAJour(nouvelleListe: List<Expert>) {
        clear()
        addAll(nouvelleListe)
        notifyDataSetChanged()
    }
}