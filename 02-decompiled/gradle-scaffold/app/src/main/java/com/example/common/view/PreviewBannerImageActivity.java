package com.example.common.view;

import android.R;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.ameqpsol;
import com.bumptech.glide.cmdkheqj;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.jvm.internal.cdhnwfbx;
import rdywejbl.adhwqgfj;
import rykwepso.vmkneqpo;

public final class PreviewBannerImageActivity extends AppCompatActivity {

    public static final /* synthetic */ int f٧٣٦٧vrmdykex = 0;

    public TextView f٧٣٦٨adhwqgfj;

    public ImageButton f٧٣٦٩ikhwpfjl;

    public ImageView f٧٣٧٠ivramyku;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_preview_banner_imgage);
        adhwqgfj adhwqgfjVarRachnptu = adhwqgfj.rachnptu(this);
        adhwqgfjVarRachnptu.ameqpsol(true);
        adhwqgfjVarRachnptu.vrdkhpbx.rayksgxt = vmkneqpo.getColor(adhwqgfjVarRachnptu.rayksgxt, R.color.white);
        adhwqgfjVarRachnptu.vryhnwqf(true);
        adhwqgfjVarRachnptu.cmdkheqj(R.color.white);
        adhwqgfjVarRachnptu.rmdnweqx(true);
        adhwqgfjVarRachnptu.vrmdykex();
        ImageView imageViewFindViewById = findViewById(R.id.img_preview_banner_image);
        cdhnwfbx.ivramyku(imageViewFindViewById, "findViewById(R.id.img_preview_banner_image)");
        this.f٧٣٧٠ivramyku = imageViewFindViewById;
        TextView textViewFindViewById = findViewById(R.id.tv_preview_banner_image_title);
        cdhnwfbx.ivramyku(textViewFindViewById, "findViewById(R.id.tv_preview_banner_image_title)");
        this.f٧٣٦٨adhwqgfj = textViewFindViewById;
        ImageButton imageButtonFindViewById = findViewById(R.id.ibBack);
        cdhnwfbx.ivramyku(imageButtonFindViewById, "findViewById(R.id.ibBack)");
        this.f٧٣٦٩ikhwpfjl = imageButtonFindViewById;
        CharSequence stringExtra = getIntent().getStringExtra("title");
        String stringExtra2 = getIntent().getStringExtra(ImagesContract.URL);
        TextView textView = this.f٧٣٦٨adhwqgfj;
        if (textView == null) {
            cdhnwfbx.vrdkhpbx("textView");
            throw null;
        }
        if (stringExtra == null || stringExtra.length() <= 0) {
            stringExtra = getString(R.string.text_app_name);
        }
        textView.setText(stringExtra);
        cmdkheqj cmdkheqjVarRkepsjbu = ameqpsol.cmnpsoju(this).ivramyku(this).rcmdsgjl(stringExtra2).rkepsjbu(Integer.MIN_VALUE, Integer.MIN_VALUE);
        ImageView imageView = this.f٧٣٧٠ivramyku;
        if (imageView == null) {
            cdhnwfbx.vrdkhpbx("imageView");
            throw null;
        }
        cmdkheqjVarRkepsjbu.acyesfbt(imageView);
        ImageButton imageButton = this.f٧٣٦٩ikhwpfjl;
        if (imageButton != null) {
            imageButton.setOnClickListener(new com.wanxing.module_main.ui.fragment.resourcePreview.vmkneqpo(this, 8));
        } else {
            cdhnwfbx.vrdkhpbx("imageButton");
            throw null;
        }
    }
}