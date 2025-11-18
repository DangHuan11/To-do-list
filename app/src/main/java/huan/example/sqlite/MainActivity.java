package huan.example.sqlite;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    FloatingActionButton btnAdd;
    DatabaseHelper db;
    ArrayList<GhiChu> ghiChuList;
    ArrayAdapter<GhiChu> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        listView = findViewById(R.id.listView);
        btnAdd = findViewById(R.id.btnAdd);
        db = new DatabaseHelper(this);

        loadGhiChu();

        btnAdd.setOnClickListener(v -> showAddDialog());
    }

    private void loadGhiChu() {
        ghiChuList = db.getAllGhiChu();
        adapter = new ArrayAdapter<GhiChu>(this, R.layout.list_item_ghichu, R.id.tvGhiChu, ghiChuList) {
            @Override
            public View getView(int position, View convertView, android.view.ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView tv = view.findViewById(R.id.tvGhiChu);
                CheckBox cb = view.findViewById(R.id.cbStatus);

                GhiChu ghiChu = ghiChuList.get(position);
                tv.setText(ghiChu.text);
                cb.setChecked(ghiChu.status == 1);

                cb.setOnCheckedChangeListener((buttonView, isChecked) -> db.updateStatus(ghiChu.id, isChecked ? 1 : 0));

                view.setOnClickListener(v -> showEditDeleteDialog(ghiChu));
                return view;
            }
        };
        listView.setAdapter(adapter);
    }

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Thêm ghi chú");
        final EditText input = new EditText(this);
        input.setHint("Nhập ghi chú của tôi...");
        builder.setView(input);

        builder.setPositiveButton("Lưu", (dialog, which) -> {
            String text = input.getText().toString().trim();
            if(!text.isEmpty()){
                db.addGhiChu(text);
                loadGhiChu();
            }
        });
        builder.setNegativeButton("Hủy", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void showEditDeleteDialog(GhiChu ghiChu) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Chọn hành động");
        String[] options = {"Sửa", "Xóa"};
        builder.setItems(options, (dialog, which) -> {
            if (which == 0) showEditDialog(ghiChu);
            else db.deleteGhiChu(ghiChu.id);
            loadGhiChu();
        });
        builder.show();
    }

    private void showEditDialog(GhiChu ghiChu) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Sửa ghi chú");
        final EditText input = new EditText(this);
        input.setText(ghiChu.text);
        builder.setView(input);

        builder.setPositiveButton("Lưu", (dialog, which) -> {
            String newText = input.getText().toString().trim();
            if(!newText.isEmpty()){
                db.updateGhiChu(ghiChu.id, newText);
                loadGhiChu();
            }
        });
        builder.setNegativeButton("Hủy", (dialog, which) -> dialog.cancel());
        builder.show();
    }
}
