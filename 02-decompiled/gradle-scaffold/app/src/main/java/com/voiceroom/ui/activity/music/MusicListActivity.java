package com.voiceroom.ui.activity.music;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.ActivityNotFoundException;
import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.cmykqsjt;
import com.example.common.utils.irdyhqob;
import com.example.common.utils.pictureSelector.MediaType;
import com.example.common.utils.pictureSelector.SystemMediaPickerFragment;
import com.example.common.utils.pictureSelector.cmdkheqj;
import com.example.common.utils.pictureSelector.vrmdykex;
import com.example.common.widget.MarqueeTextView;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.viewmodel.MusicListViewModel;
import com.voiceroom.ui.viewmodel.rmdnweqx;
import dykhpgtu.ivknsgbu;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.irmneolu;
import rykwsojt.vcmhnwsg;

public final class MusicListActivity extends BaseActivity<irmneolu> {
    public static final /* synthetic */ int cmdkheqj = 0;
    public final vmkneqpo irdyhqob = new vmkneqpo();
    public final ViewModelLazy vrmdykex;

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public cmnpsoju(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class vmkneqpo extends BaseBindingAdapter<vayheslt.vmkneqpo, vcmhnwsg> {
        public final ViewBindingHolder<vcmhnwsg> icdkqoxt(ViewGroup viewGroup, int i) {
            ViewBindingHolder<vcmhnwsg> viewBindingHolderIdynwqps = super.idynwqps(viewGroup, i);
            viewBindingHolderIdynwqps.vmkneqpo(new int[]{R.id.iv_delete});
            return viewBindingHolderIdynwqps;
        }

        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_item_music_list, viewGroup, false);
            int i2 = R.id.iv_delete;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_delete, constraintLayoutInflate) != null) {
                i2 = R.id.tv_music_during;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_music_during, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i2 = R.id.tv_music_name;
                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_music_name, constraintLayoutInflate);
                    if (marqueeTextViewIcdkqoxt != null) {
                        return new vcmhnwsg(constraintLayoutInflate, textViewIcdkqoxt, marqueeTextViewIcdkqoxt);
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            long j;
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            vayheslt.vmkneqpo vmkneqpoVar = (vayheslt.vmkneqpo) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            vcmhnwsg vcmhnwsgVar = (vcmhnwsg) helper.ivramyku;
            vcmhnwsgVar.ameqpsol.setText(vmkneqpoVar != null ? vmkneqpoVar.ameqpsol : null);
            if (vmkneqpoVar != null) {
                j = vmkneqpoVar.rayksgxt / ((long) 1000);
            } else {
                j = 0;
            }
            rayksgxt.neqsfblt(new Object[]{cmykqsjt.rayksgxt(Long.valueOf(j))}, 1, StringExtKt.rayksgxt(R.string.voiceroom_text_music_during), vcmhnwsgVar.cmnpsoju);
        }
    }

    public MusicListActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(MusicListViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.music.MusicListActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.music.MusicListActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.music.MusicListActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ((MusicListViewModel) this.vrmdykex.getValue()).adhwqgfj();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_music_list, (ViewGroup) null, false);
        int i = R.id.ivClose;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivClose, constraintLayoutInflate) != null) {
            i = R.id.iv_upload_music;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_upload_music, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.rv_music_list;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_music_list, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i = R.id.tvTitle;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutInflate) != null) {
                        return new irmneolu(textViewIcdkqoxt, constraintLayoutInflate, recyclerViewIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        irmneolu irmneoluVarAdynwesg = adynwesg();
        irmneoluVarAdynwesg.ameqpsol.setLayoutManager(new LinearLayoutManager(this));
        irmneolu irmneoluVarAdynwesg2 = adynwesg();
        int color = Color.parseColor("#0D000000");
        irdyhqob.vmkneqpo.getClass();
        irmneoluVarAdynwesg2.ameqpsol.addItemDecoration(new irayqsjb.vmkneqpo(color, irdyhqob.vmkneqpo.vmkneqpo(this, 8.0f), irdyhqob.vmkneqpo.vmkneqpo(this, 1.0f), Color.parseColor("#1AFFFFFF"), irdyhqob.vmkneqpo.vmkneqpo(this, 16.0f), false, 32, (kotlin.jvm.internal.rmykpgbt) null));
        adynwesg().ameqpsol.setAdapter(this.irdyhqob);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.music.MusicListActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) throws Exception {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                int i = MusicListActivity.cmdkheqj;
                MusicListActivity musicListActivity = this.rayksgxt;
                rmdnweqx rmdnweqxVar = new rmdnweqx((MusicListViewModel) musicListActivity.vrmdykex.getValue());
                int i2 = Build.VERSION.SDK_INT;
                MediaType mediaType = MediaType.adhwqgfj;
                if (i2 < 33) {
                    cmdkheqj.ameqpsol(musicListActivity, new vrmdykex(mediaType, Integer.MAX_VALUE, (List) null, false, false, 0.0f, 0.0f, (Integer) null, (Integer) null, 0, false, false, false, false, rmdnweqxVar, 16380, (kotlin.jvm.internal.rmykpgbt) null));
                } else {
                    SystemMediaPickerFragment systemMediaPickerFragmentVmkneqpo = cmdkheqj.vmkneqpo(musicListActivity, rmdnweqxVar);
                    if (systemMediaPickerFragmentVmkneqpo != null && systemMediaPickerFragmentVmkneqpo.vrahqpbl(rmdnweqxVar)) {
                        systemMediaPickerFragmentVmkneqpo.rayksgxt = new vrmdykex(mediaType, Integer.MAX_VALUE, (List) null, false, false, 0.0f, 0.0f, (Integer) null, (Integer) null, 0, false, false, false, false, rmdnweqxVar, 16380, (kotlin.jvm.internal.rmykpgbt) null);
                        try {
                            systemMediaPickerFragmentVmkneqpo.icdkqoxt.vmkneqpo(new String[]{"audio/mpeg", "audio/wav", "audio/aac", "audio/flac"});
                        } catch (Exception e) {
                            if (!(e instanceof ActivityNotFoundException) && !(e instanceof SecurityException) && !(e instanceof IllegalStateException)) {
                                systemMediaPickerFragmentVmkneqpo.irmysgfb(rmdnweqxVar);
                                throw e;
                            }
                            systemMediaPickerFragmentVmkneqpo.irmysgfb(rmdnweqxVar);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).rmdnweqx = new ikhwpfjl(this, 10);
        ((MusicListViewModel) this.vrmdykex.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new rmykpgbt<List<? extends vayheslt.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.music.MusicListActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends vayheslt.vmkneqpo> list) {
                List<? extends vayheslt.vmkneqpo> list2 = list;
                MusicListActivity musicListActivity = this.rayksgxt;
                musicListActivity.irdyhqob.vmnepjlt(list2);
                Collection collection = (Collection) list2;
                if (collection == null || collection.isEmpty()) {
                    MusicListActivity.vmkneqpo vmkneqpoVar = musicListActivity.irdyhqob;
                    if (((com.chad.library.adapter.base.vmkneqpo) vmkneqpoVar).myweqsfj == null) {
                        vmkneqpoVar.rkepsjbu(ivknsgbu.ameqpsol(musicListActivity.getLayoutInflater(), null).cmnpsoju);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}