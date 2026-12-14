package com.example.common.view;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.common.utils.log.L;
import kotlin.jvm.internal.rmykpgbt;

public final class FallbackActivity extends AppCompatActivity {

    public static final class vmkneqpo {
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        L.vmkneqpo("FallbackActivity", "onCreate");
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            extras.getInt("key_type", -1);
        }
        finish();
    }
}