package isimm.ing1x.sosintervention

// 1 - class el expert: el worker w mateb3o
data class Expert(
    val nom: String,            // 2 - esmo
    val specialite: String,     // 3 - specialité kima plombier
    val tarifHoraire: Double,   // 4 - 9adeh yo5les fi se3a
    val telephone: String,      // 5 - noumrouh
    val email: String,          // 6 - email
    val latitude: Double,       // 7 - el axe bl3ordh (blasto)
    val longitude: Double,      // 8 - el axe bl toul
    val estDisponible: Boolean, // 9 - metfadhi wle?
    val iconeResId: Int         // 10 -  drawable icon
)