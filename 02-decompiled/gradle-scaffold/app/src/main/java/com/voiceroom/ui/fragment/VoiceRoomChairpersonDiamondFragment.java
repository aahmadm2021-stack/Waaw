package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.net.retrofit.bean.VoiceRoomBaseEnum;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.VoiceRoomDiamondsDetailsAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomTransactionDetailsDiamondsViewModel;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.TimeZone;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.cyhsgfjx;
import rykwsojt.raknwepj;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomChairpersonDiamondFragment extends BaseFragment<raknwepj> {
    public Integer cmdkheqj;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(com.voiceroom.ui.viewmodel.ihpsofjb.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomChairpersonDiamondFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomChairpersonDiamondFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final VoiceRoomDiamondsDetailsAdapter irdyhqob;
    public final String rmdnweqx;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public VoiceRoomChairpersonDiamondFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.VoiceRoomChairpersonDiamondFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomTransactionDetailsDiamondsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomChairpersonDiamondFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.irdyhqob = new VoiceRoomDiamondsDetailsAdapter();
        this.cmdkheqj = 0;
        this.rmdnweqx = "Asia/Shanghai";
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return raknwepj.vmkneqpo(layoutInflater);
    }

    public final com.voiceroom.ui.viewmodel.ihpsofjb ircdkpjt() {
        return (com.voiceroom.ui.viewmodel.ihpsofjb) this.ikhwpfjl.getValue();
    }

    public final VoiceRoomTransactionDetailsDiamondsViewModel irmysgfb() {
        return (VoiceRoomTransactionDetailsDiamondsViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomChairpersonDiamondFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    VoiceRoomChairpersonDiamondFragment voiceRoomChairpersonDiamondFragment = this.rayksgxt;
                    Integer num = (Integer) voiceRoomChairpersonDiamondFragment.ircdkpjt().vrmdykex.rayksgxt();
                    if (num != null && num.intValue() == 2) {
                        voiceRoomChairpersonDiamondFragment.irmysgfb().ivramyku.ihpsofjb(voiceRoomChairpersonDiamondFragment.ircdkpjt().ivramyku.rayksgxt());
                        voiceRoomChairpersonDiamondFragment.irmysgfb().adhwqgfj.ihpsofjb(voiceRoomChairpersonDiamondFragment.ircdkpjt().adhwqgfj.rayksgxt());
                        voiceRoomChairpersonDiamondFragment.irmysgfb().ikhwpfjl.ihpsofjb(voiceRoomChairpersonDiamondFragment.ircdkpjt().ikhwpfjl.rayksgxt());
                        voiceRoomChairpersonDiamondFragment.vrahqpbl().ikhwpfjl.setText(voiceRoomChairpersonDiamondFragment.irmysgfb().ivramyku.rayksgxt() + "-" + voiceRoomChairpersonDiamondFragment.irmysgfb().adhwqgfj.rayksgxt() + "-" + voiceRoomChairpersonDiamondFragment.irmysgfb().ikhwpfjl.rayksgxt());
                        voiceRoomChairpersonDiamondFragment.vrahqpbl().rayksgxt.vrmdykex();
                        voiceRoomChairpersonDiamondFragment.ircdkpjt().irdyhqob.ihpsofjb(Boolean.FALSE);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<cyhsgfjx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomChairpersonDiamondFragment$initData$2
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:29:0x0099  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cyhsgfjx cyhsgfjxVar) {
                Collection collectionCmnpsoju;
                List listCmnpsoju;
                cyhsgfjx cyhsgfjxVar2 = cyhsgfjxVar;
                VoiceRoomChairpersonDiamondFragment voiceRoomChairpersonDiamondFragment = this.rayksgxt;
                raknwepj raknwepjVarVrahqpbl = voiceRoomChairpersonDiamondFragment.vrahqpbl();
                String string = voiceRoomChairpersonDiamondFragment.getString(R.string.voiceroom_text_expenses_diamonds_format);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "getString(R.string.voice…expenses_diamonds_format)");
                raknwepjVarVrahqpbl.ivramyku.setText(String.format(string, Arrays.copyOf(new Object[]{cyhsgfjxVar2 != null ? cyhsgfjxVar2.ameqpsol() : null}, 1)));
                raknwepj raknwepjVarVrahqpbl2 = voiceRoomChairpersonDiamondFragment.vrahqpbl();
                String string2 = voiceRoomChairpersonDiamondFragment.getString(R.string.voiceroom_text_income_diamonds_format);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "getString(R.string.voice…t_income_diamonds_format)");
                raknwepjVarVrahqpbl2.adhwqgfj.setText(String.format(string2, Arrays.copyOf(new Object[]{cyhsgfjxVar2 != null ? cyhsgfjxVar2.rayksgxt() : null}, 1)));
                voiceRoomChairpersonDiamondFragment.vrahqpbl().rayksgxt.ihpsofjb(true);
                Integer num = voiceRoomChairpersonDiamondFragment.cmdkheqj;
                VoiceRoomDiamondsDetailsAdapter voiceRoomDiamondsDetailsAdapter = voiceRoomChairpersonDiamondFragment.irdyhqob;
                if (num != null && num.intValue() == 0) {
                    voiceRoomDiamondsDetailsAdapter.vmnepjlt(cyhsgfjxVar2 != null ? cyhsgfjxVar2.cmnpsoju() : null);
                    if (cyhsgfjxVar2 == null || (listCmnpsoju = cyhsgfjxVar2.cmnpsoju()) == null || !listCmnpsoju.isEmpty()) {
                        if ((cyhsgfjxVar2 != null ? cyhsgfjxVar2.cmnpsoju() : null) == null) {
                            raknwepj raknwepjVarVrahqpbl3 = voiceRoomChairpersonDiamondFragment.vrahqpbl();
                            Context contextRequireContext = voiceRoomChairpersonDiamondFragment.requireContext();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                            raknwepjVarVrahqpbl3.ameqpsol.setBackgroundColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_voice_f2f2f2, contextRequireContext));
                            raknwepj raknwepjVarVrahqpbl4 = voiceRoomChairpersonDiamondFragment.vrahqpbl();
                            ViewGroup.LayoutParams layoutParams = voiceRoomChairpersonDiamondFragment.vrahqpbl().ameqpsol.getLayoutParams();
                            layoutParams.height = -1;
                            raknwepjVarVrahqpbl4.ameqpsol.setLayoutParams(layoutParams);
                        } else {
                            voiceRoomChairpersonDiamondFragment.vrahqpbl().ameqpsol.setBackground((Drawable) null);
                            raknwepj raknwepjVarVrahqpbl5 = voiceRoomChairpersonDiamondFragment.vrahqpbl();
                            ViewGroup.LayoutParams layoutParams2 = voiceRoomChairpersonDiamondFragment.vrahqpbl().ameqpsol.getLayoutParams();
                            layoutParams2.height = -2;
                            raknwepjVarVrahqpbl5.ameqpsol.setLayoutParams(layoutParams2);
                        }
                    } else {
                        raknwepj raknwepjVarVrahqpbl6 = voiceRoomChairpersonDiamondFragment.vrahqpbl();
                        Context contextRequireContext2 = voiceRoomChairpersonDiamondFragment.requireContext();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext2, "requireContext()");
                        raknwepjVarVrahqpbl6.ameqpsol.setBackgroundColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_voice_f2f2f2, contextRequireContext2));
                        raknwepj raknwepjVarVrahqpbl7 = voiceRoomChairpersonDiamondFragment.vrahqpbl();
                        ViewGroup.LayoutParams layoutParams3 = voiceRoomChairpersonDiamondFragment.vrahqpbl().ameqpsol.getLayoutParams();
                        layoutParams3.height = -1;
                        raknwepjVarVrahqpbl7.ameqpsol.setLayoutParams(layoutParams3);
                    }
                } else if (cyhsgfjxVar2 != null && (collectionCmnpsoju = cyhsgfjxVar2.cmnpsoju()) != null) {
                    voiceRoomDiamondsDetailsAdapter.ameqpsol(collectionCmnpsoju);
                }
                if (((com.chad.library.adapter.base.vmkneqpo) voiceRoomDiamondsDetailsAdapter).myweqsfj == null) {
                    akeqsjxt.adhwqgfj adhwqgfjVarVmkneqpo = akeqsjxt.adhwqgfj.vmkneqpo(voiceRoomChairpersonDiamondFragment.getLayoutInflater(), voiceRoomChairpersonDiamondFragment.vrahqpbl().ameqpsol);
                    adhwqgfjVarVmkneqpo.rayksgxt.setText(voiceRoomChairpersonDiamondFragment.getString(R.string.voiceroom_text_no_transactions));
                    adhwqgfjVarVmkneqpo.ameqpsol.setImageResource(R.mipmap.icon_empty);
                    voiceRoomDiamondsDetailsAdapter.rkepsjbu(adhwqgfjVarVmkneqpo.cmnpsoju);
                }
                voiceRoomChairpersonDiamondFragment.cmdkheqj = Integer.valueOf(((com.chad.library.adapter.base.vmkneqpo) voiceRoomDiamondsDetailsAdapter).neqsfblt.size());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vrahqpbl().rayksgxt.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        raknwepj raknwepjVarVrahqpbl = vrahqpbl();
        raknwepjVarVrahqpbl.cmnpsoju.setOnCheckedChangeListener(new com.voiceroom.ui.fragment.vmkneqpo(this, 1));
        raknwepj raknwepjVarVrahqpbl2 = vrahqpbl();
        raknwepjVarVrahqpbl2.ikhwpfjl.setOnClickListener(new cmdkheqj(this, 0));
        vrahqpbl().rayksgxt.idwesgbx = new rmdnweqx(this);
        this.irdyhqob.iramdesf(new rmdnweqx(this), vrahqpbl().ameqpsol);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(this.rmdnweqx));
        irmysgfb().ivramyku.ihpsofjb(Integer.valueOf(calendar.get(1)));
        irmysgfb().adhwqgfj.ihpsofjb(Integer.valueOf(calendar.get(2) + 1));
        irmysgfb().ikhwpfjl.ihpsofjb(Integer.valueOf(calendar.get(5)));
        vrahqpbl().ikhwpfjl.setText(irmysgfb().ivramyku.rayksgxt() + "-" + irmysgfb().adhwqgfj.rayksgxt() + "-" + irmysgfb().ikhwpfjl.rayksgxt());
        vrahqpbl().ameqpsol.setLayoutManager(new LinearLayoutManager(getContext()));
        vrahqpbl().ameqpsol.setAdapter(this.irdyhqob);
        raknwepj raknwepjVarVrahqpbl = vrahqpbl();
        com.example.common.utils.irdyhqob.vmkneqpo vmkneqpoVar = com.example.common.utils.irdyhqob.vmkneqpo;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        vmkneqpoVar.getClass();
        raknwepjVarVrahqpbl.ameqpsol.addItemDecoration(new rdynqpgu.ikhwpfjl(com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext, 10.0f), false, 2, (kotlin.jvm.internal.rmykpgbt) null));
        irmysgfb().cmdkheqj.ihpsofjb(VoiceRoomBaseEnum.DetailsFilterTypeEnum.ivramyku);
    }
}