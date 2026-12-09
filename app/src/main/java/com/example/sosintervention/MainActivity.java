package com.example.sosintervention;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ListView;
import java.util.ArrayList;

// النشاط الرئيسي الذي يعرض دليل الخبراء 1
public class MainActivity extends Activity {
    private ArrayList<Expert> tousLesExperts;
    private ExpertAdapter adapter;
    private CheckBox filtreDisponibles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط عناصر XML مع Java 2
        filtreDisponibles = findViewById(R.id.checkDisponibles);
        ListView liste = findViewById(R.id.listExperts);

        // تحميل الخبراء ثم إنشاء Adapter مرة واحدة 3
        chargerExperts();
        adapter = new ExpertAdapter(this, tousLesExperts);
        liste.setAdapter(adapter);

        // عند تغيير CheckBox يتم تحديث نفس Adapter 4
        filtreDisponibles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appliquerFiltre();
            }
        });

        // فتح صفحة التفاصيل عند الضغط على خبير 5
        liste.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(android.widget.AdapterView<?> parent, View view, int position, long id) {
                Expert expert = adapter.getItem(position);
                if (expert != null) {
                    ouvrirDetails(expert, position + 1, adapter.getCount());
                }
            }
        });
    }

    // إضافة 12 خبيرا مختلفا إلى ArrayList 6
    private void chargerExperts() {
        tousLesExperts = new ArrayList<Expert>();
        tousLesExperts.add(new Expert("Mohamed Ben Salem", "Plombier", 35, "+21620111222", "mohamed.plomberie@example.com", 36.8065, 10.1815, true, R.drawable.ic_plumber));
        tousLesExperts.add(new Expert("Sami Trabelsi", "Serrurier", 55, "+21622123456", "sami.serrurerie@example.com", 36.8008, 10.1800, false, R.drawable.ic_lock));
        tousLesExperts.add(new Expert("Amine Gharbi", "Électricien", 48, "+21623123456", "amine.electricite@example.com", 36.8180, 10.1650, true, R.drawable.ic_electric));
        tousLesExperts.add(new Expert("Yassine Jaziri", "Réparateur machine à café", 65, "+21650123456", "yassine.cafe@example.com", 36.8500, 10.1900, false, R.drawable.ic_coffee));
        tousLesExperts.add(new Expert("Fares Kammoun", "Technicien télécom", 45, "+21655123456", "fares.telecom@example.com", 36.8300, 10.2100, true, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Hichem Mansour", "Climatisation", 60, "+21698123456", "hichem.clim@example.com", 36.7900, 10.1500, false, R.drawable.ic_ac));
        tousLesExperts.add(new Expert("Walid Ben Amor", "Désinsectisation", 52, "+21627123456", "walid.nuisibles@example.com", 36.8150, 10.1400, true, R.drawable.ic_pest));
        tousLesExperts.add(new Expert("Nour Eddine Saidi", "Peintre", 30, "+21629123456", "nour.peinture@example.com", 36.7700, 10.1900, true, R.drawable.ic_paint));
        tousLesExperts.add(new Expert("Karim Dridi", "Vitrier", 58, "+21694123456", "karim.vitrerie@example.com", 36.8400, 10.1300, false, R.drawable.ic_glass));
        tousLesExperts.add(new Expert("Bilel Ayadi", "Réparation toiture", 75, "+21698111222", "bilel.toiture@example.com", 36.7600, 10.1700, false, R.drawable.ic_roof));
        tousLesExperts.add(new Expert("Sofiene Chatti", "Réparateur électroménager", 42, "+21620123456", "sofiene.reparation@example.com", 36.8050, 10.2200, true, R.drawable.ic_washer));
        tousLesExperts.add(new Expert("Anis Mejri", "Jardinier", 28, "+21653123456", "anis.jardin@example.com", 36.7800, 10.2300, true, R.drawable.ic_garden));
    }

    // تطبيق فلتر الخبراء المتاحين 7
    private void appliquerFiltre() {
        ArrayList<Expert> resultat = new ArrayList<Expert>();
        for (int i = 0; i < tousLesExperts.size(); i++) {
            Expert expert = tousLesExperts.get(i);
            if (!filtreDisponibles.isChecked() || expert.isEstDisponible()) {
                resultat.add(expert);
            }
        }
        adapter.updateData(resultat);
    }

    // إرسال جميع معلومات الخبير إلى النشاط الثاني 8
    private void ouvrirDetails(Expert expert, int rang, int total) {
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra("RBY_EXPERT_NOM", expert.getNom());
        intent.putExtra("RBY_EXPERT_SPECIALITE", expert.getSpecialite());
        intent.putExtra("RBY_EXPERT_TARIF", expert.getTarifHoraire());
        intent.putExtra("RBY_EXPERT_TELEPHONE", expert.getTelephone());
        intent.putExtra("RBY_EXPERT_EMAIL", expert.getEmail());
        intent.putExtra("RBY_EXPERT_LATITUDE", expert.getLatitude());
        intent.putExtra("RBY_EXPERT_LONGITUDE", expert.getLongitude());
        intent.putExtra("RBY_EXPERT_DISPONIBLE", expert.isEstDisponible());
        intent.putExtra("RBY_EXPERT_ICONE", expert.getIconeResId());
        intent.putExtra("RBY_POSITION", rang);
        intent.putExtra("RBY_TOTAL", total);
        startActivity(intent);
    }
}
