package com.wanxing.module_main.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.bumptech.glide.load.resource.bitmap.ivhgbltu;
import com.example.common.event.UnreadMineEvent;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.view.web.WebActivity;
import com.example.common.widget.AvatarView;
import com.example.common.widget.GradientMarqueeTextView;
import com.example.common.widget.UserIdView;
import com.example.common.widget.VoiceRoomUserMedalView;
import com.example.module_net.response.CarInfoResponse;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.AgencyInfoResponse;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.MineViewModel;
import dykhpgtu.dnwesjlx;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ircmdwst;
import radynpso.idynwqps;
import rcmqpgjt.vahqsobl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Room Moderator / Banned / Blacklisted
 * Self / Owner View Signals: wallet_line_view, wallet, editProfile, settings
 * Other-User / Visitor Signals: blackList
 * Domain Role Signals: blackList, voiceroom
 */

public final class MineFragment extends BaseFragment<idynwqps> implements View.OnClickListener {
    public final ViewModelLazy ikhwpfjl;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt function) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(function, "function");
            this.vmkneqpo = (Lambda) function;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public MineFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.wanxing.module_main.ui.fragment.MineFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(MineViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.MineFragment$special$$inlined$viewModels$default$2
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
    }

    public static final void ircdkpjt(MineFragment mineFragment, int i, TextView textView) {
        if (i == 0) {
            hnqsgjbt.adhwqgfj(textView, false);
            return;
        }
        hnqsgjbt.adhwqgfj(textView, true);
        if (i > 99) {
            textView.setText("+99");
        }
        textView.setText("+" + i);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_mine, (ViewGroup) null, false);
        int i = R.id.cl1;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl1, linearLayoutInflate) != null) {
            i = R.id.cl_menu_import;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_menu_import, linearLayoutInflate) != null) {
                i = R.id.cl_top_important;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_top_important, linearLayoutInflate) != null) {
                    i = R.id.imgBlack;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgBlack, linearLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.imgCustomerService;
                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgCustomerService, linearLayoutInflate);
                        if (imageViewIcdkqoxt2 != null) {
                            i = R.id.img_mine_agency;
                            ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_mine_agency, linearLayoutInflate);
                            if (imageViewIcdkqoxt3 != null) {
                                i = R.id.img_mine_agency_un_read;
                                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_mine_agency_un_read, linearLayoutInflate);
                                if (textViewIcdkqoxt != null) {
                                    i = R.id.img_mine_backpack;
                                    ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_mine_backpack, linearLayoutInflate);
                                    if (imageViewIcdkqoxt4 != null) {
                                        i = R.id.img_mine_bag_un_read;
                                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_mine_bag_un_read, linearLayoutInflate);
                                        if (textViewIcdkqoxt2 != null) {
                                            i = R.id.img_mine_cp;
                                            ImageView imageViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_mine_cp, linearLayoutInflate);
                                            if (imageViewIcdkqoxt5 != null) {
                                                i = R.id.img_mine_invite;
                                                ImageView imageViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_mine_invite, linearLayoutInflate);
                                                if (imageViewIcdkqoxt6 != null) {
                                                    i = R.id.img_mine_level;
                                                    ImageView imageViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_mine_level, linearLayoutInflate);
                                                    if (imageViewIcdkqoxt7 != null) {
                                                        i = R.id.img_mine_mall;
                                                        ImageView imageViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_mine_mall, linearLayoutInflate);
                                                        if (imageViewIcdkqoxt8 != null) {
                                                            i = R.id.img_mine_walltes;
                                                            ImageView imageViewIcdkqoxt9 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_mine_walltes, linearLayoutInflate);
                                                            if (imageViewIcdkqoxt9 != null) {
                                                                i = R.id.imgPrivacy;
                                                                ImageView imageViewIcdkqoxt10 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgPrivacy, linearLayoutInflate);
                                                                if (imageViewIcdkqoxt10 != null) {
                                                                    i = R.id.imgSettings;
                                                                    ImageView imageViewIcdkqoxt11 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgSettings, linearLayoutInflate);
                                                                    if (imageViewIcdkqoxt11 != null) {
                                                                        i = R.id.imgVip;
                                                                        ImageView imageViewIcdkqoxt12 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgVip, linearLayoutInflate);
                                                                        if (imageViewIcdkqoxt12 != null) {
                                                                            i = R.id.imgVipBg;
                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgVipBg, linearLayoutInflate) != null) {
                                                                                i = R.id.iv_vip_level;
                                                                                ImageView imageViewIcdkqoxt13 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_vip_level, linearLayoutInflate);
                                                                                if (imageViewIcdkqoxt13 != null) {
                                                                                    i = R.id.tvBlack;
                                                                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvBlack, linearLayoutInflate);
                                                                                    if (textViewIcdkqoxt3 != null) {
                                                                                        i = R.id.tvCustomerService;
                                                                                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCustomerService, linearLayoutInflate);
                                                                                        if (textViewIcdkqoxt4 != null) {
                                                                                            i = R.id.tv_mine_agency;
                                                                                            TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_mine_agency, linearLayoutInflate);
                                                                                            if (textViewIcdkqoxt5 != null) {
                                                                                                i = R.id.tv_mine_backpack;
                                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_mine_backpack, linearLayoutInflate) != null) {
                                                                                                    i = R.id.tv_mine_cp;
                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_mine_cp, linearLayoutInflate) != null) {
                                                                                                        i = R.id.tv_mine_invite;
                                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_mine_invite, linearLayoutInflate) != null) {
                                                                                                            i = R.id.tv_mine_level;
                                                                                                            TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_mine_level, linearLayoutInflate);
                                                                                                            if (textViewIcdkqoxt6 != null) {
                                                                                                                i = R.id.tvPrivacy;
                                                                                                                TextView textViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvPrivacy, linearLayoutInflate);
                                                                                                                if (textViewIcdkqoxt7 != null) {
                                                                                                                    i = R.id.tvSettings;
                                                                                                                    TextView textViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvSettings, linearLayoutInflate);
                                                                                                                    if (textViewIcdkqoxt8 != null) {
                                                                                                                        i = R.id.tv_title;
                                                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, linearLayoutInflate) != null) {
                                                                                                                            i = R.id.tvVipExpireDate;
                                                                                                                            TextView textViewIcdkqoxt9 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVipExpireDate, linearLayoutInflate);
                                                                                                                            if (textViewIcdkqoxt9 != null) {
                                                                                                                                i = R.id.userInfo;
                                                                                                                                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.userInfo, linearLayoutInflate);
                                                                                                                                if (constraintLayoutIcdkqoxt != null) {
                                                                                                                                    int i2 = R.id.avatar;
                                                                                                                                    AvatarView avatarViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.avatar, constraintLayoutIcdkqoxt);
                                                                                                                                    if (avatarViewIcdkqoxt != null) {
                                                                                                                                        i2 = R.id.flEditor;
                                                                                                                                        ImageView imageViewIcdkqoxt14 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.flEditor, constraintLayoutIcdkqoxt);
                                                                                                                                        if (imageViewIcdkqoxt14 != null) {
                                                                                                                                            i2 = R.id.imgRegin;
                                                                                                                                            ImageView imageViewIcdkqoxt15 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgRegin, constraintLayoutIcdkqoxt);
                                                                                                                                            if (imageViewIcdkqoxt15 != null) {
                                                                                                                                                i2 = R.id.imgSex;
                                                                                                                                                ImageView imageViewIcdkqoxt16 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgSex, constraintLayoutIcdkqoxt);
                                                                                                                                                if (imageViewIcdkqoxt16 != null) {
                                                                                                                                                    i2 = R.id.nikeLine;
                                                                                                                                                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nikeLine, constraintLayoutIcdkqoxt);
                                                                                                                                                    if (viewIcdkqoxt != null) {
                                                                                                                                                        i2 = R.id.tvFollowers;
                                                                                                                                                        TextView textViewIcdkqoxt10 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvFollowers, constraintLayoutIcdkqoxt);
                                                                                                                                                        if (textViewIcdkqoxt10 != null) {
                                                                                                                                                            i2 = R.id.tvFollowers_tip;
                                                                                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvFollowers_tip, constraintLayoutIcdkqoxt) != null) {
                                                                                                                                                                i2 = R.id.tvFollowings;
                                                                                                                                                                TextView textViewIcdkqoxt11 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvFollowings, constraintLayoutIcdkqoxt);
                                                                                                                                                                if (textViewIcdkqoxt11 != null) {
                                                                                                                                                                    i2 = R.id.tvFollowings_tip;
                                                                                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvFollowings_tip, constraintLayoutIcdkqoxt) != null) {
                                                                                                                                                                        i2 = R.id.tvFriends;
                                                                                                                                                                        TextView textViewIcdkqoxt12 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvFriends, constraintLayoutIcdkqoxt);
                                                                                                                                                                        if (textViewIcdkqoxt12 != null) {
                                                                                                                                                                            i2 = R.id.tv_Friends_tip;
                                                                                                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_Friends_tip, constraintLayoutIcdkqoxt) != null) {
                                                                                                                                                                                i2 = R.id.tv_new_followers_count;
                                                                                                                                                                                TextView textViewIcdkqoxt13 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_new_followers_count, constraintLayoutIcdkqoxt);
                                                                                                                                                                                if (textViewIcdkqoxt13 != null) {
                                                                                                                                                                                    i2 = R.id.tv_new_friend_count;
                                                                                                                                                                                    TextView textViewIcdkqoxt14 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_new_friend_count, constraintLayoutIcdkqoxt);
                                                                                                                                                                                    if (textViewIcdkqoxt14 != null) {
                                                                                                                                                                                        i2 = R.id.tv_new_visitor_count;
                                                                                                                                                                                        TextView textViewIcdkqoxt15 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_new_visitor_count, constraintLayoutIcdkqoxt);
                                                                                                                                                                                        if (textViewIcdkqoxt15 != null) {
                                                                                                                                                                                            i2 = R.id.tvNike;
                                                                                                                                                                                            GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvNike, constraintLayoutIcdkqoxt);
                                                                                                                                                                                            if (gradientMarqueeTextViewIcdkqoxt != null) {
                                                                                                                                                                                                i2 = R.id.tvVisitor;
                                                                                                                                                                                                TextView textViewIcdkqoxt16 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVisitor, constraintLayoutIcdkqoxt);
                                                                                                                                                                                                if (textViewIcdkqoxt16 != null) {
                                                                                                                                                                                                    i2 = R.id.tvVisitor_tip;
                                                                                                                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVisitor_tip, constraintLayoutIcdkqoxt) != null) {
                                                                                                                                                                                                        i2 = R.id.uiv_mine_id;
                                                                                                                                                                                                        UserIdView userIdViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.uiv_mine_id, constraintLayoutIcdkqoxt);
                                                                                                                                                                                                        if (userIdViewIcdkqoxt != null) {
                                                                                                                                                                                                            i2 = R.id.user_info_level_medal;
                                                                                                                                                                                                            VoiceRoomUserMedalView voiceRoomUserMedalViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.user_info_level_medal, constraintLayoutIcdkqoxt);
                                                                                                                                                                                                            if (voiceRoomUserMedalViewIcdkqoxt != null) {
                                                                                                                                                                                                                i2 = R.id.vAvatarBg;
                                                                                                                                                                                                                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vAvatarBg, constraintLayoutIcdkqoxt);
                                                                                                                                                                                                                if (viewIcdkqoxt2 != null) {
                                                                                                                                                                                                                    dnwesjlx dnwesjlxVar = new dnwesjlx(constraintLayoutIcdkqoxt, avatarViewIcdkqoxt, imageViewIcdkqoxt14, imageViewIcdkqoxt15, imageViewIcdkqoxt16, viewIcdkqoxt, textViewIcdkqoxt10, textViewIcdkqoxt11, textViewIcdkqoxt12, textViewIcdkqoxt13, textViewIcdkqoxt14, textViewIcdkqoxt15, gradientMarqueeTextViewIcdkqoxt, textViewIcdkqoxt16, userIdViewIcdkqoxt, voiceRoomUserMedalViewIcdkqoxt, viewIcdkqoxt2);
                                                                                                                                                                                                                    i = R.id.vTitle;
                                                                                                                                                                                                                    View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vTitle, linearLayoutInflate);
                                                                                                                                                                                                                    if (viewIcdkqoxt3 != null) {
                                                                                                                                                                                                                        i = R.id.viewVip;
                                                                                                                                                                                                                        View viewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewVip, linearLayoutInflate);
                                                                                                                                                                                                                        if (viewIcdkqoxt4 != null) {
                                                                                                                                                                                                                            i = R.id.wallet_line_view;
                                                                                                                                                                                                                            View viewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.wallet_line_view, linearLayoutInflate);
                                                                                                                                                                                                                            if (viewIcdkqoxt5 != null) {
                                                                                                                                                                                                                                return new idynwqps(linearLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, textViewIcdkqoxt, imageViewIcdkqoxt4, textViewIcdkqoxt2, imageViewIcdkqoxt5, imageViewIcdkqoxt6, imageViewIcdkqoxt7, imageViewIcdkqoxt8, imageViewIcdkqoxt9, imageViewIcdkqoxt10, imageViewIcdkqoxt11, imageViewIcdkqoxt12, imageViewIcdkqoxt13, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, textViewIcdkqoxt7, textViewIcdkqoxt8, textViewIcdkqoxt9, dnwesjlxVar, viewIcdkqoxt3, viewIcdkqoxt4, viewIcdkqoxt5);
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
                                                                                                                                    throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutIcdkqoxt.getResources().getResourceName(i2)));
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
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final MineViewModel irmysgfb() {
        return (MineViewModel) this.ikhwpfjl.getValue();
    }

    public final void onClick(View view) throws OutOfMemoryError {
        String id;
        String id2;
        String string;
        Long lIrdyhqob;
        if (view != null) {
            Object tag = view.getTag(R.id.view_last_click_timestamp);
            long jLongValue = (tag == null || (string = tag.toString()) == null || (lIrdyhqob = kotlin.text.cdhnwfbx.irdyhqob(string)) == null) ? 0L : lIrdyhqob.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue < 500) {
                return;
            } else {
                view.setTag(R.id.view_last_click_timestamp, Long.valueOf(jCurrentTimeMillis));
            }
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_mine_walltes) {
            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/wallet").withInt("index", 0).navigation();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.flEditor) {
            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/editProfile");
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tvFriends) {
            cmpsfbxt.vrmdykex.ivramyku("/module_mine/activity/userList").withString("title", getResources().getString(R.string.text_Friends)).withInt("type", 1).navigation();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tvFollowings) {
            cmpsfbxt.vrmdykex.ivramyku("/module_mine/activity/userList").withString("title", getResources().getString(R.string.text_Followings)).withInt("type", 2).navigation();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tvFollowers) {
            cmpsfbxt.vrmdykex.ivramyku("/module_mine/activity/userList").withString("title", getResources().getString(R.string.text_Followers)).withInt("type", 3).navigation();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tvVisitor) {
            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/userVisitorList");
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.imgBlack) || (numValueOf != null && numValueOf.intValue() == R.id.tvBlack)) {
            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/blackList");
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.avatar) {
            UserBean.rayksgxt.getClass();
            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
            if (userBeanAmeqpsol == null || (id2 = userBeanAmeqpsol.getId()) == null) {
                return;
            }
            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
            imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", id2).withSerializable("userBean", UserBean.vmkneqpo.ameqpsol()).withBoolean("showClick", false).navigation();
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.imgSettings) || (numValueOf != null && numValueOf.intValue() == R.id.tvSettings)) {
            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/settings");
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.imgPrivacy) || (numValueOf != null && numValueOf.intValue() == R.id.tvPrivacy)) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                adkhejbu.vmkneqpo.rayksgxt.getClass();
                String string2 = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.text_privacy_and_policy);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "BaseApplication.getConte….text_privacy_and_policy)");
                String strCdhnwfbx = kotlin.text.rachnptu.cdhnwfbx(string2, "\n", "");
                WebActivity.vmkneqpo vmkneqpoVar = WebActivity.ihpsofjb;
                String str = com.example.module_net.http.vmkneqpo.vmkneqpo;
                if (str == null) {
                    String str2 = String.format("https://www.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
                    Context context = mdhnqpfx.adhwqgfj.vmkneqpo;
                    if (context == null) {
                        kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("sContext");
                        throw null;
                    }
                    SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
                    String string3 = sharedPreferences.getString("Base_H5_WWW_Url", str2);
                    str = string3 == null ? str2 : string3;
                    com.example.module_net.http.vmkneqpo.vmkneqpo = str;
                }
                WebActivity.vmkneqpo.vmkneqpo(vmkneqpoVar, activity, str.concat("privacy.html"), strCdhnwfbx, 8);
                return;
            }
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.img_mine_level) || (numValueOf != null && numValueOf.intValue() == R.id.tv_mine_level)) {
            cmpsfbxt.vrmdykex.ihpsofjb("/module_voiceroom/activity/my_leve");
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.viewVip) {
            cmpsfbxt.vrmdykex.ihpsofjb("/module_voiceroom/activity/vip");
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.img_mine_invite) {
            cmpsfbxt.vrmdykex.ihpsofjb("/module_voiceroom/activity/invite");
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.imgCustomerService) || (numValueOf != null && numValueOf.intValue() == R.id.tvCustomerService)) {
            cmpsfbxt.vrmdykex.ivramyku("/module_chat/activity/chatReport").withString("pageTitle", getString(R.string.text_customer_service_title)).withBoolean("isFeedback", true).navigation();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.img_mine_mall) {
            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/mall");
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.img_mine_agency) || (numValueOf != null && numValueOf.intValue() == R.id.tv_mine_agency)) {
            irmysgfb().adhwqgfj();
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.img_mine_cp) || (numValueOf != null && numValueOf.intValue() == R.id.tv_mine_cp)) {
            UserBean.rayksgxt.getClass();
            UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
            if (userBeanAmeqpsol2 == null || (id = userBeanAmeqpsol2.getId()) == null) {
                return;
            }
            cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", id);
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.img_mine_backpack) || (numValueOf != null && numValueOf.intValue() == R.id.tv_mine_backpack)) {
            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
            imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/activity/userBackPack").withInt("index", 0).navigation();
        }
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z || getView() == null) {
            return;
        }
        irmysgfb().vrmdykex();
        irmysgfb().ikhwpfjl();
    }

    public void onResume() {
        super.onResume();
        if (getView() != null && isAdded() && isVisible()) {
            irmysgfb().vrmdykex();
            irmysgfb().ikhwpfjl();
            irmysgfb().ivramyku();
            UnreadMineEvent.vmkneqpo();
            UnreadMineEvent.cmnpsoju();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        vryhnwqf vryhnwqfVar = new vryhnwqf(0, this);
        UnreadMineEvent.rayksgxt();
        UnreadMineEvent.vrmdykex.adhwqgfj(ircmdwstVar, vryhnwqfVar);
        vryhnwqf vryhnwqfVar2 = new vryhnwqf(1, this);
        UnreadMineEvent.rayksgxt();
        UnreadMineEvent.rmykpgbt.adhwqgfj(ircmdwstVar, vryhnwqfVar2);
        irmysgfb().ivramyku.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<UserBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.MineFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UserBean userBean) {
                int iIrcmdwst;
                UserBean userBean2 = userBean;
                MineFragment mineFragment = MineFragment.this;
                mineFragment.vrahqpbl().rkepsjbu.cdhnwfbx.setText(userBean2 != null ? userBean2.rachnptu() : null);
                AvatarView.rayksgxt(mineFragment.vrahqpbl().rkepsjbu.adhwqgfj, userBean2 != null ? userBean2.getAvatar() : null, userBean2 != null ? userBean2.cmdkheqj() : null, userBean2 != null ? userBean2.rmdnweqx() : null, userBean2 != null ? userBean2.rachnptu() : null, 16);
                mineFragment.vrahqpbl().rkepsjbu.cmdkheqj.setText(String.valueOf(userBean2 != null ? Integer.valueOf(userBean2.ikhwpfjl()) : null));
                mineFragment.vrahqpbl().rkepsjbu.irdyhqob.setText(String.valueOf(userBean2 != null ? Integer.valueOf(userBean2.cdhnwfbx()) : null));
                mineFragment.vrahqpbl().rkepsjbu.vrmdykex.setText(String.valueOf(userBean2 != null ? Integer.valueOf(userBean2.adhwqgfj()) : null));
                mineFragment.vrahqpbl().rkepsjbu.vrdkhpbx.setText(String.valueOf(userBean2 != null ? Integer.valueOf(userBean2.icdkqoxt()) : null));
                mineFragment.vrahqpbl().rkepsjbu.vryhnwqf.setUserId(new UserIdView.vmkneqpo(userBean2 != null ? userBean2.ivhgbltu() : null, userBean2 != null ? userBean2.getId() : null, userBean2 != null ? userBean2.ivramyku() : null, userBean2 != null ? userBean2.vryhnwqf() : null));
                int iRmkwqpsb = userBean2 != null ? userBean2.rmkwqpsb() : 0;
                UnreadMineEvent.vmkneqpo = iRmkwqpsb;
                UnreadMineEvent.rayksgxt();
                if (iRmkwqpsb > 0) {
                    mineFragment.vrahqpbl().rkepsjbu.ihpsofjb.setVisibility(0);
                    mineFragment.vrahqpbl().rkepsjbu.ihpsofjb.setText("+" + iRmkwqpsb);
                } else {
                    mineFragment.vrahqpbl().rkepsjbu.ihpsofjb.setVisibility(8);
                }
                ImageView imageView = mineFragment.vrahqpbl().rkepsjbu.rayksgxt;
                if (userBean2 != null) {
                    FragmentActivity fragmentActivityRequireActivity = mineFragment.requireActivity();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                    iIrcmdwst = userBean2.ircmdwst(fragmentActivityRequireActivity);
                } else {
                    iIrcmdwst = 0;
                }
                com.example.common.utils.irdyhqob.vmkneqpo vmkneqpoVar = com.example.common.utils.irdyhqob.vmkneqpo;
                adkhejbu.vmkneqpo.rayksgxt.getClass();
                adkhejbu.vmkneqpo vmkneqpoVarVmkneqpo = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo();
                vmkneqpoVar.getClass();
                vrmkqplx.ameqpsol ameqpsolVar = new vrmkqplx.ameqpsol(new vrmkqplx.vrmdykex[]{new ivhgbltu(com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(vmkneqpoVarVmkneqpo, 2.0f))});
                com.bumptech.glide.ameqpsol.ivramyku(imageView).rachnptu(Integer.valueOf(iIrcmdwst)).rmkwqpsb(ameqpsolVar).icdkqoxt(new ivrmdkwl.ihpsofjb(ameqpsolVar)).acyesfbt(imageView);
                mineFragment.vrahqpbl().rkepsjbu.ivramyku.setSelected(userBean2 != null && userBean2.imynwpfb());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.MineFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                int i = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE) ? 0 : 8;
                MineFragment mineFragment = MineFragment.this;
                mineFragment.vrahqpbl().ameqpsol.setVisibility(i);
                mineFragment.vrahqpbl().ircmdwst.setVisibility(i);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        MineViewModel mineViewModelIrmysgfb = irmysgfb();
        mineViewModelIrmysgfb.ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<iamdkhob.neqsfblt, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.MineFragment.setLiveDataObserve.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iamdkhob.neqsfblt neqsfbltVar) {
                iamdkhob.neqsfblt neqsfbltVar2 = neqsfbltVar;
                MineFragment mineFragment = MineFragment.this;
                String strCmnpsoju = null;
                String strVmkneqpo = neqsfbltVar2 != null ? neqsfbltVar2.vmkneqpo() : null;
                String strCmnpsoju2 = neqsfbltVar2 != null ? neqsfbltVar2.cmnpsoju() : null;
                if (strCmnpsoju2 == null || strCmnpsoju2.length() == 0) {
                    strCmnpsoju = "";
                } else if (neqsfbltVar2 != null) {
                    strCmnpsoju = neqsfbltVar2.cmnpsoju();
                }
                try {
                    String str = "https://wa.me/" + strVmkneqpo + "?text=" + URLEncoder.encode(strCmnpsoju, "UTF-8");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    PackageManager packageManager = mineFragment.requireActivity().getPackageManager();
                    if (packageManager != null) {
                        if (intent.resolveActivity(packageManager) != null) {
                            mineFragment.startActivity(intent);
                        } else {
                            mdhnqpfx.ikhwpfjl.cmnpsoju(mineFragment.getString(R.string.text_whatsapp_no_installed));
                        }
                    }
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<CarInfoResponse, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.MineFragment.setLiveDataObserve.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(CarInfoResponse carInfoResponse) {
                String strVmkneqpo;
                Iterable iterableAdhwqgfj;
                String strVrdkhpbx;
                Integer numIhpsofjb;
                Integer numIhpsofjb2;
                Integer numIhpsofjb3;
                CarInfoResponse carInfoResponse2 = carInfoResponse;
                MineFragment mineFragment = MineFragment.this;
                hnqsgjbt.rayksgxt(mineFragment.vrahqpbl().rkepsjbu.cdhnwfbx, (carInfoResponse2 == null || (numIhpsofjb3 = carInfoResponse2.ihpsofjb()) == null) ? null : numIhpsofjb3.toString(), R.color.color_333333);
                int iIntValue = 0;
                if (((carInfoResponse2 == null || (numIhpsofjb2 = carInfoResponse2.ihpsofjb()) == null) ? 0 : numIhpsofjb2.intValue()) > 0) {
                    idynwqps idynwqpsVarVrahqpbl = mineFragment.vrahqpbl();
                    String string = mineFragment.getString(R.string.text_acquisition_time_format);
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "getString(com.wanxing.mo…_acquisition_time_format)");
                    idynwqpsVarVrahqpbl.ivhgbltu.setText(String.format(string, Arrays.copyOf(new Object[]{com.example.common.utils.ivramyku.ivramyku().ameqpsol(carInfoResponse2 != null ? carInfoResponse2.rmykpgbt() : null)}, 1)));
                    float f = 45;
                    myweqsfj.rmykpgbt(mineFragment.vrahqpbl().vryhnwqf, carInfoResponse2 != null ? carInfoResponse2.rmdnweqx() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                    idynwqps idynwqpsVarVrahqpbl2 = mineFragment.vrahqpbl();
                    Context contextRequireContext = mineFragment.requireContext();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                    if (carInfoResponse2 != null && (numIhpsofjb = carInfoResponse2.ihpsofjb()) != null) {
                        iIntValue = numIhpsofjb.intValue();
                    }
                    int identifier = contextRequireContext.getResources().getIdentifier(rweobxtu.ameqpsol.adhwqgfj(iIntValue, "ic_vip_leve"), "mipmap", contextRequireContext.getPackageName());
                    idynwqpsVarVrahqpbl2.cdhnwfbx.setImageDrawable(identifier != 0 ? rykwepso.vmkneqpo.getDrawable(contextRequireContext, identifier) : rykwepso.vmkneqpo.getDrawable(contextRequireContext, R.mipmap.ic_vip_leve0));
                } else {
                    mineFragment.vrahqpbl().ivhgbltu.setText(StringExtKt.rayksgxt(R.string.text_mine_no_vip));
                    float f2 = 45;
                    myweqsfj.rmykpgbt(mineFragment.vrahqpbl().vryhnwqf, carInfoResponse2 != null ? carInfoResponse2.irdyhqob() : null, iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2), 0);
                    mineFragment.vrahqpbl().cdhnwfbx.setImageResource(R.mipmap.ic_vip_leve0);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ArrayList arrayList = new ArrayList();
                if (carInfoResponse2 != null && (strVrdkhpbx = carInfoResponse2.vrdkhpbx()) != null) {
                    VoiceRoomUserMedalView.cmnpsoju cmnpsojuVar = new VoiceRoomUserMedalView.cmnpsoju(strVrdkhpbx, (View) null);
                    arrayList.add(cmnpsojuVar);
                    linkedHashMap.put(cmnpsojuVar, Float.valueOf(0.0f));
                }
                if (carInfoResponse2 != null && (iterableAdhwqgfj = carInfoResponse2.adhwqgfj()) != null) {
                    Iterator it = iterableAdhwqgfj.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new VoiceRoomUserMedalView.cmnpsoju((String) it.next(), (View) null));
                    }
                }
                if (carInfoResponse2 != null && (strVmkneqpo = carInfoResponse2.vmkneqpo()) != null) {
                    arrayList.add(new VoiceRoomUserMedalView.cmnpsoju(strVmkneqpo, (View) null));
                }
                mineFragment.vrahqpbl().rkepsjbu.rachnptu.rayksgxt(arrayList, linkedHashMap);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<vahqsobl, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.MineFragment.setLiveDataObserve.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vahqsobl vahqsoblVar) {
                Integer numVmkneqpo;
                Integer numCmnpsoju;
                vahqsobl vahqsoblVar2 = vahqsoblVar;
                int iIntValue = 0;
                int iIntValue2 = (vahqsoblVar2 == null || (numCmnpsoju = vahqsoblVar2.cmnpsoju()) == null) ? 0 : numCmnpsoju.intValue();
                MineFragment mineFragment = MineFragment.this;
                TextView textView = mineFragment.vrahqpbl().rkepsjbu.rmykpgbt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView, "mBinding.userInfo.tvNewFriendCount");
                MineFragment.ircdkpjt(mineFragment, iIntValue2, textView);
                if (vahqsoblVar2 != null && (numVmkneqpo = vahqsoblVar2.vmkneqpo()) != null) {
                    iIntValue = numVmkneqpo.intValue();
                }
                TextView textView2 = mineFragment.vrahqpbl().rkepsjbu.rmdnweqx;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView2, "mBinding.userInfo.tvNewFollowersCount");
                MineFragment.ircdkpjt(mineFragment, iIntValue, textView2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        MineViewModel mineViewModelIrmysgfb2 = irmysgfb();
        mineViewModelIrmysgfb2.cmdkheqj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.MineFragment.setLiveDataObserve.8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                MineFragment.this.rmykpgbt(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        MineViewModel mineViewModelIrmysgfb3 = irmysgfb();
        mineViewModelIrmysgfb3.rmdnweqx.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<AgencyInfoResponse, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.MineFragment.setLiveDataObserve.9
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyInfoResponse agencyInfoResponse) {
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_info").withSerializable("agencyInfoResponse", agencyInfoResponse).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        MineViewModel mineViewModelIrmysgfb4 = irmysgfb();
        mineViewModelIrmysgfb4.rmykpgbt.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.MineFragment.setLiveDataObserve.10
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    cmpsfbxt.vrmdykex.ihpsofjb("/module_voiceroom/activity/apply_agency");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrahqpbl().rkepsjbu.ameqpsol.setOnClickListener(this);
        vrahqpbl().rkepsjbu.cmdkheqj.setOnClickListener(this);
        vrahqpbl().rkepsjbu.irdyhqob.setOnClickListener(this);
        vrahqpbl().rkepsjbu.vrmdykex.setOnClickListener(this);
        vrahqpbl().rkepsjbu.vrdkhpbx.setOnClickListener(this);
        vrahqpbl().cmnpsoju.setOnClickListener(this);
        vrahqpbl().rachnptu.setOnClickListener(this);
        vrahqpbl().rkepsjbu.adhwqgfj.setOnClickListener(this);
        vrahqpbl().neqsfblt.setOnClickListener(this);
        vrahqpbl().rmdnweqx.setOnClickListener(this);
        vrahqpbl().rayksgxt.setOnClickListener(this);
        vrahqpbl().rcmdsgjl.setOnClickListener(this);
        vrahqpbl().cmdkheqj.setOnClickListener(this);
        vrahqpbl().myweqsfj.setOnClickListener(this);
        vrahqpbl().rmykpgbt.setOnClickListener(this);
        vrahqpbl().vrdkhpbx.setOnClickListener(this);
        vrahqpbl().rmkwqpsb.setOnClickListener(this);
        vrahqpbl().ihpsofjb.setOnClickListener(this);
        vrahqpbl().icdkqoxt.setOnClickListener(this);
        vrahqpbl().ameqpsol.setOnClickListener(this);
        vrahqpbl().ircmdwst.setOnClickListener(this);
        vrahqpbl().irdyhqob.setOnClickListener(this);
        vrahqpbl().vrmdykex.setOnClickListener(this);
        vrahqpbl().adhwqgfj.setOnClickListener(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}