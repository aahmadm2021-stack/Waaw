package com.example.common.view;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.activity.cdhnwfbx;
import androidx.appcompat.app.AppCompatActivity;
import ayhpflxt.rmdnweqx;
import com.bumptech.glide.cmdkheqj;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.adhwqgfj;
import com.netease.nimlib.sdk.AbortableFuture;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.attachment.ImageAttachment;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import kotlin.jvm.internal.rmykpgbt;

public final class PreviewImageActivity extends AppCompatActivity {

    public ProgressBar f٧٣٧٤adhwqgfj;

    public AbortableFuture<Void> f٧٣٧٥ikhwpfjl;

    public ImageView f٧٣٧٦ivramyku;

    public static final vmkneqpo f٧٣٧٣vrmdykex = new vmkneqpo(null);

    public static final String f٧٣٧٢irdyhqob = "key_iamge_url";

    public static final String f٧٣٧١cmdkheqj = "key_iamge_attchment";

    public static final class ameqpsol extends cdhnwfbx {
        public ameqpsol() {
            super(true);
        }

        @Override // androidx.activity.cdhnwfbx
        public final void vmkneqpo() {
            PreviewImageActivity.this.finish();
        }
    }

    public static final class cmnpsoju implements adhwqgfj<Drawable> {
        public cmnpsoju() {
        }

        @Override // com.bumptech.glide.request.adhwqgfj
        public final void irdyhqob(GlideException glideException, Object obj, rmdnweqx rmdnweqxVar) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(rmdnweqxVar, "p2");
            ProgressBar progressBar = PreviewImageActivity.this.f٧٣٧٤adhwqgfj;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            } else {
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("progressBar");
                throw null;
            }
        }

        @Override // com.bumptech.glide.request.adhwqgfj
        public final boolean rayksgxt(Object obj, Object obj2, rmdnweqx rmdnweqxVar, DataSource dataSource) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(obj2, "p1");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(dataSource, "p3");
            ProgressBar progressBar = PreviewImageActivity.this.f٧٣٧٤adhwqgfj;
            if (progressBar != null) {
                progressBar.setVisibility(8);
                return false;
            }
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("progressBar");
            throw null;
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
        }

        public static void vmkneqpo(Activity activity, IMMessage iMMessage, View view) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(activity, "context");
            if (activity.isFinishing() || activity.isDestroyed() || !(iMMessage.getAttachment() instanceof ImageAttachment)) {
                return;
            }
            Intent intent = new Intent(activity, PreviewImageActivity.class);
            PreviewImageActivity.f٧٣٧٣vrmdykex.getClass();
            intent.putExtra(PreviewImageActivity.f٧٣٧١cmdkheqj, iMMessage);
            int width = view.getWidth();
            if (width < 1) {
                width = 1;
            }
            int height = view.getHeight();
            rykwepso.vmkneqpo.startActivity(activity, intent, iveqsgju.cmnpsoju.vmkneqpo.cmnpsoju(view, 0, 0, width, height >= 1 ? height : 1).toBundle());
        }
    }

    public final void adynwesg(String str) {
        if (isDestroyed()) {
            return;
        }
        cmdkheqj<Drawable> cmdkheqjVarIvmyhnfx = com.bumptech.glide.ameqpsol.cmnpsoju(this).ivramyku(this).rcmdsgjl(str).ivmyhnfx(new cmnpsoju());
        ImageView imageView = this.f٧٣٧٦ivramyku;
        if (imageView != null) {
            cmdkheqjVarIvmyhnfx.acyesfbt(imageView);
        } else {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("imageView");
            throw null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_preview_image);
        rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(this);
        rdywejbl.cmnpsoju cmnpsojuVar = adhwqgfjVarRachnptu.vrdkhpbx;
        cmnpsojuVar.rayksgxt = 0;
        cmnpsojuVar.ivramyku = 0;
        cmnpsojuVar.vrmdykex = true;
        adhwqgfjVarRachnptu.vrmdykex();
        ImageView imageViewFindViewById = findViewById(R.id.preview_image);
        kotlin.jvm.internal.cdhnwfbx.ivramyku(imageViewFindViewById, "findViewById(R.id.preview_image)");
        this.f٧٣٧٦ivramyku = imageViewFindViewById;
        ProgressBar progressBarFindViewById = findViewById(R.id.progress_bar);
        kotlin.jvm.internal.cdhnwfbx.ivramyku(progressBarFindViewById, "findViewById(R.id.progress_bar)");
        this.f٧٣٧٤adhwqgfj = progressBarFindViewById;
        String stringExtra = getIntent().getStringExtra(f٧٣٧٢irdyhqob);
        IMMessage serializableExtra = getIntent().getSerializableExtra(f٧٣٧١cmdkheqj);
        if (stringExtra != null) {
            adynwesg(stringExtra);
        } else if (serializableExtra != null) {
            ImageAttachment attachment = serializableExtra.getAttachment();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(attachment, "null cannot be cast to non-null type com.netease.nimlib.sdk.msg.attachment.ImageAttachment");
            ImageAttachment imageAttachment = attachment;
            if (imageAttachment.getPath() != null) {
                String path = imageAttachment.getPath();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(path, "imgAttachment.path");
                adynwesg(path);
            } else {
                cmdkheqj<Drawable> cmdkheqjVarRcmdsgjl = com.bumptech.glide.ameqpsol.cmnpsoju(this).ivramyku(this).rcmdsgjl(imageAttachment.getThumbPath());
                ImageView imageView = this.f٧٣٧٦ivramyku;
                if (imageView == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("imageView");
                    throw null;
                }
                cmdkheqjVarRcmdsgjl.acyesfbt(imageView);
                AbortableFuture<Void> abortableFutureDownloadAttachment = ((MsgService) NIMClient.getService(MsgService.class)).downloadAttachment(serializableExtra, false);
                abortableFutureDownloadAttachment.setCallback(new com.example.common.utils.pictureSelector.adhwqgfj(5, this, imageAttachment));
                this.f٧٣٧٥ikhwpfjl = abortableFutureDownloadAttachment;
            }
        }
        ImageView imageView2 = this.f٧٣٧٦ivramyku;
        if (imageView2 == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("imageView");
            throw null;
        }
        imageView2.setOnClickListener(new com.wanxing.module_main.ui.fragment.resourcePreview.vmkneqpo(this, 9));
        getOnBackPressedDispatcher().vmkneqpo(this, new ameqpsol());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onDestroy() {
        AbortableFuture<Void> abortableFuture = this.f٧٣٧٥ikhwpfjl;
        if (abortableFuture != null) {
            abortableFuture.abort();
        }
        super.onDestroy();
    }
}