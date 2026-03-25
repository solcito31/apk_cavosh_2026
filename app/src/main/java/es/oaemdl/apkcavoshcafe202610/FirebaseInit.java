package es.oaemdl.apkcavoshcafe202610;
import android.app.Application;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.DatabaseReference;

public class FirebaseInit extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("productos");

        ModelFirebase cafe = new ModelFirebase(
                "Café Latte",
                3.5,
                "https://picsum.photos/200/300"
        );

        ref.push().setValue(cafe);
    }
}
