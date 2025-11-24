package ma.ens.volley.Adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ma.ens.volley.EditEtudiant;
import ma.ens.volley.R;
import ma.ens.volley.classes.Etudiant;

public class EtudiantAdapter extends RecyclerView.Adapter<EtudiantAdapter.ViewHolder> {

    private List<Etudiant> etudiants;
    private Context context;
    private RequestQueue requestQueue;

    public EtudiantAdapter(List<Etudiant> etudiants, Context context, RequestQueue requestQueue) {
        this.etudiants = etudiants;
        this.context = context;
        this.requestQueue = requestQueue;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_etudiant, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Etudiant e = etudiants.get(position);

        // Affichage des informations
        holder.tvNomPrenom.setText(e.getNom() + " " + e.getPrenom());
        holder.tvVille.setText("Ville : " + e.getVille());
        holder.tvSexe.setText("Sexe : " + e.getSexe());

        // Couleur des icônes
        holder.btnEdit.setColorFilter(Color.parseColor("#2196F3"));   // bleu
        holder.btnDelete.setColorFilter(Color.parseColor("#F44336")); // rouge

        // -----------------------
        // 🗑️ SUPPRESSION AVEC CONFIRMATION
        // -----------------------
        holder.btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Confirmation")
                    .setMessage("Voulez-vous vraiment supprimer cet étudiant ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        String url = "http://10.0.2.2/volley/ws/deleteEtudiant.php";
                        StringRequest deleteRequest = new StringRequest(Request.Method.POST, url,
                                response -> {
                                    Toast.makeText(context, "Étudiant supprimé", Toast.LENGTH_SHORT).show();
                                    etudiants.remove(position);
                                    notifyItemRemoved(position);
                                    notifyItemRangeChanged(position, etudiants.size());
                                },
                                error -> Toast.makeText(context, "Erreur suppression", Toast.LENGTH_SHORT).show()
                        ) {
                            @Override
                            protected Map<String, String> getParams() {
                                Map<String, String> params = new HashMap<>();
                                params.put("id", String.valueOf(e.getId()));
                                return params;
                            }
                        };
                        requestQueue.add(deleteRequest);
                    })
                    .setNegativeButton("Non", (dialog, which) -> dialog.dismiss())
                    .create()
                    .show();
        });

        // -----------------------
        // ✏️ EDITION AVEC CONFIRMATION
        // -----------------------
        holder.btnEdit.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Confirmation")
                    .setMessage("Voulez-vous modifier cet étudiant ?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        Intent intent = new Intent(context, EditEtudiant.class);
                        intent.putExtra("id", e.getId());
                        intent.putExtra("nom", e.getNom());
                        intent.putExtra("prenom", e.getPrenom());
                        intent.putExtra("ville", e.getVille());
                        intent.putExtra("sexe", e.getSexe());
                        context.startActivity(intent);
                    })
                    .setNegativeButton("Non", (dialog, which) -> dialog.dismiss())
                    .create()
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return etudiants.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNomPrenom, tvVille, tvSexe;
        ImageButton btnDelete, btnEdit;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNomPrenom = itemView.findViewById(R.id.tvNomPrenom);
            tvVille = itemView.findViewById(R.id.tvVille);
            tvSexe = itemView.findViewById(R.id.tvSexe);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnEdit = itemView.findViewById(R.id.btnEdit);
        }
    }
}
