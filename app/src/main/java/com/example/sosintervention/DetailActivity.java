package com.example.sosintervention;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Color;

// النشاط الثاني لعرض بطاقة الخبير 1
public class DetailActivity extends Activity {
    private String nom;
    private String specialite;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // استقبال المعلومات المرسلة من MainActivity 2
        Intent source = getIntent();
        nom = source.getStringExtra("RBY_EXPERT_NOM");
        specialite = source.getStringExtra("RBY_EXPERT_SPECIALITE");
        double tarif = source.getDoubleExtra("RBY_EXPERT_TARIF", 0);
        telephone = source.getStringExtra("RBY_EXPERT_TELEPHONE");
        email = source.getStringExtra("RBY_EXPERT_EMAIL");
        latitude = source.getDoubleExtra("RBY_EXPERT_LATITUDE", 0);
        longitude = source.getDoubleExtra("RBY_EXPERT_LONGITUDE", 0);
        boolean disponible = source.getBooleanExtra("RBY_EXPERT_DISPONIBLE", false);
        int icone = source.getIntExtra("RBY_EXPERT_ICONE", R.drawable.ic_plumber);
        int rang = source.getIntExtra("RBY_POSITION", 1);
        int total = source.getIntExtra("RBY_TOTAL", 12);

        // عرض المعلومات داخل عناصر الواجهة 3
        ImageView image = findViewById(R.id.imgDetail);
        TextView txtNom = findViewById(R.id.txtDetailNom);
        TextView txtSpecialite = findViewById(R.id.txtDetailSpecialite);
        TextView txtTarif = findViewById(R.id.txtDetailTarif);
        TextView txtTelephone = findViewById(R.id.txtDetailTelephone);
        TextView txtEmail = findViewById(R.id.txtDetailEmail);
        TextView txtPosition = findViewById(R.id.txtDetailPosition);
        TextView txtDisponibilite = findViewById(R.id.txtDetailDisponibilite);

        image.setImageResource(icone);
        txtNom.setText(nom);
        txtSpecialite.setText(specialite);
        txtTarif.setText(String.format(java.util.Locale.FRANCE, "%.0f DT / heure", tarif));
        txtTelephone.setText(telephone);
        txtEmail.setText(email);
        txtPosition.setText("Intervenant n°" + rang + " sur " + total);
        if (disponible) {
            txtDisponibilite.setText("Disponible");
            txtDisponibilite.setTextColor(Color.rgb(22, 163, 74));
        } else {
            txtDisponibilite.setText("Indisponible");
            txtDisponibilite.setTextColor(Color.RED);
        }

        // ربط الأزرار بالعمليات المطلوبة 4
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);
        Button btnRetour = findViewById(R.id.btnRetour);

        btnAppeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { appeler(); }
        });
        btnLocaliser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { localiser(); }
        });
        btnDevis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { demanderDevis(); }
        });
        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { finish(); }
        });
    }

    // فتح لوحة الاتصال مع الرقم دون إجراء المكالمة 5
    private void appeler() {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
        lancerIntentExterne(intent, "Aucune application téléphonique disponible.");
    }

    // فتح تطبيق الخرائط باستعمال إحداثيات GPS 6
    private void localiser() {
        Uri geo = Uri.parse("geo:" + latitude + "," + longitude + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
        Intent intent = new Intent(Intent.ACTION_VIEW, geo);
        lancerIntentExterne(intent, "Aucune application de cartographie disponible.");
    }

    // إعداد طلب devis عبر البريد الإلكتروني مع التوقيع 7
    private void demanderDevis() {
        String sujet = "Demande de devis - SOS Intervention";
        String corps = "Bonjour " + nom + ",\n\nJe souhaite obtenir un devis pour votre service : " + specialite
                + ".\nMerci de me communiquer vos disponibilités et votre tarif.\n\nCordialement,\nMaram Ayari\nRayen Ben Youusef";
        Uri adresse = Uri.parse("mailto:" + email).buildUpon()
                .appendQueryParameter("subject", sujet)
                .appendQueryParameter("body", corps).build();
        Intent intent = new Intent(Intent.ACTION_SENDTO, adresse);
        lancerIntentExterne(intent, "Aucune application de messagerie électronique disponible.");
    }

    // التحقق من وجود تطبيق مناسب قبل تشغيل Intent ضمني 8
    private void lancerIntentExterne(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(DetailActivity.this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}
