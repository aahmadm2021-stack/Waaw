package com.voiceroom.ui.activity.music;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.pictureSelector.ivramyku;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.music.LocalMusicAdapter;
import com.voiceroom.ui.viewmodel.SelectLocalMusicViewModel;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.EmptySet;
import kotlin.collections.rmdnweqx;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.rayksgxt;
import kotlin.reflect.cdhnwfbx;
import rykwsojt.vahqsobl;
import vadkhwpg.ikhwpfjl;

public final class SelectLocalMusicActivity extends BaseActivity<vahqsobl> {
    public static final /* synthetic */ int cmdkheqj = 0;
    public final LocalMusicAdapter irdyhqob = new LocalMusicAdapter();
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public SelectLocalMusicActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(SelectLocalMusicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.music.SelectLocalMusicActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.music.SelectLocalMusicActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.music.SelectLocalMusicActivity$special$$inlined$viewModels$default$3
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

    public final SelectLocalMusicViewModel dkqsgfxu() {
        return (SelectLocalMusicViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void iamhqsgx() {
        super.iamhqsgx();
        getWindow().setStatusBarColor(Color.parseColor("#3A3A3E"));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() throws NullPointerException {
        ikhwpfjl ikhwpfjlVarVmkneqpo = new cykhqpso.vmkneqpo((FragmentActivity) this).vmkneqpo(rmdnweqx.cmnpsoju(Build.VERSION.SDK_INT >= 33 ? new String[]{"android.permission.READ_MEDIA_AUDIO"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"}));
        cmnpsoju cmnpsojuVar = new cmnpsoju(this);
        rayksgxt rayksgxtVar = PermissionXExtKt.vmkneqpo;
        PermissionXExtKt.ameqpsol(ikhwpfjlVarVmkneqpo, EmptySet.rayksgxt, cmnpsojuVar);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_select_local_music, (ViewGroup) null, false);
        int i = R.id.bottom_bar;
        if (cdhnwfbx.icdkqoxt(R.id.bottom_bar, constraintLayoutInflate) != null) {
            i = R.id.card_music_list;
            if (cdhnwfbx.icdkqoxt(R.id.card_music_list, constraintLayoutInflate) != null) {
                i = R.id.ib_back;
                ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.ib_back, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.nav_bar;
                    if (cdhnwfbx.icdkqoxt(R.id.nav_bar, constraintLayoutInflate) != null) {
                        i = R.id.rv_music_list;
                        RecyclerView recyclerViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.rv_music_list, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt != null) {
                            i = R.id.tv_cancel;
                            TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_cancel, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tv_confirm;
                                TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_confirm, constraintLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    i = R.id.tv_empty;
                                    TextView textViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.tv_empty, constraintLayoutInflate);
                                    if (textViewIcdkqoxt3 != null) {
                                        i = R.id.tv_preview;
                                        TextView textViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.tv_preview, constraintLayoutInflate);
                                        if (textViewIcdkqoxt4 != null) {
                                            i = R.id.tv_title;
                                            if (cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                                                return new vahqsobl(constraintLayoutInflate, imageViewIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        vahqsobl vahqsoblVarAdynwesg = adynwesg();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView recyclerView = vahqsoblVarAdynwesg.ameqpsol;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.irdyhqob);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.music.SelectLocalMusicActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.music.SelectLocalMusicActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).irdyhqob = new cmnpsoju(this);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.music.SelectLocalMusicActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = SelectLocalMusicActivity.cmdkheqj;
                SelectLocalMusicActivity selectLocalMusicActivity = this.rayksgxt;
                if (!selectLocalMusicActivity.dkqsgfxu().rmdnweqx.isEmpty()) {
                    FragmentManager supportFragmentManager = selectLocalMusicActivity.getSupportFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voice_room/dialog/preview_music_dialog").navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation).show(supportFragmentManager, "/module_voice_room/dialog/preview_music_dialog");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.music.SelectLocalMusicActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = SelectLocalMusicActivity.cmdkheqj;
                this.rayksgxt.dkqsgfxu().irdyhqob();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        dkqsgfxu().irdyhqob.adhwqgfj(this, new vmkneqpo(new rmykpgbt<List<? extends ivramyku>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.music.SelectLocalMusicActivity$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends ivramyku> list) {
                List<? extends ivramyku> list2 = list;
                SelectLocalMusicActivity selectLocalMusicActivity = this.rayksgxt;
                selectLocalMusicActivity.irdyhqob.vmnepjlt(list2);
                selectLocalMusicActivity.adynwesg().adhwqgfj.setVisibility(list2.isEmpty() ? 0 : 8);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().rmykpgbt.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.music.SelectLocalMusicActivity$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                Integer number = num;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(number, "number");
                boolean z = number.intValue() > 0;
                SelectLocalMusicActivity selectLocalMusicActivity = this.rayksgxt;
                selectLocalMusicActivity.adynwesg().ivramyku.setEnabled(z);
                selectLocalMusicActivity.adynwesg().ivramyku.setText(String.format(StringExtKt.rayksgxt(z ? R.string.voiceroom_text_select_format : R.string.voiceroom_text_please_select), Arrays.copyOf(new Object[]{number}, 1)));
                selectLocalMusicActivity.adynwesg().ivramyku.setTextColor(Color.parseColor(z ? "#FFFFFF" : "#80FFFFFF"));
                selectLocalMusicActivity.adynwesg().ikhwpfjl.setTextColor(Color.parseColor(z ? "#FFFFFF" : "#80FFFFFF"));
                selectLocalMusicActivity.adynwesg().ikhwpfjl.setEnabled(z);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SelectLocalMusicViewModel selectLocalMusicViewModelDkqsgfxu = dkqsgfxu();
        selectLocalMusicViewModelDkqsgfxu.cmdkheqj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.music.SelectLocalMusicActivity$initListener$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    this.rayksgxt.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}