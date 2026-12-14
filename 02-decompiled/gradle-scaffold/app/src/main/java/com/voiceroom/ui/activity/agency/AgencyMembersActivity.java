package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.GradientMarqueeTextView;
import com.example.common.widget.MarqueeTextView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.agency.AgencyMembersItemAdapter;
import com.voiceroom.ui.viewmodel.agency.AgencyMembersViewModel;
import dykhpgtu.vdwqojbx;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.cdhnwfbx;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.rachnptu;
import kotlin.text.rcmdsgjl;
import rcmqpgjt.imynwpfb;
import rcmqpgjt.rykwepso;
import rykwsojt.akwqpsfx;
import rykwsojt.iamhqsgx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyMembersActivity extends BaseActivity<akwqpsfx> implements View.OnClickListener {
    public static final /* synthetic */ int rachnptu = 0;
    public iamhqsgx cdhnwfbx;
    public AgencyMembersItemAdapter cmdkheqj;
    public com.voiceroom.ui.dialog.agency.ameqpsol ihpsofjb;
    public AgencyMembersItemAdapter irdyhqob;
    public String rmdnweqx;
    public Integer rmykpgbt = 0;
    public String vrdkhpbx;
    public final ViewModelLazy vrmdykex;
    public com.example.common.basemvp.dialog.vrmdykex vryhnwqf;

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

    public AgencyMembersActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(AgencyMembersViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$special$$inlined$viewModels$default$3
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

    /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
    public static final void dkqsgfxu(int i, AgencyMembersActivity agencyMembersActivity, String str, rykwepso rykwepsoVar) {
        String string;
        String str2;
        String strIkhwpfjl;
        String strIkhwpfjl2;
        if (agencyMembersActivity.vryhnwqf == null) {
            agencyMembersActivity.vryhnwqf = new com.example.common.basemvp.dialog.vrmdykex(agencyMembersActivity, -1);
        }
        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = agencyMembersActivity.vryhnwqf;
        if (vrmdykexVar != null) {
            vrmdykexVar.irdyhqob = new adhwqgfj(i, agencyMembersActivity, str, rykwepsoVar);
        }
        if (rachnptu.rmdnweqx(str, "REMOVE", false)) {
            string = agencyMembersActivity.getString(R.string.voiceroom_text_move_out_of_the_guild);
            String string2 = agencyMembersActivity.getString(R.string.voiceroom_text_move_out_of_the_guild_tip);
            String strAdhwqgfj = rykwepsoVar != null ? rykwepsoVar.adhwqgfj() : null;
            int i2 = mdhnqpfx.ivramyku.vmkneqpo;
            str2 = String.format(Locale.CHINA, string2, new Object[]{strAdhwqgfj});
        } else if (rachnptu.rmdnweqx(str, "OPERATE", false)) {
            if (rykwepsoVar != null && (strIkhwpfjl2 = rykwepsoVar.ikhwpfjl()) != null && strIkhwpfjl2.equals("NORMAL")) {
                string = agencyMembersActivity.getString(R.string.voiceroom_text_become_administrator);
                String string3 = agencyMembersActivity.getString(R.string.voiceroom_text_become_administrator_tip);
                Object[] objArr = {rykwepsoVar.adhwqgfj()};
                int i3 = mdhnqpfx.ivramyku.vmkneqpo;
                str2 = String.format(Locale.CHINA, string3, objArr);
            } else if (rykwepsoVar == null || (strIkhwpfjl = rykwepsoVar.ikhwpfjl()) == null || !strIkhwpfjl.equals("MANAGER")) {
                string = null;
                str2 = null;
            } else {
                string = agencyMembersActivity.getString(R.string.voiceroom_text_cancel_administrator);
                String string4 = agencyMembersActivity.getString(R.string.voiceroom_text_cancel_administrator_tip);
                Object[] objArr2 = {rykwepsoVar.adhwqgfj()};
                int i4 = mdhnqpfx.ivramyku.vmkneqpo;
                str2 = String.format(Locale.CHINA, string4, objArr2);
            }
        } else if (rachnptu.rmdnweqx(str, "REMOVE_MEMBER", false)) {
            string = agencyMembersActivity.getString(R.string.voiceroom_agency_remove_from_agency);
            String string5 = agencyMembersActivity.getString(R.string.voiceroom_text_move_out_of_the_guild_tip);
            String strAdhwqgfj2 = rykwepsoVar != null ? rykwepsoVar.adhwqgfj() : null;
            int i5 = mdhnqpfx.ivramyku.vmkneqpo;
            str2 = String.format(Locale.CHINA, string5, new Object[]{strAdhwqgfj2});
        } else {
            string = null;
            str2 = null;
        }
        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = agencyMembersActivity.vryhnwqf;
        if (vrmdykexVar2 != null) {
            vrmdykexVar2.irdyhqob(string);
        }
        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar3 = agencyMembersActivity.vryhnwqf;
        if (vrmdykexVar3 != null) {
            String strAdhwqgfj3 = rykwepsoVar != null ? rykwepsoVar.adhwqgfj() : null;
            if (str2 != null && str2.length() != 0 && strAdhwqgfj3 != null && strAdhwqgfj3.length() != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                int iRweobxtu = rcmdsgjl.rweobxtu(str2, strAdhwqgfj3, 0, false, 6);
                int length = strAdhwqgfj3.length() + iRweobxtu;
                adkhejbu.vmkneqpo.rayksgxt.getClass();
                spannableStringBuilder.setSpan(new ForegroundColorSpan(com.example.common.utils.rayksgxt.vmkneqpo(R.color.theme_color, adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo())), iRweobxtu, length, 33);
                ((akeqsjxt.cmdkheqj) ((com.example.common.basemvp.dialog.ivramyku) vrmdykexVar3).adhwqgfj).ikhwpfjl.setText(spannableStringBuilder);
            }
        }
        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar4 = agencyMembersActivity.vryhnwqf;
        if (vrmdykexVar4 != null) {
            vrmdykexVar4.show();
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ircdkpjt().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<rcmqpgjt.ihpsofjb, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(rcmqpgjt.ihpsofjb ihpsofjbVar) {
                rcmqpgjt.ihpsofjb ihpsofjbVar2 = ihpsofjbVar;
                String strIvramyku = ihpsofjbVar2 != null ? ihpsofjbVar2.ivramyku() : null;
                AgencyMembersActivity agencyMembersActivity = this.rayksgxt;
                boolean z = false;
                if (!rachnptu.rmdnweqx(strIvramyku, agencyMembersActivity.vrdkhpbx, false)) {
                    AgencyMembersItemAdapter agencyMembersItemAdapter = agencyMembersActivity.irdyhqob;
                    if (agencyMembersItemAdapter != null) {
                        String str = agencyMembersActivity.vrdkhpbx;
                        agencyMembersItemAdapter.iramdesf = !(str != null && str.equals("NORMAL"));
                        agencyMembersItemAdapter.notifyDataSetChanged();
                    }
                    AgencyMembersItemAdapter agencyMembersItemAdapter2 = agencyMembersActivity.cmdkheqj;
                    if (agencyMembersItemAdapter2 != null) {
                        String str2 = agencyMembersActivity.vrdkhpbx;
                        if (str2 != null && str2.equals("MASTER")) {
                            z = true;
                        }
                        agencyMembersItemAdapter2.iramdesf = z;
                        agencyMembersItemAdapter2.notifyDataSetChanged();
                    }
                }
                agencyMembersActivity.vrdkhpbx = ihpsofjbVar2 != null ? ihpsofjbVar2.ivramyku() : null;
                iamhqsgx iamhqsgxVar = agencyMembersActivity.cdhnwfbx;
                if (iamhqsgxVar == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                    throw null;
                }
                iamhqsgxVar.ikhwpfjl.setText(ihpsofjbVar2 != null ? ihpsofjbVar2.ameqpsol() : null);
                iamhqsgx iamhqsgxVar2 = agencyMembersActivity.cdhnwfbx;
                if (iamhqsgxVar2 != null) {
                    iamhqsgxVar2.irdyhqob.setText(ihpsofjbVar2 != null ? ihpsofjbVar2.rayksgxt() : null);
                    return cdhnwfbx.vmkneqpo;
                }
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                throw null;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends rykwepso>, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(List<? extends rykwepso> list) throws NullPointerException {
                AgencyMembersItemAdapter agencyMembersItemAdapter;
                List list2;
                List<? extends rykwepso> list3 = list;
                AgencyMembersActivity agencyMembersActivity = this.rayksgxt;
                Integer num = agencyMembersActivity.rmykpgbt;
                if (num != null && num.intValue() == 0) {
                    AgencyMembersItemAdapter agencyMembersItemAdapter2 = agencyMembersActivity.irdyhqob;
                    if (agencyMembersItemAdapter2 != null) {
                        agencyMembersItemAdapter2.vmnepjlt(list3);
                    }
                } else if (list3 != null && (agencyMembersItemAdapter = agencyMembersActivity.irdyhqob) != null) {
                    agencyMembersItemAdapter.ameqpsol((Collection) list3);
                }
                AgencyMembersItemAdapter agencyMembersItemAdapter3 = agencyMembersActivity.irdyhqob;
                Integer numValueOf = null;
                if ((agencyMembersItemAdapter3 != null ? ((com.chad.library.adapter.base.vmkneqpo) agencyMembersItemAdapter3).myweqsfj : null) == null) {
                    ConstraintLayout constraintLayoutInflate = agencyMembersActivity.getLayoutInflater().inflate(R.layout.voiceroom_empty_no_agency_members, agencyMembersActivity.adynwesg().ameqpsol, false);
                    int i = R.id.img_voice_room_no_admin_members;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_no_admin_members, constraintLayoutInflate) != null) {
                        i = R.id.line;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.line, constraintLayoutInflate) != null) {
                            i = R.id.tv_voice_room_no_admin_members;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_no_admin_members, constraintLayoutInflate) != null) {
                                ConstraintLayout constraintLayout = constraintLayoutInflate;
                                AgencyMembersItemAdapter agencyMembersItemAdapter4 = agencyMembersActivity.irdyhqob;
                                if (agencyMembersItemAdapter4 != null) {
                                    agencyMembersItemAdapter4.rkepsjbu(constraintLayout);
                                }
                            }
                        }
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
                }
                AgencyMembersItemAdapter agencyMembersItemAdapter5 = agencyMembersActivity.irdyhqob;
                if (agencyMembersItemAdapter5 != null && (list2 = ((com.chad.library.adapter.base.vmkneqpo) agencyMembersItemAdapter5).neqsfblt) != null) {
                    numValueOf = Integer.valueOf(list2.size());
                }
                agencyMembersActivity.rmykpgbt = numValueOf;
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<rykwepso, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(rykwepso rykwepsoVar) {
                String strRmdnweqx;
                String strAmeqpsol;
                String strRayksgxt;
                rykwepso rykwepsoVar2 = rykwepsoVar;
                final AgencyMembersActivity agencyMembersActivity = this.rayksgxt;
                agencyMembersActivity.rmykpgbt = 0;
                agencyMembersActivity.ircdkpjt().ivramyku(new irckwqgf.rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$initData$3.1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final cdhnwfbx invoke(Boolean bool) {
                        boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE);
                        AgencyMembersActivity agencyMembersActivity2 = agencyMembersActivity;
                        if (zVmkneqpo) {
                            AgencyMembersItemAdapter agencyMembersItemAdapter = agencyMembersActivity2.irdyhqob;
                            if (agencyMembersItemAdapter != null) {
                                agencyMembersItemAdapter.rachnptu();
                            }
                        } else {
                            AgencyMembersItemAdapter agencyMembersItemAdapter2 = agencyMembersActivity2.irdyhqob;
                            if (agencyMembersItemAdapter2 != null) {
                                agencyMembersItemAdapter2.ircmdwst(true);
                            }
                        }
                        return cdhnwfbx.vmkneqpo;
                    }
                }, agencyMembersActivity.rmykpgbt, agencyMembersActivity.rmdnweqx);
                iamhqsgx iamhqsgxVar = agencyMembersActivity.cdhnwfbx;
                if (iamhqsgxVar == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                    throw null;
                }
                float f = 48;
                myweqsfj.cmdkheqj(iamhqsgxVar.ameqpsol, rykwepsoVar2 != null ? rykwepsoVar2.cmnpsoju() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                iamhqsgx iamhqsgxVar2 = agencyMembersActivity.cdhnwfbx;
                if (iamhqsgxVar2 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                    throw null;
                }
                MarqueeTextView marqueeTextView = iamhqsgxVar2.vrdkhpbx;
                if (rykwepsoVar2 == null || (strAmeqpsol = rykwepsoVar2.ameqpsol()) == null || strAmeqpsol.length() <= 0) {
                    marqueeTextView.setVisibility(8);
                } else {
                    marqueeTextView.setVisibility(0);
                    String strAmeqpsol2 = rykwepsoVar2.ameqpsol();
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strAmeqpsol2, "YES")) {
                        String strIrdyhqob = rykwepsoVar2.irdyhqob();
                        if (strIrdyhqob == null || strIrdyhqob.length() <= 0) {
                            strRayksgxt = StringExtKt.rayksgxt(R.string.voiceroom_withdraw_salary_member_list_not_set_tip);
                        } else {
                            String strIrdyhqob2 = rykwepsoVar2.irdyhqob();
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIrdyhqob2, "SELF_COLLECT")) {
                                strRayksgxt = StringExtKt.rayksgxt(R.string.voiceroom_withdraw_salary_myself);
                            } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIrdyhqob2, "GUILD_MASTER_COLLECT")) {
                                strRayksgxt = StringExtKt.rayksgxt(R.string.voiceroom_withdraw_salary_agency_president);
                            } else {
                                strRayksgxt = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIrdyhqob2, "AUTO_EXCHANGE_GOLD") ? StringExtKt.rayksgxt(R.string.voiceroom_withdraw_salary_auto_convert_gold) : StringExtKt.rayksgxt(R.string.voiceroom_withdraw_salary_member_list_not_set_tip);
                            }
                        }
                        marqueeTextView.setText(strRayksgxt);
                    } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strAmeqpsol2, "NO")) {
                        StringExtKt.rayksgxt(R.string.voiceroom_withdraw_salary_member_list_not_set_tip);
                    }
                }
                iamhqsgx iamhqsgxVar3 = agencyMembersActivity.cdhnwfbx;
                if (iamhqsgxVar3 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                    throw null;
                }
                iamhqsgxVar3.ihpsofjb.setText(rykwepsoVar2 != null ? rykwepsoVar2.adhwqgfj() : null);
                if (rykwepsoVar2 != null && (strRmdnweqx = rykwepsoVar2.rmdnweqx()) != null) {
                    iamhqsgx iamhqsgxVar4 = agencyMembersActivity.cdhnwfbx;
                    if (iamhqsgxVar4 == null) {
                        kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                        throw null;
                    }
                    hnqsgjbt.rayksgxt(iamhqsgxVar4.ihpsofjb, strRmdnweqx, R.color.color_white);
                }
                iamhqsgx iamhqsgxVar5 = agencyMembersActivity.cdhnwfbx;
                if (iamhqsgxVar5 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                    throw null;
                }
                iamhqsgxVar5.cmdkheqj.setEnabled(rachnptu.rmdnweqx(rykwepsoVar2 != null ? rykwepsoVar2.rayksgxt() : null, "M", false));
                iamhqsgx iamhqsgxVar6 = agencyMembersActivity.cdhnwfbx;
                if (iamhqsgxVar6 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                    throw null;
                }
                iamhqsgxVar6.adhwqgfj.setText(rykwepsoVar2 != null ? rykwepsoVar2.vmkneqpo() : null);
                iamhqsgx iamhqsgxVar7 = agencyMembersActivity.cdhnwfbx;
                if (iamhqsgxVar7 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                    throw null;
                }
                iamhqsgxVar7.rmdnweqx.setVisibility(rachnptu.rmdnweqx(rykwepsoVar2 != null ? rykwepsoVar2.ivramyku() : null, "YES", false) ? 0 : 8);
                if (rachnptu.rmdnweqx(rykwepsoVar2 != null ? rykwepsoVar2.ivramyku() : null, "YES", false)) {
                    iamhqsgx iamhqsgxVar8 = agencyMembersActivity.cdhnwfbx;
                    if (iamhqsgxVar8 == null) {
                        kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                        throw null;
                    }
                    myweqsfj.ikhwpfjl(iamhqsgxVar8.rayksgxt, R.mipmap.voiceroom_list_online_member_icon_white);
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends rykwepso>, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$initData$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(List<? extends rykwepso> list) throws NullPointerException {
                List<? extends rykwepso> list2 = list;
                AgencyMembersActivity agencyMembersActivity = this.rayksgxt;
                AgencyMembersItemAdapter agencyMembersItemAdapter = agencyMembersActivity.cmdkheqj;
                if ((agencyMembersItemAdapter != null ? ((com.chad.library.adapter.base.vmkneqpo) agencyMembersItemAdapter).myweqsfj : null) == null && agencyMembersItemAdapter != null) {
                    LayoutInflater layoutInflater = agencyMembersActivity.getLayoutInflater();
                    iamhqsgx iamhqsgxVar = agencyMembersActivity.cdhnwfbx;
                    if (iamhqsgxVar == null) {
                        kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                        throw null;
                    }
                    ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_empty_no_admin_members, iamhqsgxVar.rmykpgbt, false);
                    int i = R.id.img_voice_room_no_admin_members;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_no_admin_members, constraintLayoutInflate) != null) {
                        i = R.id.line;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.line, constraintLayoutInflate) != null) {
                            i = R.id.tv_voice_room_no_admin_members;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_no_admin_members, constraintLayoutInflate) != null) {
                                agencyMembersItemAdapter.rkepsjbu(constraintLayoutInflate);
                            }
                        }
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
                }
                AgencyMembersItemAdapter agencyMembersItemAdapter2 = agencyMembersActivity.cmdkheqj;
                if (agencyMembersItemAdapter2 != null) {
                    agencyMembersItemAdapter2.vmnepjlt(list2);
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<AgencyMembersViewModel.vmkneqpo, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$initData$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(AgencyMembersViewModel.vmkneqpo vmkneqpoVar) {
                Integer numCmnpsoju;
                List list;
                rykwepso rykwepsoVar;
                Integer numCmnpsoju2;
                AgencyMembersViewModel.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                AgencyMembersActivity agencyMembersActivity = this.rayksgxt;
                agencyMembersActivity.rmykpgbt(false);
                mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_successful_operation));
                if (!rachnptu.rmdnweqx(vmkneqpoVar2 != null ? vmkneqpoVar2.vmkneqpo() : null, "REMOVE", false)) {
                    if (rachnptu.rmdnweqx(vmkneqpoVar2 != null ? vmkneqpoVar2.vmkneqpo() : null, "OPERATE", false) && vmkneqpoVar2 != null && (numCmnpsoju = vmkneqpoVar2.cmnpsoju()) != null) {
                        int iIntValue = numCmnpsoju.intValue();
                        AgencyMembersItemAdapter agencyMembersItemAdapter = agencyMembersActivity.cmdkheqj;
                        if (agencyMembersItemAdapter != null && (list = ((com.chad.library.adapter.base.vmkneqpo) agencyMembersItemAdapter).neqsfblt) != null && (rykwepsoVar = (rykwepso) list.get(iIntValue)) != null) {
                            rykwepsoVar.ihpsofjb("NORMAL");
                            AgencyMembersItemAdapter agencyMembersItemAdapter2 = agencyMembersActivity.irdyhqob;
                            if (agencyMembersItemAdapter2 != null) {
                                agencyMembersItemAdapter2.cmnpsoju(rykwepsoVar);
                            }
                            AgencyMembersItemAdapter agencyMembersItemAdapter3 = agencyMembersActivity.irdyhqob;
                            if (agencyMembersItemAdapter3 != null) {
                                agencyMembersItemAdapter3.ircmdwst(true);
                            }
                        }
                        AgencyMembersItemAdapter agencyMembersItemAdapter4 = agencyMembersActivity.cmdkheqj;
                        if (agencyMembersItemAdapter4 != null) {
                            agencyMembersItemAdapter4.ivhgbltu(iIntValue);
                        }
                    }
                } else if (vmkneqpoVar2 != null && (numCmnpsoju2 = vmkneqpoVar2.cmnpsoju()) != null) {
                    int iIntValue2 = numCmnpsoju2.intValue();
                    AgencyMembersItemAdapter agencyMembersItemAdapter5 = agencyMembersActivity.cmdkheqj;
                    if (agencyMembersItemAdapter5 != null) {
                        agencyMembersItemAdapter5.ivhgbltu(iIntValue2);
                    }
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().cmdkheqj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<AgencyMembersViewModel.vmkneqpo, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$initData$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(AgencyMembersViewModel.vmkneqpo vmkneqpoVar) {
                Integer numCmnpsoju;
                List list;
                rykwepso rykwepsoVar;
                Integer numCmnpsoju2;
                AgencyMembersViewModel.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                AgencyMembersActivity agencyMembersActivity = this.rayksgxt;
                agencyMembersActivity.rmykpgbt(false);
                mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_successful_operation));
                if (!rachnptu.rmdnweqx(vmkneqpoVar2 != null ? vmkneqpoVar2.vmkneqpo() : null, "REMOVE", false)) {
                    if (rachnptu.rmdnweqx(vmkneqpoVar2 != null ? vmkneqpoVar2.vmkneqpo() : null, "OPERATE", false) && vmkneqpoVar2 != null && (numCmnpsoju = vmkneqpoVar2.cmnpsoju()) != null) {
                        int iIntValue = numCmnpsoju.intValue();
                        AgencyMembersItemAdapter agencyMembersItemAdapter = agencyMembersActivity.irdyhqob;
                        if (agencyMembersItemAdapter != null && (list = ((com.chad.library.adapter.base.vmkneqpo) agencyMembersItemAdapter).neqsfblt) != null && (rykwepsoVar = (rykwepso) list.get(iIntValue)) != null) {
                            rykwepsoVar.ihpsofjb("MANAGER");
                            AgencyMembersItemAdapter agencyMembersItemAdapter2 = agencyMembersActivity.cmdkheqj;
                            if (agencyMembersItemAdapter2 != null) {
                                agencyMembersItemAdapter2.cmnpsoju(rykwepsoVar);
                            }
                            AgencyMembersItemAdapter agencyMembersItemAdapter3 = agencyMembersActivity.cmdkheqj;
                            if (agencyMembersItemAdapter3 != null) {
                                agencyMembersItemAdapter3.ircmdwst(true);
                            }
                        }
                        AgencyMembersItemAdapter agencyMembersItemAdapter4 = agencyMembersActivity.irdyhqob;
                        if (agencyMembersItemAdapter4 != null) {
                            agencyMembersItemAdapter4.ivhgbltu(iIntValue);
                        }
                    }
                } else if (vmkneqpoVar2 != null && (numCmnpsoju2 = vmkneqpoVar2.cmnpsoju()) != null) {
                    int iIntValue2 = numCmnpsoju2.intValue();
                    AgencyMembersItemAdapter agencyMembersItemAdapter5 = agencyMembersActivity.irdyhqob;
                    if (agencyMembersItemAdapter5 != null) {
                        agencyMembersItemAdapter5.ivhgbltu(iIntValue2);
                    }
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rmdnweqx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<imynwpfb, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$initData$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(imynwpfb imynwpfbVar) {
                imynwpfb imynwpfbVar2 = imynwpfbVar;
                AgencyMembersActivity agencyMembersActivity = this.rayksgxt;
                agencyMembersActivity.rmykpgbt(false);
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(agencyMembersActivity, 1);
                vrmdykexVar.adhwqgfj(imynwpfbVar2 != null ? imynwpfbVar2.cmnpsoju() : null);
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.show();
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rmykpgbt.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$initData$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                if (!bool.booleanValue()) {
                    AgencyMembersActivity agencyMembersActivity = this.rayksgxt;
                    agencyMembersActivity.adynwesg().rayksgxt.ihpsofjb(true);
                    agencyMembersActivity.ircdkpjt().rmykpgbt.ihpsofjb(Boolean.TRUE);
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        adynwesg().rayksgxt.vrmdykex();
    }

    public final AgencyMembersViewModel ircdkpjt() {
        return (AgencyMembersViewModel) this.vrmdykex.getValue();
    }

    public void onClick(View v) {
        rykwepso rykwepsoVar;
        String strCmdkheqj;
        String strIvramyku;
        rykwepso rykwepsoVar2;
        String strVrmdykex;
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(v, "v");
        int id = v.getId();
        if (id == R.id.ibBack) {
            finish();
            return;
        }
        if (id != R.id.cl_voice_room_agency_members_info) {
            if (id != R.id.img_voice_room_agency_members_avatar || (rykwepsoVar = (rykwepso) ircdkpjt().ikhwpfjl.rayksgxt()) == null || (strCmdkheqj = rykwepsoVar.cmdkheqj()) == null) {
                return;
            }
            cmpsfbxt.vrmdykex.vrdkhpbx("/module_main/activity/otherUserIfo", "userId", strCmdkheqj);
            return;
        }
        rykwepso rykwepsoVar3 = (rykwepso) ircdkpjt().ikhwpfjl.rayksgxt();
        if (rykwepsoVar3 == null || (strIvramyku = rykwepsoVar3.ivramyku()) == null || !strIvramyku.equals("YES") || (rykwepsoVar2 = (rykwepso) ircdkpjt().ikhwpfjl.rayksgxt()) == null || (strVrmdykex = rykwepsoVar2.vrmdykex()) == null) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        EnterVoiceRoomUtils.cmnpsoju(supportFragmentManager, strVrmdykex, "", (irckwqgf.vmkneqpo) null, (irckwqgf.vmkneqpo) null, 24);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_members, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.include_agency_members_title;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.include_agency_members_title, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                vdwqojbx vdwqojbxVarVmkneqpo = vdwqojbx.vmkneqpo(viewIcdkqoxt);
                int i2 = R.id.rv_voice_room_agency_members_list;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_agency_members_list, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i2 = R.id.srl_voice_room_agency_members;
                    SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_voice_room_agency_members, constraintLayoutInflate);
                    if (smartRefreshLayoutIcdkqoxt != null) {
                        return new akwqpsfx(constraintLayoutInflate, vdwqojbxVarVmkneqpo, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                    }
                }
                i = i2;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() throws NullPointerException {
        AgencyMembersItemAdapter agencyMembersItemAdapter;
        mdkepoxu(true);
        Intent intent = getIntent();
        this.rmdnweqx = intent != null ? intent.getStringExtra("agencyId") : null;
        Intent intent2 = getIntent();
        this.vrdkhpbx = intent2 != null ? intent2.getStringExtra("role") : null;
        String str = this.rmdnweqx;
        if (str == null || str.length() == 0) {
            finish();
        }
        this.ihpsofjb = new com.voiceroom.ui.dialog.agency.ameqpsol(this);
        adynwesg().cmnpsoju.ameqpsol.setText(getString(R.string.text_members));
        adynwesg().cmnpsoju.ameqpsol.setTextColor(getResources().getColor(R.color.color_voice_333333));
        adynwesg().cmnpsoju.ivramyku.setBackgroundColor(getResources().getColor(R.color.color_white));
        adynwesg().cmnpsoju.cmnpsoju.setOnClickListener(this);
        adynwesg().cmnpsoju.cmnpsoju.setColorFilter(getResources().getColor(R.color.color_voice_black));
        hnqsgjbt.adhwqgfj(adynwesg().cmnpsoju.adhwqgfj, true);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmnpsoju.adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyMembersActivity agencyMembersActivity = this.rayksgxt;
                cmpsfbxt.vrmdykex.vryhnwqf("/module_voiceroom/activity/agency_members_search", "guildId", agencyMembersActivity.rmdnweqx, "role", agencyMembersActivity.vrdkhpbx);
                return cdhnwfbx.vmkneqpo;
            }
        });
        String str2 = this.vrdkhpbx;
        this.irdyhqob = (str2 == null || !str2.equals("MASTER")) ? new AgencyMembersItemAdapter(false, this.vrdkhpbx) : new AgencyMembersItemAdapter(true, this.vrdkhpbx);
        adynwesg().ameqpsol.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().ameqpsol.setAdapter(this.irdyhqob);
        akwqpsfx akwqpsfxVarAdynwesg = adynwesg();
        int color = Color.parseColor("#0DFFFFFF");
        com.example.common.utils.irdyhqob.vmkneqpo.getClass();
        akwqpsfxVarAdynwesg.ameqpsol.addItemDecoration(new irayqsjb.vmkneqpo(color, com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(this, 8.0f), com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(this, 1.0f), Color.parseColor("#1AFFFFFF"), com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(this, 16.0f), false, 32, (kotlin.jvm.internal.rmykpgbt) null));
        AgencyMembersItemAdapter agencyMembersItemAdapter2 = this.irdyhqob;
        if (agencyMembersItemAdapter2 != null) {
            agencyMembersItemAdapter2.ivramyku(adynwesg().ameqpsol);
        }
        AgencyMembersItemAdapter agencyMembersItemAdapter3 = this.irdyhqob;
        if (agencyMembersItemAdapter3 != null) {
            ((com.chad.library.adapter.base.vmkneqpo) agencyMembersItemAdapter3).rmkwqpsb = true;
        }
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.voiceroom_agency_members_head, (ViewGroup) null, false);
        int i = R.id.cl_head;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_head, constraintLayoutInflate) != null) {
            i = R.id.cl_voice_room_agency_members_info;
            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_voice_room_agency_members_info, constraintLayoutInflate);
            if (constraintLayoutIcdkqoxt != null) {
                i = R.id.cl_voice_room_guild;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_voice_room_guild, constraintLayoutInflate) != null) {
                    i = R.id.cl_voice_room_guild_admin;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_voice_room_guild_admin, constraintLayoutInflate) != null) {
                        i = R.id.cl_voice_room_guild_members;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_voice_room_guild_members, constraintLayoutInflate) != null) {
                            i = R.id.img_voice_room_agency_members_avatar;
                            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_agency_members_avatar, constraintLayoutInflate);
                            if (imageViewIcdkqoxt != null) {
                                i = R.id.inviteMember;
                                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.inviteMember, constraintLayoutInflate);
                                if (textViewIcdkqoxt != null) {
                                    i = R.id.iv_voice_room_agency_members_in_room;
                                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_agency_members_in_room, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt2 != null) {
                                        i = R.id.linear_voice_room_agency_members_gender;
                                        LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.linear_voice_room_agency_members_gender, constraintLayoutInflate);
                                        if (linearLayoutIcdkqoxt != null) {
                                            i = R.id.linear_voice_room_agency_members_in_room;
                                            LinearLayout linearLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.linear_voice_room_agency_members_in_room, constraintLayoutInflate);
                                            if (linearLayoutIcdkqoxt2 != null) {
                                                i = R.id.rv_voice_room_agency_members_heard_admin_list;
                                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_agency_members_heard_admin_list, constraintLayoutInflate);
                                                if (recyclerViewIcdkqoxt != null) {
                                                    i = R.id.tv_voice_room_agency_members_age;
                                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_members_age, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt2 != null) {
                                                        i = R.id.tv_voice_room_agency_members_heard_admin_tip;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_members_heard_admin_tip, constraintLayoutInflate) != null) {
                                                            i = R.id.tv_voice_room_agency_members_heard_guild_master_tip;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_members_heard_guild_master_tip, constraintLayoutInflate) != null) {
                                                                i = R.id.tv_voice_room_agency_members_heard_tip;
                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_members_heard_tip, constraintLayoutInflate) != null) {
                                                                    i = R.id.tv_voice_room_agency_members_name;
                                                                    GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_members_name, constraintLayoutInflate);
                                                                    if (gradientMarqueeTextViewIcdkqoxt != null) {
                                                                        i = R.id.tv_voice_room_agency_members_number;
                                                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_members_number, constraintLayoutInflate);
                                                                        if (textViewIcdkqoxt3 != null) {
                                                                            i = R.id.tv_voice_room_agency_members_number_tip;
                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_members_number_tip, constraintLayoutInflate) != null) {
                                                                                i = R.id.tv_voice_room_agency_members_online_number;
                                                                                TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_members_online_number, constraintLayoutInflate);
                                                                                if (textViewIcdkqoxt4 != null) {
                                                                                    i = R.id.tv_voice_room_agency_members_online_number_tip;
                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_members_online_number_tip, constraintLayoutInflate) != null) {
                                                                                        i = R.id.tv_voice_room_agency_members_withdraw_style;
                                                                                        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_members_withdraw_style, constraintLayoutInflate);
                                                                                        if (marqueeTextViewIcdkqoxt != null) {
                                                                                            ConstraintLayout constraintLayout = constraintLayoutInflate;
                                                                                            this.cdhnwfbx = new iamhqsgx(constraintLayout, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, textViewIcdkqoxt, imageViewIcdkqoxt2, linearLayoutIcdkqoxt, linearLayoutIcdkqoxt2, recyclerViewIcdkqoxt, textViewIcdkqoxt2, gradientMarqueeTextViewIcdkqoxt, textViewIcdkqoxt3, textViewIcdkqoxt4, marqueeTextViewIcdkqoxt);
                                                                                            AgencyMembersItemAdapter agencyMembersItemAdapter4 = this.irdyhqob;
                                                                                            if (agencyMembersItemAdapter4 != null) {
                                                                                                agencyMembersItemAdapter4.imynwpfb(constraintLayout);
                                                                                            }
                                                                                            String str3 = this.vrdkhpbx;
                                                                                            if (str3 == null || !str3.equals("MASTER")) {
                                                                                                iamhqsgx iamhqsgxVar = this.cdhnwfbx;
                                                                                                if (iamhqsgxVar == null) {
                                                                                                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                                                                                                    throw null;
                                                                                                }
                                                                                                iamhqsgxVar.ivramyku.setVisibility(8);
                                                                                                agencyMembersItemAdapter = new AgencyMembersItemAdapter(false, this.vrdkhpbx);
                                                                                            } else {
                                                                                                iamhqsgx iamhqsgxVar2 = this.cdhnwfbx;
                                                                                                if (iamhqsgxVar2 == null) {
                                                                                                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                                                                                                    throw null;
                                                                                                }
                                                                                                iamhqsgxVar2.ivramyku.setVisibility(0);
                                                                                                agencyMembersItemAdapter = new AgencyMembersItemAdapter(true, this.vrdkhpbx);
                                                                                            }
                                                                                            this.cmdkheqj = agencyMembersItemAdapter;
                                                                                            iamhqsgx iamhqsgxVar3 = this.cdhnwfbx;
                                                                                            if (iamhqsgxVar3 == null) {
                                                                                                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                                                                                                throw null;
                                                                                            }
                                                                                            iamhqsgxVar3.rmykpgbt.setLayoutManager(new LinearLayoutManager(this));
                                                                                            iamhqsgx iamhqsgxVar4 = this.cdhnwfbx;
                                                                                            if (iamhqsgxVar4 != null) {
                                                                                                iamhqsgxVar4.rmykpgbt.setAdapter(this.cmdkheqj);
                                                                                                return;
                                                                                            } else {
                                                                                                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
                                                                                                throw null;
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        iamhqsgx iamhqsgxVar = this.cdhnwfbx;
        if (iamhqsgxVar == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
            throw null;
        }
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(iamhqsgxVar.ivramyku, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersActivity$initListener$1
            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_invite_member").navigation();
                return cdhnwfbx.vmkneqpo;
            }
        });
        iamhqsgx iamhqsgxVar2 = this.cdhnwfbx;
        if (iamhqsgxVar2 == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
            throw null;
        }
        iamhqsgxVar2.vrmdykex.setOnClickListener(this);
        iamhqsgx iamhqsgxVar3 = this.cdhnwfbx;
        if (iamhqsgxVar3 == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headBinding");
            throw null;
        }
        iamhqsgxVar3.ameqpsol.setOnClickListener(this);
        adynwesg().rayksgxt.idwesgbx = new ivramyku(this, 3);
        AgencyMembersItemAdapter agencyMembersItemAdapter = this.irdyhqob;
        if (agencyMembersItemAdapter != null) {
            ((com.chad.library.adapter.base.vmkneqpo) agencyMembersItemAdapter).rmdnweqx = new ivramyku(this, 0);
        }
        if (agencyMembersItemAdapter != null) {
            ((com.chad.library.adapter.base.vmkneqpo) agencyMembersItemAdapter).irdyhqob = new ivramyku(this, 4);
        }
        AgencyMembersItemAdapter agencyMembersItemAdapter2 = this.cmdkheqj;
        if (agencyMembersItemAdapter2 != null) {
            ((com.chad.library.adapter.base.vmkneqpo) agencyMembersItemAdapter2).rmdnweqx = new ivramyku(this, 1);
        }
        if (agencyMembersItemAdapter2 != null) {
            ((com.chad.library.adapter.base.vmkneqpo) agencyMembersItemAdapter2).irdyhqob = new ivramyku(this, 5);
        }
        if (agencyMembersItemAdapter != null) {
            agencyMembersItemAdapter.iramdesf(new ivramyku(this, 2), adynwesg().ameqpsol);
        }
    }
}