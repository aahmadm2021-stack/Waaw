package com.showroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.irdyhqob;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.RoundImageView;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.services.ServiceManager;
import com.showroom.services.dispatcher.attachment.RoomRankingChangeAttachment;
import com.showroom.ui.adapter.ShowRoomTopOnlineMemberAdapter;
import com.showroom.ui.dialog.SRMembersDialog;
import com.showroom.ui.dialog.SRRoomInfoDialog;
import com.showroom.ui.dialog.ikhwpfjl;
import com.showroom.ui.viewmodel.SRRoomInfoViewModel;
import com.youth.banner.Banner;
import dykhpgtu.vknwsglu;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;

public final class SRTopFragment extends ShowRoomBaseFragment<SRRoomInfoViewModel, vknwsglu> {
    public final ShowRoomTopOnlineMemberAdapter vrmdykex = new ShowRoomTopOnlineMemberAdapter();
    public final dhnpfblu.vmkneqpo irdyhqob = new dhnpfblu.vmkneqpo();

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt function) {
            cdhnwfbx.adhwqgfj(function, "function");
            this.vmkneqpo = (Lambda) function;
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

    public static void dyhsfjxt(SRTopFragment sRTopFragment, ProgressBar progressBar, int i) {
        progressBar.setPadding(0, 0, 0, 0);
        Drawable drawable = progressBar.getContext().getDrawable(i);
        progressBar.setIndeterminateDrawable(drawable);
        progressBar.setProgressDrawable(drawable);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_top, (ViewGroup) null, false);
        int i = R.id.ctlUserInfo;
        LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ctlUserInfo, constraintLayoutInflate);
        if (linearLayoutIcdkqoxt != null) {
            i = R.id.fl_ranking;
            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_ranking, constraintLayoutInflate);
            if (constraintLayoutIcdkqoxt != null) {
                int i2 = R.id.banner_ranking;
                Banner bannerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.banner_ranking, constraintLayoutIcdkqoxt);
                if (bannerIcdkqoxt != null) {
                    i2 = R.id.iv_ranking_list;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ranking_list, constraintLayoutIcdkqoxt) != null) {
                        i2 = R.id.iv_ranking_list_fg;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ranking_list_fg, constraintLayoutIcdkqoxt);
                        if (viewIcdkqoxt != null) {
                            akeqsjxt.ameqpsol ameqpsolVar = new akeqsjxt.ameqpsol((ViewGroup) constraintLayoutIcdkqoxt, (View) bannerIcdkqoxt, viewIcdkqoxt, 4);
                            int i3 = R.id.iv_exit_room;
                            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_exit_room, constraintLayoutInflate);
                            if (imageViewIcdkqoxt != null) {
                                i3 = R.id.iv_follow;
                                ProgressBar progressBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_follow, constraintLayoutInflate);
                                if (progressBarIcdkqoxt != null) {
                                    i3 = R.id.iv_share_room;
                                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_share_room, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt2 != null) {
                                        i3 = R.id.iv_user_avatar;
                                        RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_avatar, constraintLayoutInflate);
                                        if (roundImageViewIcdkqoxt != null) {
                                            i3 = R.id.ll_top_menu;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_top_menu, constraintLayoutInflate) != null) {
                                                i3 = R.id.musicSvga;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.musicSvga, constraintLayoutInflate) != null) {
                                                    i3 = R.id.rv_online_member;
                                                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_online_member, constraintLayoutInflate);
                                                    if (recyclerViewIcdkqoxt != null) {
                                                        i3 = R.id.sbvTopSpace;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbvTopSpace, constraintLayoutInflate) != null) {
                                                            i3 = R.id.tv_music_play_status_lin;
                                                            LinearLayout linearLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_music_play_status_lin, constraintLayoutInflate);
                                                            if (linearLayoutIcdkqoxt2 != null) {
                                                                i3 = R.id.tv_nickname;
                                                                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_nickname, constraintLayoutInflate);
                                                                if (marqueeTextViewIcdkqoxt != null) {
                                                                    i3 = R.id.tv_online_count;
                                                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_online_count, constraintLayoutInflate);
                                                                    if (textViewIcdkqoxt != null) {
                                                                        i3 = R.id.tv_user_id;
                                                                        MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_id, constraintLayoutInflate);
                                                                        if (marqueeTextViewIcdkqoxt2 != null) {
                                                                            return new vknwsglu(constraintLayoutInflate, linearLayoutIcdkqoxt, ameqpsolVar, imageViewIcdkqoxt, progressBarIcdkqoxt, imageViewIcdkqoxt2, roundImageViewIcdkqoxt, recyclerViewIcdkqoxt, linearLayoutIcdkqoxt2, marqueeTextViewIcdkqoxt, textViewIcdkqoxt, marqueeTextViewIcdkqoxt2);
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
                            i = i3;
                        }
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutIcdkqoxt.getResources().getResourceName(i2)));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<SRRoomInfoViewModel> irmysgfb() {
        return SRRoomInfoViewModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vknwsglu) vrahqpbl()).irdyhqob, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_showroom/dialog/floating_music");
                if (!parentFragmentManager.imykhjxu() && (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded())) {
                    Object objIrdyhqob = com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_showroom/dialog/floating_music");
                    DialogFragment dialogFragment = objIrdyhqob instanceof DialogFragment ? (DialogFragment) objIrdyhqob : null;
                    if (dialogFragment != null) {
                        dialogFragment.show(parentFragmentManager, "/module_showroom/dialog/floating_music");
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vknwsglu) vrahqpbl()).rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean zCmnpsoju = ServiceManager.vmkneqpo.cmnpsoju();
                SRTopFragment sRTopFragment = this.rayksgxt;
                if (zCmnpsoju) {
                    FragmentActivity fragmentActivityRequireActivity = sRTopFragment.requireActivity();
                    cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                    vrmdykex vrmdykexVar = new vrmdykex(fragmentActivityRequireActivity, -1);
                    vrmdykexVar.irdyhqob(sRTopFragment.getString(R.string.showroom_text_end_live));
                    vrmdykexVar.adhwqgfj(sRTopFragment.getString(R.string.showroom_text_are_you_end_live));
                    vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_Confirm));
                    vrmdykexVar.ikhwpfjl(StringExtKt.rayksgxt(R.string.text_Cancel));
                    vrmdykexVar.irdyhqob = new cmnpsoju(sRTopFragment);
                    vrmdykexVar.show();
                } else {
                    FragmentActivity fragmentActivityRequireActivity2 = sRTopFragment.requireActivity();
                    cdhnwfbx.ivramyku(fragmentActivityRequireActivity2, "requireActivity()");
                    vrmdykex vrmdykexVar2 = new vrmdykex(fragmentActivityRequireActivity2, -1);
                    vrmdykexVar2.irdyhqob(sRTopFragment.getString(R.string.text_tips));
                    vrmdykexVar2.adhwqgfj(sRTopFragment.getString(R.string.showroom_text_exit_live_room));
                    vrmdykexVar2.vrmdykex(StringExtKt.rayksgxt(R.string.text_Confirm));
                    vrmdykexVar2.ikhwpfjl(StringExtKt.rayksgxt(R.string.text_Cancel));
                    vrmdykexVar2.irdyhqob = new ameqpsol(sRTopFragment);
                    vrmdykexVar2.show();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((vknwsglu) vrahqpbl()).adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String id;
                String name;
                String strCmnpsoju;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRTopFragment sRTopFragment = this.rayksgxt;
                SRCommonRoomInfoBean sRCommonRoomInfoBeanIkhwpfjl = sRTopFragment.ircdkpjt().ikhwpfjl();
                if (sRCommonRoomInfoBeanIkhwpfjl != null && (id = sRCommonRoomInfoBeanIkhwpfjl.getId()) != null) {
                    SRCommonRoomInfoBean sRCommonRoomInfoBeanIkhwpfjl2 = sRTopFragment.ircdkpjt().ikhwpfjl();
                    String str = "";
                    if (sRCommonRoomInfoBeanIkhwpfjl2 == null || (name = sRCommonRoomInfoBeanIkhwpfjl2.getName()) == null) {
                        name = "";
                    }
                    SRCommonRoomInfoBean sRCommonRoomInfoBeanIkhwpfjl3 = sRTopFragment.ircdkpjt().ikhwpfjl();
                    if (sRCommonRoomInfoBeanIkhwpfjl3 != null && (strCmnpsoju = sRCommonRoomInfoBeanIkhwpfjl3.cmnpsoju()) != null) {
                        str = strCmnpsoju;
                    }
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/dialog/bottom_sheet_share_contact").withString("roomId", id).withString("roomName", name).withString("roomCover", str).navigation();
                    cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    FragmentManager parentFragmentManager = sRTopFragment.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    rcmdsgjl.rmdnweqx((DialogFragment) objNavigation, parentFragmentManager, "shareShowRoom");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vknwsglu) vrahqpbl()).rmdnweqx, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRMembersDialog sRMembersDialog = new SRMembersDialog();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                sRMembersDialog.vknwsglu(parentFragmentManager);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) this.vrmdykex).irdyhqob = new ikhwpfjl(this, 3);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vknwsglu) vrahqpbl()).cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRRoomInfoDialog sRRoomInfoDialog = new SRRoomInfoDialog();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                sRRoomInfoDialog.mdkepoxu(parentFragmentManager);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vknwsglu) vrahqpbl()).ameqpsol.rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String id;
                Fragment fragmentIvhgbltu;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRTopFragment sRTopFragment = this.rayksgxt;
                SRCommonRoomInfoBean sRCommonRoomInfoBeanIkhwpfjl = sRTopFragment.ircdkpjt().ikhwpfjl();
                if (sRCommonRoomInfoBeanIkhwpfjl != null && (id = sRCommonRoomInfoBeanIkhwpfjl.getId()) != null) {
                    FragmentManager parentFragmentManager = sRTopFragment.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    if (!parentFragmentManager.imykhjxu() && ((fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_showroom/dialog/ranking")) == null || !fragmentIvhgbltu.isAdded())) {
                        ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/ranking", "roomId", id, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "/module_showroom/dialog/ranking");
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        vknwsglu vknwsgluVar = (vknwsglu) vrahqpbl();
        vknwsgluVar.ivramyku.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ircdkpjt().rmdnweqx.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initView$1
            @Override // irckwqgf.rmykpgbt
            public final /* bridge */ /* synthetic */ kotlin.cdhnwfbx invoke(Boolean bool) {
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((vknwsglu) vrahqpbl()).ameqpsol.ameqpsol.setAdapter(this.irdyhqob).setOrientation(1).addBannerLifecycleObserver(this);
        ircdkpjt().adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<SRCommonRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initView$3
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0032 A[PHI: r5
              0x0032: PHI (r5v4 java.lang.String) = (r5v1 java.lang.String), (r5v5 java.lang.String) binds: [B:17:0x003c, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
                String name;
                String str;
                SRCommonRoomInfoBean sRCommonRoomInfoBean2 = sRCommonRoomInfoBean;
                SRTopFragment sRTopFragment = this.rayksgxt;
                vknwsglu vknwsgluVar = (vknwsglu) sRTopFragment.vrahqpbl();
                if (sRCommonRoomInfoBean2 == null || (name = sRCommonRoomInfoBean2.getName()) == null) {
                    name = "";
                }
                vknwsgluVar.cmdkheqj.setText(name);
                vknwsglu vknwsgluVar2 = (vknwsglu) sRTopFragment.vrahqpbl();
                String strRayksgxt = StringExtKt.rayksgxt(R.string.text_id_format);
                if (sRCommonRoomInfoBean2 == null || (strIrcmdwst = sRCommonRoomInfoBean2.ameqpsol()) == null) {
                    String strIrcmdwst = sRCommonRoomInfoBean2 != null ? sRCommonRoomInfoBean2.ircmdwst() : null;
                    str = strIrcmdwst != null ? strIrcmdwst : "";
                }
                vknwsgluVar2.rmykpgbt.setText(String.format(strRayksgxt, Arrays.copyOf(new Object[]{str}, 1)));
                myweqsfj.rmdnweqx(((vknwsglu) sRTopFragment.vrahqpbl()).ikhwpfjl, StringExtKt.vrmdykex(sRCommonRoomInfoBean2 != null ? sRCommonRoomInfoBean2.cmnpsoju() : null));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().irdyhqob.adhwqgfj(this, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initView$4
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                ((vknwsglu) this.rayksgxt.vrahqpbl()).rmdnweqx.setText(str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrmdykex.adhwqgfj(this, new vmkneqpo(new rmykpgbt<List<? extends String>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends String> list) {
                this.rayksgxt.vrmdykex.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initView$6
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x009d  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                SRTopFragment sRTopFragment = this.rayksgxt;
                if (str2 == null) {
                    hnqsgjbt.adhwqgfj(((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku, false);
                } else {
                    int iHashCode = str2.hashCode();
                    if (iHashCode != -1540670924) {
                        if (iHashCode != -21711849) {
                            if (iHashCode == 2079338417 && str2.equals("FOLLOW")) {
                                hnqsgjbt.adhwqgfj(((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku, true);
                                ((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku.setSelected(true);
                                SRTopFragment.dyhsfjxt(sRTopFragment, ((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku, R.mipmap.showroom_followed_user);
                            } else {
                                hnqsgjbt.adhwqgfj(((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku, false);
                            }
                        } else if (str2.equals("UN_FOLLOW")) {
                            hnqsgjbt.adhwqgfj(((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku, true);
                            ((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku.setSelected(false);
                            SRTopFragment.dyhsfjxt(sRTopFragment, ((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku, R.mipmap.showroom_follow_user);
                        } else {
                            hnqsgjbt.adhwqgfj(((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku, false);
                        }
                    } else if (str2.equals("FOLLOW_ING")) {
                        hnqsgjbt.adhwqgfj(((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku, true);
                        SRTopFragment.dyhsfjxt(sRTopFragment, ((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku, R.drawable.showroom_bg_progress_room_follow);
                    } else {
                        hnqsgjbt.adhwqgfj(((vknwsglu) sRTopFragment.vrahqpbl()).ivramyku, false);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rmykpgbt.adhwqgfj(this, new vmkneqpo(new rmykpgbt<RoomRankingChangeAttachment.RoomRankingBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRTopFragment$initView$7
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(RoomRankingChangeAttachment.RoomRankingBean roomRankingBean) {
                String strVmkneqpo;
                Integer numAmeqpsol;
                RoomRankingChangeAttachment.RoomRankingBean roomRankingBean2 = roomRankingBean;
                int iIntValue = (roomRankingBean2 == null || (numAmeqpsol = roomRankingBean2.ameqpsol()) == null) ? Integer.MAX_VALUE : numAmeqpsol.intValue();
                if (roomRankingBean2 == null || (strVmkneqpo = roomRankingBean2.vmkneqpo()) == null) {
                    strVmkneqpo = "0";
                }
                SRTopFragment sRTopFragment = this.rayksgxt;
                ArrayList arrayList = new ArrayList();
                if (1 <= iIntValue && iIntValue < 51) {
                    arrayList.add("No." + iIntValue);
                }
                arrayList.add(strVmkneqpo);
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(com.example.common.utils.ikhwpfjl.vmkneqpo(12.0f));
                int iVmkneqpo = com.example.common.utils.ikhwpfjl.vmkneqpo(39.0f);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    iVmkneqpo = Math.max(iVmkneqpo, (int) textPaint.measureText((String) it.next()));
                }
                int iVmkneqpo2 = com.example.common.utils.ikhwpfjl.vmkneqpo(8.0f) + iVmkneqpo;
                Banner banner = ((vknwsglu) sRTopFragment.vrahqpbl()).ameqpsol.ameqpsol;
                ViewGroup.LayoutParams layoutParams = ((vknwsglu) sRTopFragment.vrahqpbl()).ameqpsol.ameqpsol.getLayoutParams();
                layoutParams.width = iVmkneqpo2;
                banner.setLayoutParams(layoutParams);
                sRTopFragment.irdyhqob.setDatas(arrayList);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vknwsglu vknwsgluVar = (vknwsglu) vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext(), 0, true);
        RecyclerView recyclerView = vknwsgluVar.vrmdykex;
        recyclerView.setLayoutManager(linearLayoutManager);
        irdyhqob.vmkneqpo vmkneqpoVar = irdyhqob.vmkneqpo;
        Context contextRequireContext = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        vmkneqpoVar.getClass();
        recyclerView.addItemDecoration(new com.showroom.widgets.ameqpsol(irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext, 3.0f)));
        recyclerView.setAdapter(this.vrmdykex);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}