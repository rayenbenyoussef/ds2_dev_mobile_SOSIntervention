package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

// Adapter لربط قائمة الخبراء مع ListView 1
public class ExpertAdapter extends ArrayAdapter<Expert> {
    private LayoutInflater inflater;

    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, new java.util.ArrayList<Expert>(experts));
        inflater = LayoutInflater.from(context);
    }

    // تحديث نفس Adapter دون إنشاء Adapter جديد 2
    public void updateData(List<Expert> nouvelleListe) {
        clear();
        addAll(nouvelleListe);
        notifyDataSetChanged();
    }

    // إنشاء وعرض كل سطر في القائمة 3
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View ligne = convertView;
        if (ligne == null) {
            ligne = inflater.inflate(R.layout.item_expert, parent, false);
        }

        Expert expert = getItem(position);
        ImageView image = ligne.findViewById(R.id.imgSpecialite);
        TextView nom = ligne.findViewById(R.id.txtNom);
        TextView specialite = ligne.findViewById(R.id.txtSpecialite);
        TextView tarif = ligne.findViewById(R.id.txtTarif);
        TextView disponibilite = ligne.findViewById(R.id.txtDisponibilite);

        image.setImageResource(expert.getIconeResId());
        nom.setText(expert.getNom());
        nom.setTypeface(null, Typeface.BOLD);
        specialite.setText(expert.getSpecialite());
        tarif.setText(String.format(java.util.Locale.FRANCE, "%.0f DT/h", expert.getTarifHoraire()));

        if (expert.isEstDisponible()) {
            disponibilite.setText("● Disponible");
            disponibilite.setTextColor(Color.rgb(22, 163, 74));
        } else {
            disponibilite.setText("● Indisponible");
            disponibilite.setTextColor(Color.rgb(220, 38, 38));
        }

        // إعادة الشكل العادي قبل فحص الشرط 4
        ligne.setBackgroundColor(Color.WHITE);
        tarif.setTextColor(Color.rgb(20, 33, 61));
        tarif.setPaintFlags(tarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));

        // إذا كان الخبير غير متاح وسعره أكبر من 50 دينارا 5
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            ligne.setBackgroundColor(Color.rgb(238, 241, 245));
            tarif.setTextColor(Color.RED);
            tarif.setPaintFlags(tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        return ligne;
    }
}
