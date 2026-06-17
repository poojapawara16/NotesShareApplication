package adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.notesshareapp.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class NotesAdapter extends RecyclerView.Adapter<NotesAdapter.ViewHolder> {

    Context context;
    ArrayList<String> titles, subjects, urls, docIds, userIds, categories; // ✅ added categories

    public NotesAdapter(Context context,
                        ArrayList<String> titles,
                        ArrayList<String> subjects,
                        ArrayList<String> urls,
                        ArrayList<String> docIds,
                        ArrayList<String> userIds,
                        ArrayList<String> categories) { // ✅ updated constructor

        this.context = context;
        this.titles = titles;
        this.subjects = subjects;
        this.urls = urls;
        this.docIds = docIds;
        this.userIds = userIds;
        this.categories = categories;
    }

    // ✅ UPDATED updateData METHOD
    public void updateData(ArrayList<String> titles,
                           ArrayList<String> subjects,
                           ArrayList<String> urls,
                           ArrayList<String> docIds,
                           ArrayList<String> userIds,
                           ArrayList<String> categories) {

        this.titles.clear();
        this.subjects.clear();
        this.urls.clear();
        this.docIds.clear();
        this.userIds.clear();
        this.categories.clear();

        this.titles.addAll(titles);
        this.subjects.addAll(subjects);
        this.urls.addAll(urls);
        this.docIds.addAll(docIds);
        this.userIds.addAll(userIds);
        this.categories.addAll(categories);

        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_note, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        holder.title.setText(titles.get(position));
        holder.subject.setText(subjects.get(position));
        holder.category.setText(categories.get(position)); // ✅ show category

        // 🔓 OPEN
        holder.downloadBtn.setOnClickListener(v -> {

            int pos = holder.getBindingAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(urls.get(pos)));
            context.startActivity(intent);
        });

        // ❌ DELETE
        holder.deleteBtn.setOnClickListener(v -> {

            int pos = holder.getBindingAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            String currentUser = FirebaseAuth.getInstance().getCurrentUser().getUid();

            if (!userIds.get(pos).equals(currentUser)) {
                Toast.makeText(context, "You can delete only your notes", Toast.LENGTH_SHORT).show();
                return;
            }

            new AlertDialog.Builder(context)
                    .setTitle("Delete Note")
                    .setMessage("Are you sure you want to delete?")
                    .setPositiveButton("Delete", (dialog, which) -> {

                        FirebaseFirestore.getInstance()
                                .collection("notes")
                                .document(docIds.get(pos))
                                .delete()
                                .addOnSuccessListener(unused -> {

                                    Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show();

                                    titles.remove(pos);
                                    subjects.remove(pos);
                                    urls.remove(pos);
                                    docIds.remove(pos);
                                    userIds.remove(pos);
                                    categories.remove(pos); // ✅ remove category

                                    notifyItemRemoved(pos);
                                })
                                .addOnFailureListener(e -> {
                                    Toast.makeText(context, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                });

                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return titles.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView title, subject, category; // ✅ added category
        Button downloadBtn, deleteBtn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.title);
            subject = itemView.findViewById(R.id.subject);
            category = itemView.findViewById(R.id.category); // ✅ bind
            downloadBtn = itemView.findViewById(R.id.downloadBtn);
            deleteBtn = itemView.findViewById(R.id.deleteBtn);
        }
    }
}