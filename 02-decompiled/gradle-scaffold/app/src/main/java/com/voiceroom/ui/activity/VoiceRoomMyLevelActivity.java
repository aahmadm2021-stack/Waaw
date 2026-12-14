package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Color;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.iramdesf;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.VoiceRoomMyLevelAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomMyLevelViewModel;
import java.util.Locale;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.dynepgxu;
import rykwsojt.acyesfbt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomMyLevelActivity extends BaseActivity<acyesfbt> implements View.OnClickListener {
    public static final /* synthetic */ int cmdkheqj = 0;
    public final VoiceRoomMyLevelAdapter irdyhqob = new VoiceRoomMyLevelAdapter();
    public final ViewModelLazy vrmdykex;

    public static final class cmnpsoju implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class vmkneqpo extends RecyclerView.ItemDecoration {
        public vmkneqpo() {
        }

        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(outRect, "outRect");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(parent, "parent");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            VoiceRoomMyLevelActivity voiceRoomMyLevelActivity = VoiceRoomMyLevelActivity.this;
            if (childAdapterPosition != voiceRoomMyLevelActivity.irdyhqob.getItemCount() - 1) {
                outRect.bottom = 0;
            } else {
                com.example.common.utils.irdyhqob.vmkneqpo.getClass();
                outRect.bottom = com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(voiceRoomMyLevelActivity, 10.0f);
            }
        }
    }

    public VoiceRoomMyLevelActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomMyLevelViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomMyLevelActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomMyLevelActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.VoiceRoomMyLevelActivity$special$$inlined$viewModels$default$3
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

    public final void dkqsgfxu(boolean z) {
        if (z) {
            acyesfbt acyesfbtVarAdynwesg = adynwesg();
            acyesfbtVarAdynwesg.cmnpsoju.setBackgroundColor(Color.parseColor("#1C001F"));
            adynwesg().cdhnwfbx.setBackgroundResource(R.mipmap.voiceroom_bg_my_level_charm_top);
            adynwesg().ameqpsol.setBackgroundResource(R.mipmap.voiceroom_my_level_charm_top);
            acyesfbt acyesfbtVarAdynwesg2 = adynwesg();
            acyesfbtVarAdynwesg2.ikhwpfjl.setProgressDrawable(getDrawable(R.drawable.voiceroom_progress_my_charm_level));
            adynwesg().vryhnwqf.setBackgroundResource(R.drawable.voiceroom_bg_bottom_my_charm_level);
            adynwesg().rmdnweqx.setBackgroundResource(R.mipmap.bg_my_level_scrollview);
            return;
        }
        acyesfbt acyesfbtVarAdynwesg3 = adynwesg();
        acyesfbtVarAdynwesg3.cmnpsoju.setBackgroundColor(Color.parseColor("#001F17"));
        adynwesg().cdhnwfbx.setBackgroundResource(R.mipmap.voiceroom_bg_my_level_wealth_top);
        adynwesg().ameqpsol.setBackgroundResource(R.mipmap.voiceroom_my_level_wealth_top);
        acyesfbt acyesfbtVarAdynwesg4 = adynwesg();
        acyesfbtVarAdynwesg4.ikhwpfjl.setProgressDrawable(getDrawable(R.drawable.voiceroom_progress_my_wealth_level));
        adynwesg().vryhnwqf.setBackgroundResource(R.drawable.voiceroom_bg_bottom_my_wealth_level);
        adynwesg().rmdnweqx.setBackgroundResource(R.mipmap.bg_my_level_scroll_view_wealth);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ircdkpjt().ivramyku.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<dynepgxu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomMyLevelActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dynepgxu dynepgxuVar) {
                dynepgxu dynepgxuVar2 = dynepgxuVar;
                if (dynepgxuVar2 != null) {
                    int i = VoiceRoomMyLevelActivity.cmdkheqj;
                    this.rayksgxt.irmysgfb(dynepgxuVar2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<dynepgxu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomMyLevelActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dynepgxu dynepgxuVar) {
                dynepgxu dynepgxuVar2 = dynepgxuVar;
                VoiceRoomMyLevelActivity voiceRoomMyLevelActivity = this.rayksgxt;
                voiceRoomMyLevelActivity.rmykpgbt(false);
                if (dynepgxuVar2 != null) {
                    voiceRoomMyLevelActivity.irmysgfb(dynepgxuVar2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ivramyku("WEALTH");
    }

    public final VoiceRoomMyLevelViewModel ircdkpjt() {
        return (VoiceRoomMyLevelViewModel) this.vrmdykex.getValue();
    }

    public final void irmysgfb(dynepgxu dynepgxuVar) {
        adynwesg().rmykpgbt.setText(adynwesg().vrmdykex.isChecked() ? getString(R.string.voiceroom_text_level_tip) : getString(R.string.voiceroom_text_level_charm_tip));
        float f = 54;
        com.example.common.utils.myweqsfj.cmdkheqj(adynwesg().ivramyku, dynepgxuVar.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        com.example.common.utils.myweqsfj.rmykpgbt(adynwesg().adhwqgfj, dynepgxuVar.ameqpsol(), iramdesf.vmkneqpo(48), iramdesf.vmkneqpo(24), 0);
        acyesfbt acyesfbtVarAdynwesg = adynwesg();
        Double dIkhwpfjl = dynepgxuVar.ikhwpfjl();
        acyesfbtVarAdynwesg.ikhwpfjl.setProgress(dIkhwpfjl != null ? (int) (dIkhwpfjl.doubleValue() * ((double) 100)) : 0);
        String string = getString(R.string.voiceroom_text_levle_next_format);
        Object[] objArr = {dynepgxuVar.adhwqgfj()};
        int i = mdhnqpfx.ivramyku.vmkneqpo;
        Locale locale = Locale.CHINA;
        String str = String.format(locale, string, objArr);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int iRweobxtu = kotlin.text.rcmdsgjl.rweobxtu(str, String.valueOf(dynepgxuVar.adhwqgfj()), 0, false, 6);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FFB805")), iRweobxtu, String.valueOf(dynepgxuVar.adhwqgfj()).length() + iRweobxtu, 33);
        adynwesg().vrdkhpbx.setText(spannableStringBuilder);
        Integer numCmnpsoju = dynepgxuVar.cmnpsoju();
        if (numCmnpsoju != null) {
            adynwesg().ihpsofjb.setText(String.format(locale, getString(R.string.voiceroom_text_lv_format), new Object[]{Integer.valueOf(numCmnpsoju.intValue())}));
        }
        this.irdyhqob.vmnepjlt(dynepgxuVar.rayksgxt());
    }

    public void onClick(View v) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(v, "v");
        if (v.getId() == R.id.fl_voice_room_my_level_back) {
            finish();
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_my_level, (ViewGroup) null, false);
        ConstraintLayout constraintLayout = constraintLayoutInflate;
        int i = R.id.cl_voice_room_my_level_top;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_voice_room_my_level_top, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.fl_voice_room_my_level_back;
            FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_voice_room_my_level_back, constraintLayoutInflate);
            if (frameLayoutIcdkqoxt != null) {
                i = R.id.img_voice_room_my_level_avatar;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_my_level_avatar, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.img_voice_room_my_level_icon;
                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_my_level_icon, constraintLayoutInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i = R.id.pb_voice_room_my_level;
                        ProgressBar progressBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.pb_voice_room_my_level, constraintLayoutInflate);
                        if (progressBarIcdkqoxt != null) {
                            i = R.id.rb_voice_room_my_level_charm;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_voice_room_my_level_charm, constraintLayoutInflate) != null) {
                                i = R.id.rb_voice_room_my_level_wealth;
                                RadioButton radioButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_voice_room_my_level_wealth, constraintLayoutInflate);
                                if (radioButtonIcdkqoxt != null) {
                                    i = R.id.rg_voice_room_my_level;
                                    RadioGroup radioGroupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rg_voice_room_my_level, constraintLayoutInflate);
                                    if (radioGroupIcdkqoxt != null) {
                                        i = R.id.rv_voice_room_my_level_list;
                                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_my_level_list, constraintLayoutInflate);
                                        if (recyclerViewIcdkqoxt != null) {
                                            i = R.id.sbv_voice_room_my_level_bar;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_voice_room_my_level_bar, constraintLayoutInflate) != null) {
                                                i = R.id.scroll_view;
                                                NestedScrollView nestedScrollViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.scroll_view, constraintLayoutInflate);
                                                if (nestedScrollViewIcdkqoxt != null) {
                                                    i = R.id.tv_voice_room_my_level_description;
                                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_my_level_description, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt != null) {
                                                        i = R.id.tv_voice_room_my_level_description_tip;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_my_level_description_tip, constraintLayoutInflate) != null) {
                                                            i = R.id.tv_voice_room_my_level_icon;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_my_level_icon, constraintLayoutInflate) != null) {
                                                                i = R.id.tv_voice_room_my_level_level;
                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_my_level_level, constraintLayoutInflate) != null) {
                                                                    i = R.id.tv_voice_room_my_level_start;
                                                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_my_level_start, constraintLayoutInflate);
                                                                    if (textViewIcdkqoxt2 != null) {
                                                                        i = R.id.tv_voice_room_my_level_tip;
                                                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_my_level_tip, constraintLayoutInflate);
                                                                        if (textViewIcdkqoxt3 != null) {
                                                                            i = R.id.v_bt_level_bg;
                                                                            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_bt_level_bg, constraintLayoutInflate);
                                                                            if (viewIcdkqoxt != null) {
                                                                                i = R.id.v_top_bg;
                                                                                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_top_bg, constraintLayoutInflate);
                                                                                if (viewIcdkqoxt2 != null) {
                                                                                    i = R.id.v_top_divider;
                                                                                    View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_top_divider, constraintLayoutInflate);
                                                                                    if (viewIcdkqoxt3 != null) {
                                                                                        return new acyesfbt(constraintLayout, constraintLayout, constraintLayoutIcdkqoxt, frameLayoutIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, progressBarIcdkqoxt, radioButtonIcdkqoxt, radioGroupIcdkqoxt, recyclerViewIcdkqoxt, nestedScrollViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, viewIcdkqoxt, viewIcdkqoxt2, viewIcdkqoxt3);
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
        acyesfbt acyesfbtVarAdynwesg = adynwesg();
        acyesfbtVarAdynwesg.cmdkheqj.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().cmdkheqj.setAdapter(this.irdyhqob);
        acyesfbt acyesfbtVarAdynwesg2 = adynwesg();
        acyesfbtVarAdynwesg2.cmdkheqj.addItemDecoration(new vmkneqpo());
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().rayksgxt.setOnClickListener(this);
        acyesfbt acyesfbtVarAdynwesg = adynwesg();
        acyesfbtVarAdynwesg.irdyhqob.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.voiceroom.ui.activity.ivhgbltu
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                int i2 = VoiceRoomMyLevelActivity.cmdkheqj;
                VoiceRoomMyLevelActivity this$0 = this.vmkneqpo;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(radioGroup, "<anonymous parameter 0>");
                if (i == R.id.rb_voice_room_my_level_wealth) {
                    this$0.dkqsgfxu(false);
                    if (this$0.ircdkpjt().ivramyku.rayksgxt() == null) {
                        this$0.ircdkpjt().ivramyku("WEALTH");
                        return;
                    }
                    dynepgxu dynepgxuVar = (dynepgxu) this$0.ircdkpjt().ivramyku.rayksgxt();
                    if (dynepgxuVar != null) {
                        this$0.irmysgfb(dynepgxuVar);
                        return;
                    }
                    return;
                }
                if (i == R.id.rb_voice_room_my_level_charm) {
                    this$0.dkqsgfxu(true);
                    if (this$0.ircdkpjt().adhwqgfj.rayksgxt() == null) {
                        this$0.rmykpgbt(true);
                        this$0.ircdkpjt().ivramyku("CHARM");
                    } else {
                        dynepgxu dynepgxuVar2 = (dynepgxu) this$0.ircdkpjt().adhwqgfj.rayksgxt();
                        if (dynepgxuVar2 != null) {
                            this$0.irmysgfb(dynepgxuVar2);
                        }
                    }
                }
            }
        });
    }
}