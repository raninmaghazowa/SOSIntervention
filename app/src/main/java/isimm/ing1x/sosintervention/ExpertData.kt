package isimm.ing1x.sosintervention


object ExpertData {

    // fonction traja3 list fih 12 expert
    fun getExperts(): ArrayList<Expert> {
        val liste = ArrayList<Expert>()

        liste.add(Expert("Ahmed Ben Salah", "Plombier", 45.0, "+21620111222", "ahmed.bensalah@sos.tn", 35.7643, 10.8113, true, R.drawable.ic_plumbing))
        liste.add(Expert("Karim Trabelsi", "Serrurier", 60.0, "+21620222333", "karim.trabelsi@sos.tn", 35.7780, 10.8260, false, R.drawable.ic_key))
        liste.add(Expert("Sami Gharbi", "Réparateur machine à café", 35.0, "+21620333444", "sami.gharbi@sos.tn", 35.7600, 10.8000, true, R.drawable.ic_coffee))
        liste.add(Expert("Mohamed Jlassi", "Électricien", 55.0, "+21620444555", "mohamed.jlassi@sos.tn", 35.7700, 10.8300, true, R.drawable.ic_electric))
        liste.add(Expert("Walid Mejri", "Réparateur Telecom", 70.0, "+21620555666", "walid.mejri@sos.tn", 35.7500, 10.8200, false, R.drawable.ic_router))
        liste.add(Expert("Nabil Hammami", "Climatisation", 50.0, "+21620666777", "nabil.hammami@sos.tn", 35.7550, 10.8150, false, R.drawable.ic_ac))
        liste.add(Expert("Hichem Bouzid", "Plombier", 80.0, "+21620777888", "hichem.bouzid@sos.tn", 35.7720, 10.8050, false, R.drawable.ic_plumbing))
        liste.add(Expert("Rania Chaabane", "Serrurier", 40.0, "+21620888999", "rania.chaabane@sos.tn", 35.7650, 10.8250, true, R.drawable.ic_key))
        liste.add(Expert("Fares Ayari", "Électricien", 30.0, "+21620999000", "fares.ayari@sos.tn", 35.7580, 10.8100, false, R.drawable.ic_electric))
        liste.add(Expert("Slim Dridi", "Réparateur machine à café", 65.0, "+21621111222", "slim.dridi@sos.tn", 35.7690, 10.8180, true, R.drawable.ic_coffee))
        liste.add(Expert("Meriem Khelifi", "Réparateur Telecom", 48.0, "+21621222333", "meriem.khelifi@sos.tn", 35.7620, 10.8220, true, R.drawable.ic_router))
        liste.add(Expert("Anis Rezgui", "Climatisation", 90.0, "+21621333444", "anis.rezgui@sos.tn", 35.7740, 10.8080, false, R.drawable.ic_ac))

        return liste
    }
}