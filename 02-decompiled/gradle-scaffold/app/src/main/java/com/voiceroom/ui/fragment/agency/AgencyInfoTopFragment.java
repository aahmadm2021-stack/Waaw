package com.voiceroom.ui.fragment.agency;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.GradientTextView;
import com.example.common.widget.MarqueeTextView;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.AgencyInfoResponse;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.AgencyInfoAgencyMemberAdapter;
import com.voiceroom.ui.viewmodel.AgencyInfoViewModel;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import kotlin.text.rachnptu;
import mdhnqpfx.ivramyku;
import rcmqpgjt.rykwepso;
import rweobxtu.ameqpsol;
import rykwsojt.idywqpfx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyInfoTopFragment extends BaseFragment<idywqpfx> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final AgencyInfoAgencyMemberAdapter irdyhqob = new AgencyInfoAgencyMemberAdapter();
    public AgencyInfoResponse vrmdykex;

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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final void ircdkpjt(AgencyInfoTopFragment agencyInfoTopFragment, int i) {
        AgencyInfoResponse agencyInfoResponse = agencyInfoTopFragment.vrmdykex;
        String id = agencyInfoResponse != null ? agencyInfoResponse.getId() : null;
        AgencyInfoResponse agencyInfoResponse2 = agencyInfoTopFragment.vrmdykex;
        String strRmykpgbt = agencyInfoResponse2 != null ? agencyInfoResponse2.rmykpgbt() : null;
        if (id == null || strRmykpgbt == null) {
            return;
        }
        ikhwqplt.vmkneqpo.vmkneqpo(id, strRmykpgbt, i, (String) null, (String) null, (String) null, 56);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_agency_info_head, (ViewGroup) null, false);
        int i = R.id.agencyMemberWithDrawalCl;
        ConstraintLayout constraintLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.agencyMemberWithDrawalCl, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.agencyMemberWithDrawalDiamond;
            TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.agencyMemberWithDrawalDiamond, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.agencyMemberWithDrawalDiamondDollar;
                TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.agencyMemberWithDrawalDiamondDollar, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.agencyMemberWithDrawalTitle;
                    if (cdhnwfbx.icdkqoxt(R.id.agencyMemberWithDrawalTitle, constraintLayoutInflate) != null) {
                        i = R.id.cl_voice_room_agency_info_agency_contract_time_remaining;
                        if (cdhnwfbx.icdkqoxt(R.id.cl_voice_room_agency_info_agency_contract_time_remaining, constraintLayoutInflate) != null) {
                            i = R.id.cl_voice_room_agency_info_agency_member;
                            ConstraintLayout constraintLayoutIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.cl_voice_room_agency_info_agency_member, constraintLayoutInflate);
                            if (constraintLayoutIcdkqoxt2 != null) {
                                i = R.id.cl_voice_room_agency_info_agency_member_room;
                                if (cdhnwfbx.icdkqoxt(R.id.cl_voice_room_agency_info_agency_member_room, constraintLayoutInflate) != null) {
                                    i = R.id.cl_voice_room_agency_info_diamond;
                                    ConstraintLayout constraintLayoutIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.cl_voice_room_agency_info_diamond, constraintLayoutInflate);
                                    if (constraintLayoutIcdkqoxt3 != null) {
                                        i = R.id.dataCl;
                                        ConstraintLayout constraintLayoutIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.dataCl, constraintLayoutInflate);
                                        if (constraintLayoutIcdkqoxt4 != null) {
                                            i = R.id.dataTitle;
                                            if (cdhnwfbx.icdkqoxt(R.id.dataTitle, constraintLayoutInflate) != null) {
                                                i = R.id.diamond;
                                                GradientTextView gradientTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.diamond, constraintLayoutInflate);
                                                if (gradientTextViewIcdkqoxt != null) {
                                                    i = R.id.diamondDollar;
                                                    GradientTextView gradientTextViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.diamondDollar, constraintLayoutInflate);
                                                    if (gradientTextViewIcdkqoxt2 != null) {
                                                        i = R.id.img_voice_room_agency_info_copy;
                                                        ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.img_voice_room_agency_info_copy, constraintLayoutInflate);
                                                        if (imageViewIcdkqoxt != null) {
                                                            i = R.id.img_voice_room_agency_info_cover;
                                                            ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.img_voice_room_agency_info_cover, constraintLayoutInflate);
                                                            if (imageViewIcdkqoxt2 != null) {
                                                                i = R.id.iv_right_arrow;
                                                                if (cdhnwfbx.icdkqoxt(R.id.iv_right_arrow, constraintLayoutInflate) != null) {
                                                                    i = R.id.masterDataLl;
                                                                    ConstraintLayout constraintLayoutIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.masterDataLl, constraintLayoutInflate);
                                                                    if (constraintLayoutIcdkqoxt5 != null) {
                                                                        i = R.id.masterDataMonthlyDiamond;
                                                                        TextView textViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.masterDataMonthlyDiamond, constraintLayoutInflate);
                                                                        if (textViewIcdkqoxt3 != null) {
                                                                            i = R.id.masterDataMonthlyDiamondLl;
                                                                            LinearLayout linearLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.masterDataMonthlyDiamondLl, constraintLayoutInflate);
                                                                            if (linearLayoutIcdkqoxt != null) {
                                                                                i = R.id.masterDataMonthlyDollar;
                                                                                TextView textViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.masterDataMonthlyDollar, constraintLayoutInflate);
                                                                                if (textViewIcdkqoxt4 != null) {
                                                                                    i = R.id.masterDataMonthlyIncome;
                                                                                    TextView textViewIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.masterDataMonthlyIncome, constraintLayoutInflate);
                                                                                    if (textViewIcdkqoxt5 != null) {
                                                                                        i = R.id.masterDataMonthlyIncomeDollar;
                                                                                        TextView textViewIcdkqoxt6 = cdhnwfbx.icdkqoxt(R.id.masterDataMonthlyIncomeDollar, constraintLayoutInflate);
                                                                                        if (textViewIcdkqoxt6 != null) {
                                                                                            i = R.id.masterDataMonthlyIncomeLl;
                                                                                            if (cdhnwfbx.icdkqoxt(R.id.masterDataMonthlyIncomeLl, constraintLayoutInflate) != null) {
                                                                                                i = R.id.masterDataTotalDiamond;
                                                                                                TextView textViewIcdkqoxt7 = cdhnwfbx.icdkqoxt(R.id.masterDataTotalDiamond, constraintLayoutInflate);
                                                                                                if (textViewIcdkqoxt7 != null) {
                                                                                                    i = R.id.masterDataTotalDiamondLl;
                                                                                                    if (cdhnwfbx.icdkqoxt(R.id.masterDataTotalDiamondLl, constraintLayoutInflate) != null) {
                                                                                                        i = R.id.masterDataTotalDollar;
                                                                                                        TextView textViewIcdkqoxt8 = cdhnwfbx.icdkqoxt(R.id.masterDataTotalDollar, constraintLayoutInflate);
                                                                                                        if (textViewIcdkqoxt8 != null) {
                                                                                                            i = R.id.masterDataTotalIncome;
                                                                                                            TextView textViewIcdkqoxt9 = cdhnwfbx.icdkqoxt(R.id.masterDataTotalIncome, constraintLayoutInflate);
                                                                                                            if (textViewIcdkqoxt9 != null) {
                                                                                                                i = R.id.masterDataTotalIncomeDollar;
                                                                                                                TextView textViewIcdkqoxt10 = cdhnwfbx.icdkqoxt(R.id.masterDataTotalIncomeDollar, constraintLayoutInflate);
                                                                                                                if (textViewIcdkqoxt10 != null) {
                                                                                                                    i = R.id.masterDataTotalIncomeLl;
                                                                                                                    if (cdhnwfbx.icdkqoxt(R.id.masterDataTotalIncomeLl, constraintLayoutInflate) != null) {
                                                                                                                        i = R.id.memberDataActiveDays;
                                                                                                                        TextView textViewIcdkqoxt11 = cdhnwfbx.icdkqoxt(R.id.memberDataActiveDays, constraintLayoutInflate);
                                                                                                                        if (textViewIcdkqoxt11 != null) {
                                                                                                                            i = R.id.memberDataActiveDaysLl;
                                                                                                                            LinearLayout linearLayoutIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.memberDataActiveDaysLl, constraintLayoutInflate);
                                                                                                                            if (linearLayoutIcdkqoxt2 != null) {
                                                                                                                                i = R.id.memberDataLl;
                                                                                                                                ConstraintLayout constraintLayoutIcdkqoxt6 = cdhnwfbx.icdkqoxt(R.id.memberDataLl, constraintLayoutInflate);
                                                                                                                                if (constraintLayoutIcdkqoxt6 != null) {
                                                                                                                                    i = R.id.memberDataMonthlyDiamond;
                                                                                                                                    TextView textViewIcdkqoxt12 = cdhnwfbx.icdkqoxt(R.id.memberDataMonthlyDiamond, constraintLayoutInflate);
                                                                                                                                    if (textViewIcdkqoxt12 != null) {
                                                                                                                                        i = R.id.memberDataMonthlyDiamondDollar;
                                                                                                                                        TextView textViewIcdkqoxt13 = cdhnwfbx.icdkqoxt(R.id.memberDataMonthlyDiamondDollar, constraintLayoutInflate);
                                                                                                                                        if (textViewIcdkqoxt13 != null) {
                                                                                                                                            i = R.id.memberDataMonthlyDiamondLl;
                                                                                                                                            if (cdhnwfbx.icdkqoxt(R.id.memberDataMonthlyDiamondLl, constraintLayoutInflate) != null) {
                                                                                                                                                i = R.id.memberDataTodayDiamond;
                                                                                                                                                TextView textViewIcdkqoxt14 = cdhnwfbx.icdkqoxt(R.id.memberDataTodayDiamond, constraintLayoutInflate);
                                                                                                                                                if (textViewIcdkqoxt14 != null) {
                                                                                                                                                    i = R.id.memberDataTodayDiamondDollar;
                                                                                                                                                    TextView textViewIcdkqoxt15 = cdhnwfbx.icdkqoxt(R.id.memberDataTodayDiamondDollar, constraintLayoutInflate);
                                                                                                                                                    if (textViewIcdkqoxt15 != null) {
                                                                                                                                                        i = R.id.memberDataTodayDiamondLl;
                                                                                                                                                        LinearLayout linearLayoutIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.memberDataTodayDiamondLl, constraintLayoutInflate);
                                                                                                                                                        if (linearLayoutIcdkqoxt3 != null) {
                                                                                                                                                            i = R.id.memberDataTotalDiamond;
                                                                                                                                                            TextView textViewIcdkqoxt16 = cdhnwfbx.icdkqoxt(R.id.memberDataTotalDiamond, constraintLayoutInflate);
                                                                                                                                                            if (textViewIcdkqoxt16 != null) {
                                                                                                                                                                i = R.id.memberDataTotalDiamondDollar;
                                                                                                                                                                TextView textViewIcdkqoxt17 = cdhnwfbx.icdkqoxt(R.id.memberDataTotalDiamondDollar, constraintLayoutInflate);
                                                                                                                                                                if (textViewIcdkqoxt17 != null) {
                                                                                                                                                                    i = R.id.memberDataTotalDiamondLl;
                                                                                                                                                                    LinearLayout linearLayoutIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.memberDataTotalDiamondLl, constraintLayoutInflate);
                                                                                                                                                                    if (linearLayoutIcdkqoxt4 != null) {
                                                                                                                                                                        i = R.id.memberNumber;
                                                                                                                                                                        TextView textViewIcdkqoxt18 = cdhnwfbx.icdkqoxt(R.id.memberNumber, constraintLayoutInflate);
                                                                                                                                                                        if (textViewIcdkqoxt18 != null) {
                                                                                                                                                                            i = R.id.rv_voice_room_agency_info_member;
                                                                                                                                                                            RecyclerView recyclerViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.rv_voice_room_agency_info_member, constraintLayoutInflate);
                                                                                                                                                                            if (recyclerViewIcdkqoxt != null) {
                                                                                                                                                                                i = R.id.tv_expire_time_title;
                                                                                                                                                                                if (cdhnwfbx.icdkqoxt(R.id.tv_expire_time_title, constraintLayoutInflate) != null) {
                                                                                                                                                                                    i = R.id.tv_voice_room_agency_info_agency_contract_time_remaining;
                                                                                                                                                                                    if (cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_info_agency_contract_time_remaining, constraintLayoutInflate) != null) {
                                                                                                                                                                                        i = R.id.tv_voice_room_agency_info_agency_room;
                                                                                                                                                                                        if (cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_info_agency_room, constraintLayoutInflate) != null) {
                                                                                                                                                                                            i = R.id.tv_voice_room_agency_info_des;
                                                                                                                                                                                            TextView textViewIcdkqoxt19 = cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_info_des, constraintLayoutInflate);
                                                                                                                                                                                            if (textViewIcdkqoxt19 != null) {
                                                                                                                                                                                                i = R.id.tv_voice_room_agency_info_diamond_tip;
                                                                                                                                                                                                if (cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_info_diamond_tip, constraintLayoutInflate) != null) {
                                                                                                                                                                                                    i = R.id.tv_voice_room_agency_info_id;
                                                                                                                                                                                                    TextView textViewIcdkqoxt20 = cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_info_id, constraintLayoutInflate);
                                                                                                                                                                                                    if (textViewIcdkqoxt20 != null) {
                                                                                                                                                                                                        i = R.id.tv_voice_room_agency_info_member;
                                                                                                                                                                                                        if (cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_info_member, constraintLayoutInflate) != null) {
                                                                                                                                                                                                            i = R.id.tv_voice_room_agency_info_name;
                                                                                                                                                                                                            MarqueeTextView marqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_info_name, constraintLayoutInflate);
                                                                                                                                                                                                            if (marqueeTextViewIcdkqoxt != null) {
                                                                                                                                                                                                                i = R.id.tv_voice_room_agency_owner_user_id;
                                                                                                                                                                                                                TextView textViewIcdkqoxt21 = cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_owner_user_id, constraintLayoutInflate);
                                                                                                                                                                                                                if (textViewIcdkqoxt21 != null) {
                                                                                                                                                                                                                    i = R.id.vDiamond;
                                                                                                                                                                                                                    View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.vDiamond, constraintLayoutInflate);
                                                                                                                                                                                                                    if (viewIcdkqoxt != null) {
                                                                                                                                                                                                                        i = R.id.vDollar;
                                                                                                                                                                                                                        View viewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.vDollar, constraintLayoutInflate);
                                                                                                                                                                                                                        if (viewIcdkqoxt2 != null) {
                                                                                                                                                                                                                            i = R.id.voiceroomMarqueetextview;
                                                                                                                                                                                                                            if (cdhnwfbx.icdkqoxt(R.id.voiceroomMarqueetextview, constraintLayoutInflate) != null) {
                                                                                                                                                                                                                                i = R.id.voiceroomMarqueetextview2;
                                                                                                                                                                                                                                if (cdhnwfbx.icdkqoxt(R.id.voiceroomMarqueetextview2, constraintLayoutInflate) != null) {
                                                                                                                                                                                                                                    i = R.id.voiceroomMarqueetextview3;
                                                                                                                                                                                                                                    if (cdhnwfbx.icdkqoxt(R.id.voiceroomMarqueetextview3, constraintLayoutInflate) != null) {
                                                                                                                                                                                                                                        i = R.id.voiceroomMarqueetextview4;
                                                                                                                                                                                                                                        if (cdhnwfbx.icdkqoxt(R.id.voiceroomMarqueetextview4, constraintLayoutInflate) != null) {
                                                                                                                                                                                                                                            return new idywqpfx(constraintLayoutInflate, constraintLayoutIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, constraintLayoutIcdkqoxt2, constraintLayoutIcdkqoxt3, constraintLayoutIcdkqoxt4, gradientTextViewIcdkqoxt, gradientTextViewIcdkqoxt2, imageViewIcdkqoxt, imageViewIcdkqoxt2, constraintLayoutIcdkqoxt5, textViewIcdkqoxt3, linearLayoutIcdkqoxt, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, textViewIcdkqoxt7, textViewIcdkqoxt8, textViewIcdkqoxt9, textViewIcdkqoxt10, textViewIcdkqoxt11, linearLayoutIcdkqoxt2, constraintLayoutIcdkqoxt6, textViewIcdkqoxt12, textViewIcdkqoxt13, textViewIcdkqoxt14, textViewIcdkqoxt15, linearLayoutIcdkqoxt3, textViewIcdkqoxt16, textViewIcdkqoxt17, linearLayoutIcdkqoxt4, textViewIcdkqoxt18, recyclerViewIcdkqoxt, textViewIcdkqoxt19, textViewIcdkqoxt20, marqueeTextViewIcdkqoxt, textViewIcdkqoxt21, viewIcdkqoxt, viewIcdkqoxt2);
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

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((AgencyInfoViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<AgencyInfoResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyInfoResponse agencyInfoResponse) {
                String strAdhwqgfj;
                AgencyInfoResponse agencyInfoResponse2 = agencyInfoResponse;
                AgencyInfoTopFragment agencyInfoTopFragment = this.rayksgxt;
                agencyInfoTopFragment.vrmdykex = agencyInfoResponse2;
                rachnptu.rmdnweqx(agencyInfoResponse2 != null ? agencyInfoResponse2.rmykpgbt() : null, "NORMAL", false);
                boolean zRmdnweqx = rachnptu.rmdnweqx(agencyInfoResponse2 != null ? agencyInfoResponse2.rmykpgbt() : null, "MASTER", false);
                float f = 72;
                myweqsfj.cmdkheqj(agencyInfoTopFragment.vrahqpbl().rmdnweqx, agencyInfoResponse2 != null ? agencyInfoResponse2.cmnpsoju() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                idywqpfx idywqpfxVarVrahqpbl = agencyInfoTopFragment.vrahqpbl();
                String strRayksgxt = StringExtKt.rayksgxt(R.string.text_id_format);
                String id = agencyInfoResponse2 != null ? agencyInfoResponse2.getId() : null;
                int i = ivramyku.vmkneqpo;
                Locale locale = Locale.CHINA;
                idywqpfxVarVrahqpbl.cmykqsjt.setText(String.format(locale, strRayksgxt, new Object[]{id}));
                agencyInfoTopFragment.vrahqpbl().irayejlu.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.getName() : null);
                idywqpfx idywqpfxVarVrahqpbl2 = agencyInfoTopFragment.vrahqpbl();
                String strRayksgxt2 = StringExtKt.rayksgxt(R.string.voiceroom_text_user_id_format);
                UserBean.rayksgxt.getClass();
                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                idywqpfxVarVrahqpbl2.rcwepsjb.setText(String.format(locale, strRayksgxt2, new Object[]{userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null}));
                agencyInfoTopFragment.vrahqpbl().ivknsgbu.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.getIntroduce() : null);
                agencyInfoTopFragment.vrahqpbl().vrmdykex.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.ameqpsol() : null);
                agencyInfoTopFragment.vrahqpbl().irdyhqob.setText(ivdykwfb.cmnpsoju.irdyhqob(agencyInfoResponse2 != null ? agencyInfoResponse2.rayksgxt() : null, "$"));
                hnqsgjbt.adhwqgfj(agencyInfoTopFragment.vrahqpbl().rmykpgbt, zRmdnweqx);
                agencyInfoTopFragment.vrahqpbl().ircmdwst.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.rachnptu() : null);
                agencyInfoTopFragment.vrahqpbl().rcmdsgjl.setText(String.valueOf(agencyInfoResponse2 != null ? agencyInfoResponse2.ircmdwst() : null));
                agencyInfoTopFragment.vrahqpbl().ihpsofjb.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.cmdkheqj() : null);
                agencyInfoTopFragment.vrahqpbl().vryhnwqf.setText(String.valueOf(agencyInfoResponse2 != null ? agencyInfoResponse2.rmdnweqx() : null));
                agencyInfoTopFragment.vrahqpbl().myweqsfj.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.vryhnwqf() : null);
                agencyInfoTopFragment.vrahqpbl().icdkqoxt.setText(String.valueOf(agencyInfoResponse2 != null ? agencyInfoResponse2.cdhnwfbx() : null));
                agencyInfoTopFragment.vrahqpbl().cdhnwfbx.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.vrmdykex() : null);
                agencyInfoTopFragment.vrahqpbl().rachnptu.setText(String.valueOf(agencyInfoResponse2 != null ? agencyInfoResponse2.irdyhqob() : null));
                hnqsgjbt.adhwqgfj(agencyInfoTopFragment.vrahqpbl().rkepsjbu, !zRmdnweqx);
                agencyInfoTopFragment.vrahqpbl().akwqpsfx.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.ihpsofjb() : null);
                agencyInfoTopFragment.vrahqpbl().imynwpfb.setText(String.valueOf(agencyInfoResponse2 != null ? agencyInfoResponse2.vrdkhpbx() : null));
                agencyInfoTopFragment.vrahqpbl().rweobxtu.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.cmdkheqj() : null);
                agencyInfoTopFragment.vrahqpbl().neqsfblt.setText(String.valueOf(agencyInfoResponse2 != null ? agencyInfoResponse2.rmdnweqx() : null));
                agencyInfoTopFragment.vrahqpbl().iramdesf.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.rachnptu() : null);
                agencyInfoTopFragment.vrahqpbl().idynwqps.setText(String.valueOf(agencyInfoResponse2 != null ? agencyInfoResponse2.ircmdwst() : null));
                agencyInfoTopFragment.vrahqpbl().rmkwqpsb.setText(String.format(StringExtKt.rayksgxt(R.string.voiceroom_agency_data_member_active_days_count), Arrays.copyOf(new Object[]{agencyInfoResponse2 != null ? agencyInfoResponse2.vmkneqpo() : null}, 1)));
                agencyInfoTopFragment.vrahqpbl().irneqjbt.setText(ameqpsol.irdyhqob("(", agencyInfoResponse2 != null ? agencyInfoResponse2.ivramyku() : null, ")"));
                hnqsgjbt.adhwqgfj(agencyInfoTopFragment.vrahqpbl().cmnpsoju, zRmdnweqx);
                if (zRmdnweqx && agencyInfoResponse2 != null && (strAdhwqgfj = agencyInfoResponse2.adhwqgfj()) != null) {
                    agencyInfoTopFragment.vrahqpbl().ameqpsol.setText(strAdhwqgfj);
                    agencyInfoTopFragment.vrahqpbl().rayksgxt.setText(String.valueOf(agencyInfoResponse2.ikhwpfjl()));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((AgencyInfoViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new rmykpgbt<List<? extends rykwepso>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends rykwepso> list) {
                this.rayksgxt.irdyhqob.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmdkheqj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$initListener$1
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String id;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                UserBean.rayksgxt.getClass();
                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                if (userBeanAmeqpsol != null && (id = userBeanAmeqpsol.getId()) != null) {
                    StringExtKt.cmnpsoju(id);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyInfoTopFragment.ircdkpjt(this.rayksgxt, 2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().vmnepjlt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyInfoTopFragment.ircdkpjt(this.rayksgxt, 0);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().imykhjxu, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyInfoTopFragment.ircdkpjt(this.rayksgxt, 0);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ivhgbltu, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyInfoTopFragment.ircdkpjt(this.rayksgxt, 0);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().vrdkhpbx, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyInfoTopFragment.ircdkpjt(this.rayksgxt, 1);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyInfoTopFragment.ircdkpjt(this.rayksgxt, 1);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$initListener$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String id;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyInfoResponse agencyInfoResponse = this.rayksgxt.vrmdykex;
                if (agencyInfoResponse != null && (id = agencyInfoResponse.getId()) != null) {
                    vrmdykex.vrdkhpbx("/module_voiceroom/activity/agent_member_withdraw_record", "agencyId", id);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.AgencyInfoTopFragment$initListener$9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyInfoTopFragment agencyInfoTopFragment = this.rayksgxt;
                AgencyInfoResponse agencyInfoResponse = agencyInfoTopFragment.vrmdykex;
                if (agencyInfoResponse != null && agencyInfoResponse.getId() != null) {
                    AgencyInfoResponse agencyInfoResponse2 = agencyInfoTopFragment.vrmdykex;
                    String id = agencyInfoResponse2 != null ? agencyInfoResponse2.getId() : null;
                    AgencyInfoResponse agencyInfoResponse3 = agencyInfoTopFragment.vrmdykex;
                    vrmdykex.vryhnwqf("/module_voiceroom/activity/agency_members_list", "agencyId", id, "role", agencyInfoResponse3 != null ? agencyInfoResponse3.rmykpgbt() : null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).irdyhqob = new ikhwpfjl(this, 16);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        idywqpfx idywqpfxVarVrahqpbl = vrahqpbl();
        idywqpfxVarVrahqpbl.keqpflxu.setLayoutManager(new GridLayoutManager(requireContext(), 6));
        vrahqpbl().keqpflxu.setAdapter(this.irdyhqob);
    }
}