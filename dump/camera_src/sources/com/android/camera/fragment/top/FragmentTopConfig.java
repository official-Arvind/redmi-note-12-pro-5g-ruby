package com.android.camera.fragment.top;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.android.camera.ActivityBase;
import com.android.camera.AppController;
import com.android.camera.Camera;
import com.android.camera.CameraSettings;
import com.android.camera.R;
import com.android.camera.ThermalDetector;
import com.android.camera.ToastUtils;
import com.android.camera.Util;
import com.android.camera.animation.CommonAnimatorOnSubScribe;
import com.android.camera.animation.FolmeUtils;
import com.android.camera.animation.type.AlphaInOnSubscribe;
import com.android.camera.animation.type.AlphaOutOnSubscribe;
import com.android.camera.constant.AiSceneModeConstant;
import com.android.camera.customization.FlashHalo;
import com.android.camera.customization.ThemeResource;
import com.android.camera.data.DataRepository;
import com.android.camera.data.data.ComponentData;
import com.android.camera.data.data.config.ComponentConfigFlash;
import com.android.camera.data.data.config.ComponentConfigHdr;
import com.android.camera.data.data.config.ComponentRunningMacroMode;
import com.android.camera.data.data.config.DataItemConfig;
import com.android.camera.data.data.config.SupportedConfigFactory;
import com.android.camera.data.data.config.TopViewPositionArray;
import com.android.camera.data.observeable.RxData;
import com.android.camera.data.observeable.VMFeature;
import com.android.camera.display.Display;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.FragmentUtils;
import com.android.camera.fragment.modeui.IModeUI;
import com.android.camera.fragment.modeui.topconfig.TopConfigItem;
import com.android.camera.fragment.modeui.topconfig.TopConfigUtils;
import com.android.camera.fragment.modeui.topconfig.TopItemResource;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.ModuleManager;
import com.android.camera.module.loader.camera2.Camera2DataContainer;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera.protocol.ModeCoordinator;
import com.android.camera.protocol.VideoPrompterProtocol;
import com.android.camera.protocol.protocols.BottomPopupTips;
import com.android.camera.protocol.protocols.CameraModuleSpecial;
import com.android.camera.protocol.protocols.ConfigChanges;
import com.android.camera.protocol.protocols.DollyZoomProcess;
import com.android.camera.protocol.protocols.DualController;
import com.android.camera.protocol.protocols.HandleBackTrace;
import com.android.camera.protocol.protocols.LiveSpeedChanges;
import com.android.camera.protocol.protocols.MiLivePlayerControl;
import com.android.camera.protocol.protocols.ModeChangeController;
import com.android.camera.protocol.protocols.MoreModePopupController;
import com.android.camera.protocol.protocols.MultiFeatureManager;
import com.android.camera.protocol.protocols.PresentationDisplayProtocol;
import com.android.camera.protocol.protocols.SlowMotionViewProtocol;
import com.android.camera.protocol.protocols.TopAlert;
import com.android.camera.protocol.protocols.TopConfigProtocol;
import com.android.camera.protocol.protocols.VideoCastStateProtocol;
import com.android.camera.protocol.protocols.utils.RunningStateUtil;
import com.android.camera.statistic.CameraStatUtils;
import com.android.camera.statistic.MistatsConstants;
import com.android.camera.statistic.MistatsWrapper;
import com.android.camera.timerburst.TimerBurstController;
import com.android.camera.timerburst.TimerBurstSeekBar;
import com.android.camera.tts.TTSHelper;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.ShapeBackGroundView;
import com.android.camera.ui.SlideSwitchButton;
import com.android.camera.ui.VideoTagView;
import com.android.camera.ui.drawable.snap.PaintConditionReferred;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.vendortag.struct.MiviSuperNightData;
import com.faceunity.core.camera.FUCameraConstants;
import com.ot.pubsub.b.a;
import com.ot.pubsub.util.t;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.common.MimojiProcessing;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import miuix.animation.Folme;
import miuix.animation.IStateStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import miuix.view.animation.CubicEaseInOutInterpolator;
import miuix.view.animation.CubicEaseOutInterpolator;
import miuix.view.animation.QuadraticEaseInOutInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTopConfig extends BaseFragment implements View.OnClickListener, TopExpandAdapter.ExpandListener, TopAlert, HandleBackTrace, SlideSwitchButton.SlideSwitchListener {
    public static final long MIN_CLICK_INTERVAL = 200;
    private static final String TAG = "FragmentTopConfig";
    public static final int TIP_HINT_DURATION_1S = 1000;
    public static final int TIP_HINT_DURATION_2S = 2000;
    public static final int TIP_HINT_DURATION_3S = 3000;
    public static final int TIP_HINT_DURATION_5S = 5000;
    private TextView mCaptureDelayNumber;
    private List<ImageView> mConfigViews;
    private int mCurrentAiSceneLevel;
    private TimerBurstSeekBar mCustomSeekBarCount;
    private TimerBurstSeekBar mCustomSeekBarInterval;
    private int mDefaultMenuLandHeight;
    private boolean mDeferAnimVerticalOffset;
    private SparseBooleanArray mDisabledFunctionMenu;
    private int mDisplayRectTopMargin;
    private ExtraAdapter mExtraAdapter;
    private ValueAnimator mExtraMenuHideAnimator;
    private FragmentTopAlert mFragmentTopAlert;
    private ImageView mImageViewBack;
    private boolean mIsExtraMenuShowing;
    private boolean mIsRTL;
    private boolean mIsShowTopLyingDirectHint;
    private boolean mIsVideoCastIntent;
    private long mLastClickTime;
    private View mLayoutCount;
    private View mLayoutInterval;
    private ObjectAnimator mLiveShotAnimator;
    private LinearLayout mLlTimerMenu;
    private TextView mMultiSnapNum;
    private ExtraAdapter mRTExtraAdapter;
    private TextView mReferenceLineTitle;
    private RecyclerView mReferenceRecyclerView;
    private ImageView mReferencelineBack;
    private LinearLayout mReferencelineMenu;
    private TextAppearanceSpan mSnapStyle;
    private int mSpacesItemWidth;
    private SpannableStringBuilder mStringBuilder;
    private List<TopConfigItem> mSupportedConfigs;
    private FrameLayout mTopAlertLayout;
    private int mTopBackgroundHeight;
    private ShapeBackGroundView mTopBackgroundView;
    private TopBarAnimationComponent mTopBarAnimationComponent;
    private View mTopConfigMenu;
    private int mTopConfigMenuHeight;
    private ViewGroup mTopConfigViewGroup;
    private TopExpendView mTopExpandView;
    private RecyclerView mTopExtraMenu;
    private int mTopExtraMenuHeight;
    private int mTopReferenceToolHight;
    private int mTopTimerBurstToolHight;
    private TextView mTvShotCount;
    private TextView mTvShotCountDot;
    private TextView mTvShotCountInfinity;
    private TextView mTvShotInterval;
    private VMFeature mVMFeature;
    private AnimatorSet mZoomInAnimator;
    private AnimatorSet mZoomOutAnimator;
    private boolean mIsShowExtraTimerMenu = false;
    private boolean mIsShowExtraReferenceLineMenu = false;
    private boolean mIsShowRecommendLandscapeTips = false;
    private boolean mCaptureNumberAutoHibernationOffset = false;
    private String flashOldValue = "0";
    private Map<String, Boolean> mTipsState = new HashMap();

    private void alertHDR(int i, boolean z, boolean z2, boolean z3) {
        ImageView topImage;
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert) || topAlert.isShowMoonSelector()) {
            return;
        }
        if (z3 && i == 0 && z2 && (topImage = getTopImage(194)) != null) {
            topImage.performClick();
        }
        alertSwitchTip(FragmentTopAlert.TIP_HDR, i, R.string.hdr_tip);
    }

    private void alertTopMusicHint(int i, String str) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertMusicTip(i, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[PHI: r4
  0x0067: PHI (r4v1 int) = (r4v0 int), (r4v10 int) binds: [B:19:0x0051, B:25:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    private void animatorExtraMenuBackground(final int i, boolean z, final boolean z2) {
        final int i2;
        final int i3;
        if (this.mTopExtraMenu.getVisibility() == 0 || z2 || this.mIsShowExtraTimerMenu || this.mIsShowExtraReferenceLineMenu) {
            if (z2) {
                ViewCompat.animate(this.mTopConfigMenu).cancel();
                ValueAnimator valueAnimator = this.mExtraMenuHideAnimator;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.mExtraMenuHideAnimator.cancel();
                }
            } else {
                ViewCompat.animate(this.mTopConfigViewGroup).cancel();
                ViewCompat.setTranslationY(this.mTopConfigViewGroup, 0.0f);
                this.mTopBackgroundView.cancelAnimation();
            }
            final int blackOriginHeight = this.mTopBackgroundView.getBlackOriginHeight();
            int i4 = 255;
            if (blackOriginHeight != 0) {
                i2 = i4;
                i3 = i2;
            } else {
                i4 = FlashHalo.getInstance().getHaloEnable() ? 255 : 153;
                if (z || !z2) {
                    i3 = i4;
                    i2 = 0;
                } else {
                    i2 = i4;
                    i3 = i2;
                }
            }
            Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: com.android.camera.fragment.top.FragmentTopConfig.5
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    if (z2) {
                        ViewCompat.setTranslationY(FragmentTopConfig.this.mTopConfigViewGroup, 0.0f);
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) FragmentTopConfig.this.mTopBackgroundView.getLayoutParams();
                        marginLayoutParams.height = i;
                        FragmentTopConfig.this.mTopBackgroundView.setLayoutParams(marginLayoutParams);
                    } else {
                        FragmentTopConfig.this.directHiddenExtraMenu();
                    }
                    FragmentTopConfig.this.mExtraMenuHideAnimator = null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (z2) {
                        ViewCompat.setTranslationY(FragmentTopConfig.this.mTopConfigViewGroup, 0.0f);
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) FragmentTopConfig.this.mTopBackgroundView.getLayoutParams();
                        marginLayoutParams.height = i;
                        FragmentTopConfig.this.mTopBackgroundView.setLayoutParams(marginLayoutParams);
                    } else {
                        FragmentTopConfig.this.directHiddenExtraMenu();
                    }
                    FragmentTopConfig.this.mExtraMenuHideAnimator = null;
                }

                @Override // android.animation.Animator.AnimatorListener
                @JacocoForceIgnore
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            };
            if (!z2) {
                this.mTopBackgroundView.setTag(Integer.valueOf(blackOriginHeight));
                this.mTopExtraMenu.setVisibility(8);
                this.mTopConfigMenu.setVisibility(0);
                this.mTopConfigMenu.setTag(1);
                if (Display.fitDisplayFat() && o000Oo0.OooO00o.o000o0o0().o00Oo000()) {
                    directHiddenExtraMenu();
                    IStateStyle iStateStyleState = Folme.useAt(this.mTopConfigMenu).state();
                    AnimState animState = new AnimState("shrink_start_alpha");
                    ViewProperty viewProperty = ViewProperty.ALPHA;
                    iStateStyleState.setTo(animState.add(viewProperty, 0.0d)).to(new AnimState("shrink_end_alpha").add(viewProperty, 1.0d), new AnimConfig().setEase(6, 200.0f));
                    IStateStyle iStateStyleState2 = Folme.useAt(this.mTopConfigMenu).state();
                    AnimState animState2 = new AnimState("shrink_start");
                    ViewProperty viewProperty2 = ViewProperty.TRANSLATION_Y;
                    iStateStyleState2.setTo(animState2.add(viewProperty2, 100.0d)).to(new AnimState("shrink_end").add(viewProperty2, 0.0d), new AnimConfig().setEase(-2, 0.9f, 0.3f));
                    return;
                }
                ViewCompat.setAlpha(this.mTopConfigMenu, 0.0f);
                ViewCompat.animate(this.mTopConfigMenu).alpha(1.0f).setInterpolator(new CubicEaseOutInterpolator()).setDuration(200L).setStartDelay(100L).start();
                if (this.mExtraMenuHideAnimator == null) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    this.mExtraMenuHideAnimator = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.fragment.top.FragmentTopConfig.6
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) FragmentTopConfig.this.mTopConfigViewGroup.getLayoutParams();
                            marginLayoutParams.height = (int) (FragmentTopConfig.this.mTopConfigMenuHeight + ((FragmentTopConfig.this.mTopExtraMenuHeight - FragmentTopConfig.this.mTopConfigMenuHeight) * fFloatValue));
                            FragmentTopConfig.this.mTopConfigViewGroup.setLayoutParams(marginLayoutParams);
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) FragmentTopConfig.this.mTopBackgroundView.getLayoutParams();
                            marginLayoutParams2.height = (int) (FragmentTopConfig.this.mTopBackgroundHeight + ((FragmentTopConfig.this.mTopExtraMenuHeight - FragmentTopConfig.this.mTopBackgroundHeight) * fFloatValue));
                            FragmentTopConfig.this.mTopBackgroundView.setLayoutParams(marginLayoutParams2);
                            float f = blackOriginHeight;
                            int i5 = FragmentTopConfig.this.mTopExtraMenuHeight;
                            int i6 = blackOriginHeight;
                            int i7 = (int) (f + ((i5 - i6) * fFloatValue));
                            MiThemeCompat.getOperationTopMenu().setBackgroundAlphaAndRadius(FragmentTopConfig.this.mTopBackgroundView, fFloatValue, i2, i3, i7, i6 == 0 ? 0 : i7);
                        }
                    });
                    this.mExtraMenuHideAnimator.addListener(animatorListener);
                    this.mExtraMenuHideAnimator.setInterpolator(new CubicEaseOutInterpolator());
                    this.mExtraMenuHideAnimator.setDuration(200L);
                }
                this.mExtraMenuHideAnimator.start();
                return;
            }
            animateViews(-1, false, this.mTopConfigMenu);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mTopConfigViewGroup.getLayoutParams();
            int i5 = marginLayoutParams.height;
            marginLayoutParams.height = i;
            this.mTopConfigViewGroup.setLayoutParams(marginLayoutParams);
            this.mTopBackgroundView.setTag(Integer.valueOf(blackOriginHeight == 0 ? 0 : i));
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mTopBackgroundView.getLayoutParams();
            marginLayoutParams2.height = Math.max(i5, i);
            this.mTopBackgroundView.setLayoutParams(marginLayoutParams2);
            if (!Display.fitDisplayFat() || !o000Oo0.OooO00o.o000o0o0().o00Oo000() || this.mIsExtraMenuShowing) {
                MiThemeCompat.getOperationTopMenu().getExtraMenuAnimator(this.mIsExtraMenuShowing, this.mTopConfigViewGroup, this.mTopBackgroundView, i5, i, i2, i3, this.mDegree, animatorListener);
                return;
            }
            this.mTopBackgroundView.setBackgroundAlphaAndRadius(i3, ShapeBackGroundView.RADIUS, i);
            AnimState animState3 = new AnimState("expand_start");
            ViewProperty viewProperty3 = ViewProperty.TRANSLATION_Y;
            AnimState animStateAdd = animState3.add(viewProperty3, -200.0d);
            ViewProperty viewProperty4 = ViewProperty.SCALE_X;
            double d = 0.8f;
            AnimState animStateAdd2 = animStateAdd.add(viewProperty4, d);
            ViewProperty viewProperty5 = ViewProperty.SCALE_Y;
            AnimState animStateAdd3 = animStateAdd2.add(viewProperty5, d);
            double d2 = 1.0f;
            Folme.useAt(this.mTopBackgroundView, this.mTopConfigViewGroup).state().setTo(animStateAdd3).to(new AnimState("expand_end").add(viewProperty3, 0.0d).add(viewProperty4, d2).add(viewProperty5, d2), new AnimConfig().setEase(-2, 0.9f, 0.3f));
            IStateStyle iStateStyleState3 = Folme.useAt(this.mTopBackgroundView, this.mTopConfigViewGroup).state();
            AnimState animState4 = new AnimState("expand_start_alpha");
            ViewProperty viewProperty6 = ViewProperty.ALPHA;
            iStateStyleState3.setTo(animState4.add(viewProperty6, 0.0d)).to(new AnimState("expand_end_alpha").add(viewProperty6, 1.0d), new AnimConfig().setEase(6, 200.0f));
        }
    }

    private void changeTopAlertForAccessibility(boolean z) {
        if (Util.isAccessible()) {
            this.mTopAlertLayout.setFocusableInTouchMode(z);
            this.mTopAlertLayout.setImportantForAccessibility(z ? 1 : 2);
        }
    }

    private void checkFeatureState() {
        String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(this.mCurrentMode);
        if (TextUtils.isEmpty(featureNameByLocalMode) || MultiFeatureManager.impl2().hasFeatureInstalled(featureNameByLocalMode)) {
            return;
        }
        animateViews(-1, false, this.mTopConfigMenu);
        if (this.mVMFeature == null) {
            VMFeature vMFeature = (VMFeature) DataRepository.dataItemObservable().get(VMFeature.class);
            this.mVMFeature = vMFeature;
            vMFeature.startObservable(this, new Consumer() { // from class: com.android.camera.fragment.top.o00O0000
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws Exception {
                    this.f4619o0000o.lambda$checkFeatureState$29((RxData.DataWrap) obj);
                }
            });
        }
    }

    private void configBottomPopupTips(final boolean z) {
        if ((o000Oo0.OooO00o.o000o0o0().o00ooO00() && DataRepository.dataItemGlobal().isNormalIntent()) || o000Oo0.OooO00o.o000o0o0().o00o0oO0()) {
            BottomPopupTips.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o00O00o0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f4623o0000o.lambda$configBottomPopupTips$28(z, (BottomPopupTips) obj);
                }
            });
        }
    }

    private void configDetectionRectState() {
        SlowMotionViewProtocol.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o00O000
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f4618o0000o.lambda$configDetectionRectState$24((SlowMotionViewProtocol) obj);
            }
        });
    }

    private void configTopCoverBackground(PaintConditionReferred paintConditionReferred, List<Completable> list, int i, int i2) {
        int i3;
        int topMaskTargetHeight = Display.fitDisplayFat() ? 0 : paintConditionReferred.getTopMaskTargetHeight();
        this.mTopBackgroundView.setBlackOriginHeight(topMaskTargetHeight);
        if (isExtraMenuShowing()) {
            this.mTopBackgroundView.setVisibility(0);
            if (topMaskTargetHeight == 0) {
                topMaskTargetHeight = 0;
            } else {
                topMaskTargetHeight = isLandScape() ? this.mDefaultMenuLandHeight : this.mTopExtraMenuHeight;
            }
            i3 = FlashHalo.getInstance().getHaloEnable() ? 255 : 153;
            this.mTopBackgroundView.setVisibility(0);
        } else {
            this.mTopBackgroundView.setCurrentRadius(0);
            this.mTopBackgroundView.setVisibility(4);
            i3 = 0;
        }
        this.mTopBackgroundView.setBackgroundAlpha(i3);
        this.mTopBackgroundView.updateThemeStyle(i3, i2);
        Integer num = (Integer) this.mTopBackgroundView.getTag();
        if (num == null || num.intValue() != topMaskTargetHeight) {
            this.mTopBackgroundView.setTag(Integer.valueOf(topMaskTargetHeight));
            if ((topMaskTargetHeight > this.mTopBackgroundView.getCurrentMaskHeight()) || i == 254) {
                this.mTopBackgroundView.setMaskSpecificHeight(topMaskTargetHeight, list, list != null);
            } else if (list == null) {
                this.mTopBackgroundView.setMaskSpecificHeight(topMaskTargetHeight, list, list != null);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void configTopCoverVerticalOffset(PaintConditionReferred paintConditionReferred, List<Completable> list, boolean z, boolean z2) {
        int topMaskTargetHeight;
        final int currentTopVerticalOffset;
        if (Display.fitDisplayFat() && isExtraMenuShowing() && (topMaskTargetHeight = paintConditionReferred.getTopMaskTargetHeight()) != (currentTopVerticalOffset = this.mTopBackgroundView.getCurrentTopVerticalOffset())) {
            if (topMaskTargetHeight < currentTopVerticalOffset && z2) {
                return;
            }
            final int i = topMaskTargetHeight - currentTopVerticalOffset;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mTopBackgroundView.getLayoutParams();
            if (topMaskTargetHeight > currentTopVerticalOffset) {
                marginLayoutParams.height += i;
            }
            ((ViewGroup.MarginLayoutParams) this.mTopConfigViewGroup.getLayoutParams()).height += i;
            final int currentHeight = this.mTopBackgroundView.getCurrentHeight();
            final int paddingTop = this.mTopExtraMenu.getPaddingTop();
            this.mExtraAdapter.setAnimateHeight(0);
            if (z) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.setInterpolator(new CubicEaseOutInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.fragment.top.oOO00O
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        this.f4637OooO00o.lambda$configTopCoverVerticalOffset$25(currentTopVerticalOffset, i, currentHeight, paddingTop, valueAnimator);
                    }
                });
                if (list != null) {
                    list.add(Completable.create(new CommonAnimatorOnSubScribe(valueAnimatorOfFloat)));
                } else {
                    valueAnimatorOfFloat.start();
                }
            } else {
                this.mTopBackgroundView.setTopVerticalOffset(topMaskTargetHeight);
                this.mTopBackgroundView.setCurrentHeight(currentHeight + i);
                this.mTopBackgroundView.invalidate();
                RecyclerView recyclerView = this.mTopExtraMenu;
                recyclerView.setPadding(recyclerView.getPaddingLeft(), paddingTop + i, this.mTopExtraMenu.getPaddingRight(), this.mTopExtraMenu.getPaddingBottom());
                if (this.mLlTimerMenu.getVisibility() == 0) {
                    LinearLayout linearLayout = this.mLlTimerMenu;
                    linearLayout.setPadding(linearLayout.getPaddingLeft(), this.mTopExtraMenu.getPaddingTop(), this.mLlTimerMenu.getPaddingRight(), this.mLlTimerMenu.getPaddingBottom());
                }
                if (this.mReferencelineMenu.getVisibility() == 0) {
                    LinearLayout linearLayout2 = this.mReferencelineMenu;
                    linearLayout2.setPadding(linearLayout2.getPaddingLeft(), this.mTopExtraMenu.getPaddingTop(), this.mReferencelineMenu.getPaddingRight(), this.mReferencelineMenu.getPaddingBottom());
                }
            }
            int i2 = this.mTopExtraMenuHeight + i;
            this.mTopExtraMenuHeight = i2;
            this.mTopExtraMenu.setTag(R.id.menu_vertical_height, Integer.valueOf(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void directHiddenExtraMenu() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mTopConfigViewGroup.getLayoutParams();
        int i = marginLayoutParams.height;
        int i2 = this.mTopConfigMenuHeight;
        if (i == i2) {
            return;
        }
        marginLayoutParams.height = i2;
        this.mTopConfigViewGroup.setLayoutParams(marginLayoutParams);
        int blackOriginHeight = this.mTopBackgroundView.getBlackOriginHeight();
        this.mTopBackgroundView.setTag(Integer.valueOf(blackOriginHeight));
        this.mTopBackgroundView.setCurrentHeight(blackOriginHeight);
        this.mTopBackgroundView.setMaskSpecificHeight(blackOriginHeight, null, false);
        this.mTopBackgroundView.setCurrentRadius(0);
        this.mTopBackgroundView.setBackgroundAlpha(0);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mTopBackgroundView.getLayoutParams();
        marginLayoutParams2.height = this.mTopBackgroundHeight;
        this.mTopBackgroundView.setLayoutParams(marginLayoutParams2);
        animateViews(1, false, this.mTopConfigMenu);
        RecyclerView recyclerView = this.mTopExtraMenu;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout linearLayout = this.mLlTimerMenu;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.mReferencelineMenu;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        this.mIsExtraMenuShowing = false;
        changeTopAlertForAccessibility(true);
        FlashHalo.getInstance().reConfigScreenHaloRequest(this.mCurrentMode, false, false, false);
        this.mIsShowExtraTimerMenu = false;
        this.mIsShowExtraReferenceLineMenu = false;
    }

    private void enableAllDisabledMenuItem() {
        SparseBooleanArray sparseBooleanArray = this.mDisabledFunctionMenu;
        if (sparseBooleanArray == null || sparseBooleanArray.size() == 0) {
            return;
        }
        int size = this.mDisabledFunctionMenu.size();
        for (int i = 0; i < size; i++) {
            ImageView topImage = getTopImage(this.mDisabledFunctionMenu.keyAt(i));
            if (topImage != null) {
                AlphaInOnSubscribe.directSetResult(topImage);
            }
        }
        this.mDisabledFunctionMenu.clear();
    }

    private Drawable getAiSceneDrawable(int i) {
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(MiThemeCompat.getOperationTop().getAiArrays());
        Drawable drawable = (i < 0 || i >= typedArrayObtainTypedArray.length()) ? null : typedArrayObtainTypedArray.getDrawable(i);
        typedArrayObtainTypedArray.recycle();
        return drawable;
    }

    private Drawable getAiSceneShadowDrawable(int i) {
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(MiThemeCompat.getOperationTop().getAiArraysShadow());
        Drawable drawable = (i < 0 || i >= typedArrayObtainTypedArray.length()) ? null : typedArrayObtainTypedArray.getDrawable(i);
        typedArrayObtainTypedArray.recycle();
        return drawable;
    }

    private int getFlashConfigItemIndexInTop(int i) {
        ImageView topImage = getTopImage(i);
        if (topImage == null) {
            return -1;
        }
        return this.mSupportedConfigs.indexOf((TopConfigItem) topImage.getTag());
    }

    private int getInitialMargin(TopConfigItem topConfigItem, ImageView imageView, int i) {
        List<TopConfigItem> list = this.mSupportedConfigs;
        int configsSize = list == null ? 0 : getConfigsSize(list);
        if (configsSize <= 0) {
            return 0;
        }
        int index = topConfigItem.getIndex();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.gravity = 0;
        int gravity = GravityCompat.END;
        if (configsSize == 1) {
            layoutParams.leftMargin = 0;
            if (topConfigItem.getGravity() != 0) {
                gravity = topConfigItem.getGravity();
            }
            layoutParams.gravity = gravity;
            imageView.setLayoutParams(layoutParams);
            return 0;
        }
        int gravity2 = GravityCompat.START;
        if (configsSize == 2) {
            if (index == 0) {
                layoutParams.leftMargin = 0;
                if (topConfigItem.getGravity() != 0) {
                    gravity2 = topConfigItem.getGravity();
                }
                layoutParams.gravity = gravity2;
            } else if (index == 1) {
                layoutParams.leftMargin = 0;
                if (topConfigItem.getGravity() != 0) {
                    gravity = topConfigItem.getGravity();
                }
                layoutParams.gravity = gravity;
            }
            this.mSpacesItemWidth = (Display.getTopBarWidth(getContext()) - (getConfigsSize(this.mSupportedConfigs) * i)) / (configsSize - 1);
            imageView.setLayoutParams(layoutParams);
            return 0;
        }
        if (index == 0) {
            layoutParams.leftMargin = 0;
            layoutParams.gravity = GravityCompat.START;
            imageView.setLayoutParams(layoutParams);
            return 0;
        }
        int i2 = configsSize - 1;
        if (index != i2) {
            int topBarWidth = (Display.getTopBarWidth(getContext()) - (getConfigsSize(this.mSupportedConfigs) * i)) / i2;
            this.mSpacesItemWidth = topBarWidth;
            return (topBarWidth * index) + (index * i);
        }
        layoutParams.leftMargin = 0;
        layoutParams.gravity = GravityCompat.END;
        imageView.setLayoutParams(layoutParams);
        return 0;
    }

    private int getMenuViewBackgroundHeight(View view) {
        int iIntValue = this.mTopExtraMenuHeight;
        int iIntValue2 = this.mDefaultMenuLandHeight;
        if (view.getTag(R.id.menu_vertical_height) != null) {
            iIntValue = ((Integer) view.getTag(R.id.menu_vertical_height)).intValue();
        }
        if (view.getTag(R.id.menu_land_height) != null) {
            iIntValue2 = ((Integer) view.getTag(R.id.menu_land_height)).intValue();
        }
        if (iIntValue2 == this.mDefaultMenuLandHeight) {
            ViewCompat.setTranslationX(view, 0.0f);
            ViewCompat.setTranslationY(view, 0.0f);
            view.setPivotX(Display.getAppBoundWidth() / 2);
            int i = this.mDegree;
            view.setPivotY((i == 0 || i == 180) ? iIntValue / 2 : this.mDefaultMenuLandHeight / 2);
            ViewCompat.setRotation(view, this.mDegree);
            int i2 = this.mDegree;
            return (i2 == 0 || i2 == 180) ? iIntValue : this.mDefaultMenuLandHeight;
        }
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        int paddingLeft = this.mTopExtraMenu.getPaddingLeft();
        int paddingTop = this.mTopExtraMenu.getPaddingTop();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.top_config_extra_recyclerview_marginBottom);
        ViewCompat.setRotation(view, this.mDegree);
        int i3 = this.mDegree;
        if (i3 == 0) {
            if (this.mIsRTL) {
                ViewCompat.setTranslationX(view, Display.getAppBoundWidth() - iIntValue2);
            } else {
                ViewCompat.setTranslationX(view, 0.0f);
            }
            ViewCompat.setTranslationY(view, 0.0f);
        } else if (i3 == 90) {
            ViewCompat.setTranslationX(view, (Display.getAppBoundWidth() + paddingTop) - paddingLeft);
            ViewCompat.setTranslationY(view, paddingTop - paddingLeft);
        } else if (i3 == 180) {
            if (this.mIsRTL) {
                ViewCompat.setTranslationX(view, iIntValue2);
            } else {
                ViewCompat.setTranslationX(view, Display.getAppBoundWidth());
            }
            ViewCompat.setTranslationY(view, (iIntValue + paddingTop) - dimensionPixelSize);
        } else if (i3 == 270) {
            ViewCompat.setTranslationX(view, paddingLeft - paddingTop);
            ViewCompat.setTranslationY(view, (iIntValue2 + paddingTop) - paddingLeft);
        }
        int i4 = this.mDegree;
        return (i4 == 0 || i4 == 180) ? iIntValue : (iIntValue2 + paddingTop) - paddingLeft;
    }

    private FragmentTopAlert getTopAlert() {
        FragmentTopAlert fragmentTopAlert = this.mFragmentTopAlert;
        if (fragmentTopAlert == null) {
            Log.d(TAG, "getTopAlert(): fragment is null" + this.mDegree, new Object[0]);
            return null;
        }
        if (fragmentTopAlert.isAdded()) {
            return this.mFragmentTopAlert;
        }
        this.mFragmentTopAlert.setDegree(this.mDegree);
        Log.d(TAG, "getTopAlert(): fragment is not added yet" + this.mDegree, new Object[0]);
        return null;
    }

    private void initExtraMenu(boolean z) {
        boolean z2 = false;
        int i = Display.fitDisplayFat() ? Util.getDisplayRect().top : 0;
        this.mTopBackgroundView.setTopVerticalOffset(i);
        int dimensionPixelSize = i + getResources().getDimensionPixelSize(R.dimen.top_config_extra_recyclerview_margintop);
        RecyclerView recyclerView = this.mTopExtraMenu;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), dimensionPixelSize, this.mTopExtraMenu.getPaddingRight(), this.mTopExtraMenu.getPaddingBottom());
        if (z) {
            return;
        }
        ExtraAdapter extraAdapter = new ExtraAdapter(getContext(), this.mAppController.get().getModeUI().getExtraTopConfigItems(), this, this, this.mDegree);
        this.mExtraAdapter = extraAdapter;
        int itemCount = extraAdapter.getItemCount(1);
        int itemCount2 = this.mExtraAdapter.getItemCount(2);
        int totalRow = this.mExtraAdapter.getTotalRow(2);
        this.mTopExtraMenuHeight = getResources().getDimensionPixelSize(R.dimen.top_config_extra_recyclerview_marginBottom) + dimensionPixelSize + (getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.top_config_extra_mulit_item_height)) * itemCount) + (getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.top_config_extra_toggle_item_height)) * totalRow);
        this.mExtraAdapter.setRowHeightLists(itemCount, totalRow, getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.top_config_extra_mulit_item_height)), getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.top_config_extra_toggle_item_height)));
        this.mTopExtraMenu.getRecycledViewPool().setMaxRecycledViews(2, itemCount2);
        this.mTopExtraMenu.getRecycledViewPool().setMaxRecycledViews(1, itemCount);
        ((SimpleItemAnimator) this.mTopExtraMenu.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mTopExtraMenu.setAdapter(this.mExtraAdapter);
        final int integer = getResources().getInteger(R.integer.back_top_extra_column_count);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), integer);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.android.camera.fragment.top.FragmentTopConfig.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i2) {
                if (FragmentTopConfig.this.mExtraAdapter.getItemViewType(i2) == 1) {
                    return integer;
                }
                return 1;
            }
        });
        this.mTopExtraMenu.setLayoutManager(gridLayoutManager);
        this.mTopExtraMenu.setFocusable(false);
        this.mExtraAdapter.setAnimateHeight((!Display.fitDisplayFat() || this.mIsExtraMenuShowing) ? (this.mTopExtraMenuHeight - this.mTopConfigMenuHeight) - i : 0);
        this.mTopExtraMenu.setVisibility(0);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.top_config_extra_recyclerview_marginBottom) + dimensionPixelSize + (getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.top_config_extra_mulit_item_height)) * 2) + (getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.top_config_extra_toggle_item_height)) * 2);
        this.mDefaultMenuLandHeight = dimensionPixelSize2;
        int iMax = Math.max(dimensionPixelSize2, Display.getAppBoundWidth());
        this.mDefaultMenuLandHeight = iMax;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mTopExtraMenu.getLayoutParams();
        if (Display.fitDisplayFat() && o000Oo0.OooO00o.o000o0o0().o00Oo000()) {
            layoutParams.width = Display.getAppBoundWidth() - (Display.getBackgroundLeftMargin() * 2);
            layoutParams.gravity = 1;
        } else {
            layoutParams.gravity = 0;
            if (itemCount != 0 || itemCount2 >= integer) {
                z2 = itemCount + totalRow == integer;
                layoutParams.width = -1;
            } else {
                iMax = (((Display.getAppBoundWidth() - (this.mTopExtraMenu.getPaddingLeft() * 2)) / integer) * itemCount2) + (this.mTopExtraMenu.getPaddingLeft() * 2);
                layoutParams.width = iMax;
                this.mTopExtraMenu.setLayoutManager(new GridLayoutManager(getContext(), itemCount2));
            }
        }
        this.mTopExtraMenu.setTag(R.id.menu_land_height, Integer.valueOf(iMax));
        this.mTopExtraMenu.setTag(R.id.menu_vertical_height, Integer.valueOf(this.mTopExtraMenuHeight));
        this.mTopExtraMenu.setTag(R.id.menu_square, Boolean.valueOf(z2));
    }

    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    private void initExtraTimerBurstMenu() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mLlTimerMenu.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mTopExtraMenu.getLayoutParams();
        this.mTopTimerBurstToolHight = getResources().getDimensionPixelSize(R.dimen.top_config_extra_recyclerview_marginBottom) + this.mTopExtraMenu.getPaddingTop() + (getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.top_config_extra_mulit_item_height)) * 2) + (getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.top_config_extra_toggle_item_height)) * 2);
        marginLayoutParams.width = Display.fitDisplayFat() ? marginLayoutParams2.width : -1;
        marginLayoutParams.height = this.mTopTimerBurstToolHight;
        LinearLayout linearLayout = this.mLlTimerMenu;
        linearLayout.setPadding(linearLayout.getPaddingLeft(), this.mTopExtraMenu.getPaddingTop(), this.mLlTimerMenu.getPaddingRight(), this.mLlTimerMenu.getPaddingBottom());
        int timerBurstTotalCount = CameraSettings.getTimerBurstTotalCount();
        int timerBurstInterval = CameraSettings.getTimerBurstInterval();
        if (this.mCurrentMode == 167) {
            this.mTvShotInterval.setText(getString(R.string.timer_burst_manu_param_interval));
        } else {
            this.mTvShotInterval.setText(getString(R.string.timer_burst_param_interval));
        }
        this.mTvShotInterval.setTextColor(ThemeResource.getInstance().getColor(R.color.menu_text_normal));
        this.mTvShotCount.setTextColor(ThemeResource.getInstance().getColor(R.color.menu_text_normal));
        this.mImageViewBack.getDrawable().setTint(ThemeResource.getInstance().getColor(R.color.top_config_vector_back));
        if (Util.isAccessible()) {
            this.mImageViewBack.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o00O0O00
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4626o0000o.lambda$initExtraTimerBurstMenu$21();
                }
            }, 100L);
        }
        this.mCustomSeekBarInterval.initSeekBarConfig(TimerBurstController.timeInterval, timerBurstInterval, CameraSettings.getTimerBurstViewX(CameraSettings.KEY_CAMERA_TIMER_BURST_INTERVAL), 1, "S", false);
        this.mCustomSeekBarInterval.setSeekBarValueListener(DataRepository.dataItemLive().getTimerBurstController());
        this.mCustomSeekBarCount.initSeekBarConfig(TimerBurstController.shotCount, timerBurstTotalCount / 10, CameraSettings.getTimerBurstViewX(CameraSettings.KEY_CAMERA_TIMER_BURST_TOTAL_COUNT), 10, "", true);
        this.mCustomSeekBarCount.setSeekBarValueListener(DataRepository.dataItemLive().getTimerBurstController());
        this.mLayoutCount.setContentDescription(getResources().getQuantityString(R.plurals.accessibility_timer_burst_count, timerBurstTotalCount, Integer.valueOf(timerBurstTotalCount)));
        this.mLayoutInterval.setContentDescription(getResources().getQuantityString(R.plurals.accessibility_timer_burst_interval, timerBurstInterval, Integer.valueOf(timerBurstInterval)));
        this.mLayoutCount.getLayoutParams().height = getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.timer_menu_ll_shot_count_height));
        this.mLayoutInterval.getLayoutParams().height = getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.timer_menu_ll_shot_interval_height));
        this.mLayoutCount.setPadding(0, getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.timer_menu_ll_shot_count_padding_top)), 0, 0);
        this.mLayoutInterval.setPadding(0, getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.timer_menu_ll_shot_interval_margin_top)), 0, 0);
        this.mLlTimerMenu.setTag(R.id.menu_land_height, Integer.valueOf(this.mDefaultMenuLandHeight));
        this.mLlTimerMenu.setTag(R.id.menu_vertical_height, Integer.valueOf(this.mTopTimerBurstToolHight));
        this.mLlTimerMenu.setTag(R.id.menu_square, Boolean.TRUE);
        updateTimerBurstTitle();
    }

    private void initReferenceLineMenu(View view) {
        ((ViewGroup.MarginLayoutParams) this.mReferencelineMenu.getLayoutParams()).width = Display.fitDisplayFat() ? ((ViewGroup.MarginLayoutParams) this.mTopExtraMenu.getLayoutParams()).width : -1;
        LinearLayout linearLayout = this.mReferencelineMenu;
        linearLayout.setPadding(linearLayout.getPaddingLeft(), this.mTopExtraMenu.getPaddingTop(), this.mReferencelineMenu.getPaddingRight(), this.mReferencelineMenu.getPaddingBottom());
        this.mReferenceLineTitle.setTextColor(ThemeResource.getInstance().getColor(R.color.menu_text_normal));
        this.mReferencelineBack.getDrawable().setTint(ThemeResource.getInstance().getColor(R.color.top_config_vector_back));
        if (Util.isAccessible()) {
            this.mReferencelineBack.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o00
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4583o0000o.lambda$initReferenceLineMenu$22();
                }
            }, 100L);
        }
        List<TopConfigItem> subTopConfigItems = ((TopConfigItem) view.getTag()).getSubTopConfigItems();
        final int integer = getResources().getInteger(R.integer.back_top_extra_column_count);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), integer);
        this.mRTExtraAdapter = new ExtraAdapter(getContext(), subTopConfigItems, this, this, this.mDegree);
        this.mReferenceRecyclerView.getRecycledViewPool().setMaxRecycledViews(2, this.mRTExtraAdapter.getItemCount(2));
        this.mReferenceRecyclerView.getRecycledViewPool().setMaxRecycledViews(1, this.mRTExtraAdapter.getItemCount(1));
        ((SimpleItemAnimator) this.mReferenceRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mReferenceRecyclerView.setAdapter(this.mRTExtraAdapter);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.android.camera.fragment.top.FragmentTopConfig.4
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                if (FragmentTopConfig.this.mRTExtraAdapter.getItemViewType(i) == 1) {
                    return integer;
                }
                return 1;
            }
        });
        this.mReferenceRecyclerView.setLayoutManager(gridLayoutManager);
        this.mReferenceRecyclerView.setFocusable(false);
        this.mTopReferenceToolHight = this.mTopExtraMenu.getPaddingTop() + getResources().getDimensionPixelSize(R.dimen.reference_line_menu_top_navigation_layout_height) + getResources().getDimensionPixelSize(R.dimen.reference_line_menu_config_extra_recyclerview_margin_top) + (this.mRTExtraAdapter.getTotalRow(1) * getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.top_config_extra_mulit_item_height))) + (this.mRTExtraAdapter.getTotalRow(2) * getResources().getDimensionPixelSize(MiThemeCompat.getOperationTopMenu().getTopMenuRes(getContext(), R.dimen.top_config_extra_toggle_item_height))) + getResources().getDimensionPixelSize(R.dimen.top_config_extra_recyclerview_marginBottom);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mReferenceRecyclerView.getLayoutParams();
        marginLayoutParams.height = this.mTopReferenceToolHight;
        this.mReferenceRecyclerView.setLayoutParams(marginLayoutParams);
        this.mReferencelineMenu.setTag(R.id.menu_land_height, Integer.valueOf(this.mDefaultMenuLandHeight));
        this.mReferencelineMenu.setTag(R.id.menu_vertical_height, Integer.valueOf(this.mTopReferenceToolHight));
        this.mReferencelineMenu.setTag(R.id.menu_square, Boolean.FALSE);
    }

    private void initSnapNumAnimator() {
        AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(getContext(), R.animator.zoom_button_zoom_in);
        this.mZoomInAnimator = animatorSet;
        animatorSet.setTarget(this.mMultiSnapNum);
        this.mZoomInAnimator.setInterpolator(new QuadraticEaseInOutInterpolator());
        AnimatorSet animatorSet2 = (AnimatorSet) AnimatorInflater.loadAnimator(getContext(), R.animator.zoom_button_zoom_out);
        this.mZoomOutAnimator = animatorSet2;
        animatorSet2.setTarget(this.mMultiSnapNum);
        this.mZoomOutAnimator.setInterpolator(new QuadraticEaseInOutInterpolator());
    }

    private void initTopView() {
        int[] iArr = {R.id.top_config_00, R.id.top_config_01, R.id.top_config_02, R.id.top_config_03, R.id.top_config_04, R.id.top_config_05, R.id.top_config_06, R.id.top_config_07, R.id.top_config_08, R.id.top_config_09, R.id.top_config_10, R.id.top_config_11, R.id.top_config_12};
        this.mConfigViews = new ArrayList();
        for (int i = 0; i < 13; i++) {
            ColorImageView colorImageView = (ColorImageView) this.mTopConfigMenu.findViewById(iArr[i]);
            colorImageView.setOnClickListener(this);
            MiThemeCompat.getOperationTop().getTopConfigTint(colorImageView);
            this.mConfigViews.add(colorImageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkFeatureState$29(RxData.DataWrap dataWrap) throws Exception {
        onInstallStateChanged((HashMap) dataWrap.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configBottomPopupTips$28(boolean z, BottomPopupTips bottomPopupTips) {
        bottomPopupTips.updateTipState(z ? this.mCurrentAiSceneLevel : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configDetectionRectState$24(SlowMotionViewProtocol slowMotionViewProtocol) {
        slowMotionViewProtocol.motionViewState(CameraSettings.isAlgo3840AndMotionDetection(this.mCurrentMode) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configTopCoverVerticalOffset$25(int i, int i2, int i3, int i4, ValueAnimator valueAnimator) {
        int iFloatValue = (int) (i + (i2 * ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        this.mTopBackgroundView.setTopVerticalOffset(iFloatValue);
        int i5 = iFloatValue - i;
        this.mTopBackgroundView.setCurrentHeight(i3 + i5);
        this.mTopBackgroundView.invalidate();
        RecyclerView recyclerView = this.mTopExtraMenu;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), i4 + i5, this.mTopExtraMenu.getPaddingRight(), this.mTopExtraMenu.getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$expandExtraView$34(View view) {
        onBackEvent(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initExtraTimerBurstMenu$21() {
        this.mImageViewBack.sendAccessibilityEvent(128);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initReferenceLineMenu$22() {
        this.mReferencelineBack.sendAccessibilityEvent(128);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyExtraMenuVisibilityChange$27(boolean z, DualController dualController) {
        if (z && Display.isSupportLandscape()) {
            dualController.hideAllPanel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClick$0(View view) {
        if (isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClickByExtraMenu$1(View view) {
        if (isAdded()) {
            view.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onExpandValueChange$11(ImageView imageView) {
        if (isAdded()) {
            imageView.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onExpandValueChange$13(ImageView imageView) {
        if (isAdded()) {
            imageView.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onExpandValueChange$15(ImageView imageView) {
        if (isAdded()) {
            imageView.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onExpandValueChange$17(ImageView imageView) {
        if (isAdded()) {
            imageView.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onExpandValueChange$19(ImageView imageView) {
        if (isAdded()) {
            imageView.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onExpandValueChange$6(ImageView imageView) {
        if (isAdded()) {
            imageView.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onExpandValueChange$9(ImageView imageView) {
        if (isAdded()) {
            imageView.sendAccessibilityEvent(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$provideRotateItem$30(List list, ImageView imageView) {
        Object tag = imageView.getTag();
        if ((tag instanceof TopConfigItem) && ((TopConfigItem) tag).getConfigItem() == 169) {
            return;
        }
        list.add(imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$provideRotateItem$31(int i, List list, ImageView imageView) {
        Object tag = imageView.getTag();
        if ((tag instanceof TopConfigItem) && ((TopConfigItem) tag).getConfigItem() == 217) {
            return;
        }
        if ((i == 90 || i == 270) && imageView.getRotation() != i) {
            list.add(imageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTopImageResource$23(ImageView imageView, TopConfigItem topConfigItem, TopItemResource topItemResource) {
        if (isAdded()) {
            showJsonAnimation(imageView, topConfigItem.getConfigItem(), topItemResource);
        }
    }

    private void notifyExtraMenuVisibilityChange(final boolean z) {
        TopConfigProtocol.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o000O0O0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((TopConfigProtocol) obj).onExtraMenuVisibilityChange(z);
            }
        });
        DualController.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o000O
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                FragmentTopConfig.lambda$notifyExtraMenuVisibilityChange$27(z, (DualController) obj);
            }
        });
    }

    private void onClickByExtraMenu(final View view) {
        boolean z;
        int displayTitleString;
        boolean zIsUltraPixelOn;
        Object tag = view.getTag();
        if (!(tag instanceof TopConfigItem)) {
            StringBuilder sb = new StringBuilder();
            sb.append("extra menu click exception:");
            sb.append(new RuntimeException("invalid tag: " + getResources().getResourceEntryName(view.getId())));
            Log.e(TAG, sb.toString(), new Object[0]);
            return;
        }
        final int configItem = ((TopConfigItem) tag).getConfigItem();
        if (Util.isAccessible()) {
            boolean zIsSwitchOn = DataRepository.dataItemRunning().isSwitchOn("pref_speech_shutter");
            if (configItem != 209) {
                if (configItem == 237) {
                    zIsUltraPixelOn = DataRepository.dataItemConfig().getComponentConfigRaw().isSwitchOn(this.mCurrentMode);
                    displayTitleString = R.string.pref_camera_picture_format_entry_raw;
                } else if (configItem == 251) {
                    zIsUltraPixelOn = CameraSettings.isCinematicAspectRatioEnabled(this.mCurrentMode);
                    displayTitleString = R.string.moive_frame;
                } else if (configItem == 255) {
                    ComponentRunningMacroMode componentRunningMacroMode = DataRepository.dataItemRunning().getComponentRunningMacroMode();
                    displayTitleString = componentRunningMacroMode.getResText();
                    zIsUltraPixelOn = componentRunningMacroMode.isSwitchOn(this.mCurrentMode);
                } else if (configItem != 262) {
                    zIsUltraPixelOn = false;
                    z = false;
                    displayTitleString = -1;
                } else {
                    z = true;
                    displayTitleString = R.string.speech_shutter_tip;
                    zIsUltraPixelOn = zIsSwitchOn;
                }
                z = true;
            } else {
                z = true;
                displayTitleString = DataRepository.dataItemRunning().getComponentUltraPixel().getDisplayTitleString();
                zIsUltraPixelOn = CameraSettings.isUltraPixelOn();
            }
            if (!o000Oo0.OooO00o.o000o0o0().o0O0O0oo() || (configItem != 262 && (!zIsSwitchOn || !z))) {
                view.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o00000O
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4587o0000o.lambda$onClickByExtraMenu$1(view);
                    }
                }, 500L);
            } else if (displayTitleString != -1) {
                TTSHelper tTSHelper = ((AppController) getActivity()).getTTSHelper();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(getString(displayTitleString));
                sb2.append(t.b);
                sb2.append(getString(zIsUltraPixelOn ? R.string.accessibility_closed : R.string.accessibility_open));
                TTSHelper.speakingTextInTalkbackMode(tTSHelper, sb2.toString());
            }
        }
        LogU.i(TAG, String.format(Locale.ENGLISH, "top config onClickByExtraMenu, ConfigItem=0x%x", Integer.valueOf(configItem)));
        if (configItem != 170) {
            if (configItem == 219 && view.getId() == R.id.rl_item_top_config_description) {
                showExtraReferenceLineMenu(view);
                DataRepository.dataItemGlobal().putBoolean(CameraSettings.KEY_REFERENCE_LINE, false);
                ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o000OO00
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((ConfigChanges) obj).onConfigChanged(219);
                    }
                });
                return;
            }
        } else if (view.getId() == R.id.rl_item_top_config_description) {
            showExtraTimerBurstMenu();
            CameraSettings.setTimerBurstEnable(false);
            ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o000
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((ConfigChanges) obj).onConfigChanged(170);
                }
            });
            return;
        }
        ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o00O00O
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((ConfigChanges) obj).onConfigChanged(configItem);
            }
        });
        ExtraAdapter extraAdapter = this.mExtraAdapter;
        if (extraAdapter != null) {
            extraAdapter.notifyDataSetChanged();
        }
        ExtraAdapter extraAdapter2 = this.mRTExtraAdapter;
        if (extraAdapter2 != null) {
            extraAdapter2.notifyDataSetChanged();
        }
    }

    private void onInstallStateChanged(HashMap<String, Integer> map) {
        if (isAdded()) {
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (entry.getKey().equals(VMFeature.getFeatureNameByLocalMode(this.mCurrentMode))) {
                    int iIntValue = entry.getValue().intValue();
                    if (VMFeature.getScope(iIntValue) == 16 && iIntValue == 22) {
                        animateViews(1, false, this.mTopConfigMenu);
                    }
                }
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "supportAiEnhancedVideo", type = 2)
    private void reConfigTipOfAiEnhancedVideo() {
        if (DataRepository.dataItemRunning().getComponentRunningAiEnhancedVideo().isSwitchOn(this.mCurrentMode)) {
            alertAiEnhancedVideoHint(0, R.string.pref_camera_video_ai_scene_title);
        } else {
            alertAiEnhancedVideoHint(8, R.string.pref_camera_video_ai_scene_title);
        }
    }

    private void reConfigTipOfFlash(boolean z) {
        int i;
        if (isExtraMenuShowing() || (i = this.mCurrentMode) == 254 || i == 182) {
            return;
        }
        ComponentConfigFlash componentFlash = DataRepository.dataItemConfig().getComponentFlash();
        FragmentTopAlert topAlert = getTopAlert();
        if (componentFlash.isEmpty()) {
            return;
        }
        String componentValue = componentFlash.getComponentValue(this.mCurrentMode);
        this.flashOldValue = componentValue;
        if (componentFlash.isBanned()) {
            alertFlash(8, "0", false, z);
        } else if ("1".equals(componentValue) || ComponentConfigFlash.FLASH_VALUE_SCREEN_LIGHT_ON.equals(componentValue)) {
            alertFlash(0, "1", false, z);
        } else if ("2".equals(componentValue) || ComponentConfigFlash.FLASH_VALUE_SCREEN_HALO.equals(componentValue)) {
            alertFlash(0, "2", false, z);
        } else if (ComponentConfigFlash.FLASH_VALUE_FRONT_SOFT_LIGHT_ADJUST.equals(componentValue)) {
            alertFlash(0, ComponentConfigFlash.FLASH_VALUE_FRONT_SOFT_LIGHT_ADJUST, false, z);
        } else if (topAlert != null && !topAlert.isFlashShowing() && !TopConfigUtils.isFlashActivated(this.mCurrentMode)) {
            alertFlash(8, "1", false, z);
        }
        recheckFlashFrontAdjust(componentValue);
    }

    private void reConfigTipOfMusicHint(boolean z) {
        if (this.mCurrentMode != 183) {
            alertTopMusicHint(8, null);
        } else {
            if (isExtraMenuShowing()) {
                return;
            }
            String[] currentLiveMusic = CameraSettings.getCurrentLiveMusic();
            if (currentLiveMusic[1].isEmpty()) {
                return;
            }
            alertTopMusicHint(0, currentLiveMusic[1]);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportSubtitle", type = 0)
    private void reConfigTipOfSubtitle() {
        if (DataRepository.dataItemRunning().getComponentRunningSubtitle().isSwitchOn(this.mCurrentMode)) {
            alertSubtitleHint(0, R.string.pref_video_subtitle);
        } else {
            alertSubtitleHint(8, R.string.pref_video_subtitle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reInitAlertAction, reason: merged with bridge method [inline-methods] */
    public void lambda$reInitAlert$32(boolean z) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null) {
            return;
        }
        topAlert.setShow(true);
        reConfigTipOfFlash(z);
        reConfigTipOfMusicHint(z);
        alertUpdateValue(0, 0, null);
        updateLyingDirectHint(false, true);
        TopConfigProtocol.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o000O0Oo
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((TopConfigProtocol) obj).reShowHint();
            }
        });
        ConfigChanges configChangesImpl2 = ConfigChanges.impl2();
        if (configChangesImpl2 != null) {
            showTips(configChangesImpl2, true);
            configChangesImpl2.reCheckVideoUltraClearTip();
            configChangesImpl2.reCheckVideo4KHDR10P();
            configChangesImpl2.reCheckSuperNightVideo4KTip();
            configChangesImpl2.reCheckVideoHDR10Tip();
            configChangesImpl2.reCheckParameterResetTip(true);
            configChangesImpl2.reCheckParameterDescriptionTip();
            configChangesImpl2.reCheckVideoLog();
            configChangesImpl2.reCheckRaw();
            configChangesImpl2.reCheckFastMotion(true);
            configChangesImpl2.recheckVideoFps(false);
            configChangesImpl2.reCheckDocumentMode();
            configChangesImpl2.reCheckBeautyMode(DataRepository.dataItemRunning().getComponentRunningShine().isCurrentBeautyModeType());
            configChangesImpl2.reCheckDualVideoMode();
            configChangesImpl2.reCheckHanGestureDescTip();
            configChangesImpl2.reCheckAiAudioSingleDescTip();
            configChangesImpl2.reCheckAiAudioNewDescTip();
            configChangesImpl2.reCheckSpeechShutterDescTip();
            configChangesImpl2.reCheckAmbilight();
            configChangesImpl2.reCheckXXXMDescTip();
            configChangesImpl2.reCheckAmbientLightNeedFlshDescTip();
            configChangesImpl2.reCheckMimojiMode();
            resetTipsWidth();
        }
    }

    private boolean rotateExtraMenu() {
        View view;
        if (this.mIsShowExtraReferenceLineMenu) {
            ExtraAdapter extraAdapter = this.mRTExtraAdapter;
            if (extraAdapter != null) {
                extraAdapter.setDegree(this.mDegree);
            }
            view = this.mReferencelineMenu;
        } else if (this.mIsShowExtraTimerMenu) {
            view = this.mLlTimerMenu;
        } else {
            if (!this.mIsExtraMenuShowing) {
                return false;
            }
            ExtraAdapter extraAdapter2 = this.mExtraAdapter;
            if (extraAdapter2 != null) {
                extraAdapter2.setDegree(this.mDegree);
            }
            view = this.mTopExtraMenu;
        }
        animatorExtraMenuBackground(getMenuViewBackgroundHeight(view), false, true);
        Boolean bool = (Boolean) view.getTag(R.id.menu_square);
        if (bool == null || !bool.booleanValue()) {
            ViewCompat.setAlpha(view, 0.0f);
            ViewCompat.animate(view).setInterpolator(new CubicEaseOutInterpolator()).alpha(1.0f).setDuration(200L).start();
        } else {
            ViewCompat.setScaleX(view, MiThemeCompat.getOperationTopMenu().getScaleValue());
            ViewCompat.setScaleY(view, MiThemeCompat.getOperationTopMenu().getScaleValue());
            ViewCompat.animate(view).setInterpolator(new CubicEaseOutInterpolator()).scaleY(1.0f).scaleX(1.0f).setDuration(400L).start();
        }
        return true;
    }

    private void setShadowBackgroundResource(ImageView imageView, int i) {
        if (i > 0) {
            imageView.setBackgroundResource(i);
        } else {
            imageView.setBackground(null);
        }
    }

    @SuppressLint({"ResourceType"})
    private void setTopImageResource(final TopConfigItem topConfigItem, final ImageView imageView, int i, boolean z) {
        int configItem = topConfigItem.getConfigItem();
        if (configItem != 175) {
            if (configItem == 193) {
                if (!DataRepository.dataItemConfig().getComponentFlash().isEmpty() && !z) {
                    reConfigTipOfFlash(true);
                }
                topConfigItem.setEnable(!DataRepository.dataItemConfig().getComponentFlash().isDisabled(i));
            } else if (configItem == 220 && !z) {
                reConfigTipOfSubtitle();
            }
        } else if (!z) {
            reConfigTipOfAiEnhancedVideo();
        }
        final TopItemResource topItemResourceUpdateResource = topConfigItem.getResourceUpdater() == null ? null : topConfigItem.getResourceUpdater().updateResource(i);
        if (topItemResourceUpdateResource == null || topItemResourceUpdateResource.getNewImageResourceId() <= 0) {
            imageView.setImageDrawable(null);
            imageView.setBackground(null);
            return;
        }
        Drawable drawable = getResources().getDrawable(topItemResourceUpdateResource.getNewImageResourceId());
        int initialMargin = getInitialMargin(topConfigItem, imageView, drawable.getIntrinsicWidth());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        if (initialMargin > 0) {
            layoutParams.gravity |= GravityCompat.START;
            if (this.mIsRTL) {
                layoutParams.rightMargin = initialMargin;
            } else {
                layoutParams.leftMargin = initialMargin;
            }
        } else {
            layoutParams.setMarginStart(0);
        }
        layoutParams.gravity |= 16;
        imageView.setLayoutParams(layoutParams);
        if (DataRepository.dataItemRunning().getComponentRunningTopItemAnim().shouldEnableAnim(topConfigItem.getConfigItem(), this.mTopBarAnimationComponent, topItemResourceUpdateResource.isNeedExpand(), topItemResourceUpdateResource.getTopSelectedAnimID()) && imageView.isShown()) {
            if (!this.mIsExtraMenuShowing) {
                if (this.mTopBarAnimationComponent.isExpendViewVisible()) {
                    imageView.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o00000OO
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f4589o0000o.lambda$setTopImageResource$23(imageView, topConfigItem, topItemResourceUpdateResource);
                        }
                    }, 100L);
                } else {
                    showJsonAnimation(imageView, topConfigItem.getConfigItem(), topItemResourceUpdateResource);
                }
            }
        } else if (((ColorImageView) imageView).getTag(R.id.top_image_animating) == null) {
            imageView.setImageDrawable(drawable);
            setShadowBackgroundResource(imageView, ThemeResource.getInstance().getShadowBackgroundResource(topItemResourceUpdateResource.getNewBackgroundResourceId()));
        }
        if (topItemResourceUpdateResource.isColoring() || !topItemResourceUpdateResource.isActivated()) {
            imageView.setColorFilter(topItemResourceUpdateResource.isActivated() ? MiThemeCompat.getOperationTop().getTopTintColor() : MiThemeCompat.getOperationTop().getTopConfigColor());
        } else {
            imageView.setColorFilter(0);
        }
        if (topConfigItem.getConfigItem() == 193) {
            if (DataRepository.dataItemConfig().getComponentFlash().isDisabled(i)) {
                imageView.setAlpha(0.4f);
                this.mTopBarAnimationComponent.mFlashEnabled = false;
            } else if (imageView.getAlpha() == 0.4f || !this.mTopBarAnimationComponent.mFlashEnabled) {
                imageView.setAlpha(1.0f);
                this.mTopBarAnimationComponent.mFlashEnabled = true;
            }
            if (DataRepository.dataItemConfig().getComponentFlash().isBanned()) {
                imageView.setColorFilter(0);
            }
        }
        boolean zIsSupportLandscape = Display.isSupportLandscape();
        if (!isBothLandscapeMode() || zIsSupportLandscape) {
            if (isLeftLandscapeMode() && !zIsSupportLandscape) {
                imageView.setRotation(90.0f);
            } else if (topConfigItem.getConfigItem() == 169) {
                imageView.setRotation(0.0f);
            } else {
                imageView.setRotation(this.mDegree);
            }
        } else if (topConfigItem.getConfigItem() == 217) {
            imageView.setRotation(90.0f);
        } else {
            imageView.setRotation(this.mDegree >= 180 ? 270.0f : 90.0f);
        }
        if (topItemResourceUpdateResource.getmContentDescriptionStringId() > 0) {
            imageView.setContentDescription(getString(topItemResourceUpdateResource.getmContentDescriptionStringId()));
        } else {
            if (TextUtils.isEmpty(topItemResourceUpdateResource.getContentDescriptString())) {
                return;
            }
            imageView.setContentDescription(topItemResourceUpdateResource.getContentDescriptString());
        }
    }

    private void setTopTipMarin(View view, boolean z) {
        long j;
        long jRound;
        int topHeight = Display.getTopHeight();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.capture_delay_number_text_size);
        int iRound = Math.round(dimensionPixelSize * 1.327f);
        int i = iRound - dimensionPixelSize;
        if (ModuleManager.isSquareModule()) {
            j = topHeight;
            jRound = Math.round(((double) Display.getAppBoundWidth()) * 0.0148d);
        } else if (this.mDisplayRectTopMargin == 0) {
            j = topHeight;
            jRound = Math.round(((double) Display.getAppBoundWidth()) * 0.0574d);
        } else {
            j = topHeight;
            jRound = Math.round(((double) Display.getAppBoundWidth()) * 0.0889d);
        }
        int i2 = ((int) (j + jRound)) - i;
        Log.d(TAG, "showDelayNumber: topMargin = " + i2 + ", topHeight = " + Display.getTopHeight() + ", fontHeight = " + dimensionPixelSize + ", viewHeight = " + iRound + ", offset = " + i, new Object[0]);
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = i2 + (z ? getResources().getDimensionPixelSize(R.dimen.auto_hibernation_capture_delay_number_offset) : 0);
        int i3 = this.mDegree;
        if (i3 > 0) {
            ViewCompat.setRotation(view, i3);
        }
    }

    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    private void showExtraReferenceLineMenu(View view) {
        LogU.i(TAG, "showExtraReferenceLineMenu");
        initReferenceLineMenu(view);
        switchExtraReferenceLineMenu();
        this.mIsExtraMenuShowing = true;
        changeTopAlertForAccessibility(false);
    }

    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    private void showExtraTimerBurstMenu() {
        LogU.i(TAG, "showExtraTimerBurstMenu");
        refreshTimerBurstText();
        initExtraTimerBurstMenu();
        switchExtraTimerBurstMenu();
        this.mIsExtraMenuShowing = true;
        changeTopAlertForAccessibility(false);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    private void showSimpleAnimation() {
        int i;
        int i2;
        int i3;
        int paddingTop;
        int paddingLeft;
        int menuViewBackgroundHeight;
        if (this.mExtraAdapter.getItemCount(1) == 0) {
            int iIntValue = this.mDefaultMenuLandHeight;
            if (this.mTopExtraMenu.getTag(R.id.menu_land_height) != null) {
                iIntValue = ((Integer) this.mTopExtraMenu.getTag(R.id.menu_land_height)).intValue();
            }
            if (iIntValue == this.mDefaultMenuLandHeight) {
                if (!Display.fitDisplayFat() || this.mIsExtraMenuShowing) {
                    i = this.mTopExtraMenuHeight;
                    i2 = this.mTopConfigMenuHeight;
                    i3 = i - i2;
                } else {
                    i3 = 0;
                }
                paddingLeft = -i3;
                paddingTop = 0;
            } else {
                int i4 = this.mDegree;
                if (i4 == 0) {
                    if (!Display.fitDisplayFat() || this.mIsExtraMenuShowing) {
                        i = this.mTopExtraMenuHeight;
                        i2 = this.mTopConfigMenuHeight;
                        i3 = i - i2;
                    } else {
                        i3 = 0;
                    }
                    paddingLeft = -i3;
                    paddingTop = 0;
                } else if (i4 != 90) {
                    if (i4 == 180) {
                        menuViewBackgroundHeight = (getMenuViewBackgroundHeight(this.mTopExtraMenu) + this.mTopExtraMenu.getPaddingTop()) - getResources().getDimensionPixelSize(R.dimen.top_config_extra_recyclerview_marginBottom);
                    } else if (i4 != 270) {
                        paddingLeft = 0;
                        paddingTop = 0;
                    } else {
                        menuViewBackgroundHeight = getMenuViewBackgroundHeight(this.mTopExtraMenu);
                    }
                    paddingTop = menuViewBackgroundHeight;
                    paddingLeft = 0;
                } else {
                    paddingLeft = (-getMenuViewBackgroundHeight(this.mTopExtraMenu)) + (this.mTopExtraMenu.getPaddingLeft() * 2);
                    paddingTop = this.mTopExtraMenu.getPaddingTop() - this.mTopExtraMenu.getPaddingLeft();
                }
            }
        } else {
            if (!Display.fitDisplayFat() || this.mIsExtraMenuShowing) {
                i = this.mTopExtraMenuHeight;
                i2 = this.mTopConfigMenuHeight;
                i3 = i - i2;
            } else {
                i3 = 0;
            }
            paddingLeft = -i3;
            paddingTop = 0;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mTopExtraMenu, (Property<RecyclerView, Float>) View.TRANSLATION_Y, paddingLeft, paddingTop);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.15f, 1.2f, 0.2f, 1.0f));
        objectAnimatorOfFloat.setDuration(450L);
        objectAnimatorOfFloat.start();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mTopExtraMenu, (Property<RecyclerView, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setInterpolator(new CubicEaseOutInterpolator());
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat2.start();
        final int currentHeight = this.mTopBackgroundView.getCurrentHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.15f, 1.2f, 0.2f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.fragment.top.FragmentTopConfig.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                FragmentTopConfig.this.mTopBackgroundView.setCurrentHeight((int) (currentHeight * ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                FragmentTopConfig.this.mTopBackgroundView.invalidate();
            }
        });
        valueAnimatorOfFloat.start();
    }

    private void showTips(ConfigChanges configChanges, boolean z) {
        FragmentTopAlert topAlert;
        if (getTipsState(FragmentTopAlert.TIP_ULTRA_PIXEL)) {
            setTipsState(FragmentTopAlert.TIP_ULTRA_PIXEL, false);
            alertSwitchTip(FragmentTopAlert.TIP_ULTRA_PIXEL, 0, DataRepository.dataItemRunning().getComponentUltraPixel().getUltraPixelOpenTip());
        }
        configChanges.reCheckModuleUltraPixel();
        configChanges.reCheckXXXMDescTip();
        if (getTipsState(FragmentTopAlert.TIP_VIDEO_BEAUTIFY)) {
            setTipsState(FragmentTopAlert.TIP_VIDEO_BEAUTIFY, false);
            configChanges.reCheckVideoBeautify();
        }
        if (getTipsState("ai_watermark")) {
            setTipsState("ai_watermark", false);
            configChanges.reCheckAIWatermark(true);
        }
        if (getTipsState(FragmentTopAlert.TIP_HDR)) {
            setTipsState(FragmentTopAlert.TIP_HDR, false);
            configChanges.reCheckVideoHdr();
        }
        if (getTipsState(FragmentTopAlert.TIP_SUPER_EIS)) {
            setTipsState(FragmentTopAlert.TIP_SUPER_EIS, false);
            configChanges.reCheckSuperEIS();
        }
        if (getTipsState("super_eis_pro")) {
            setTipsState("super_eis_pro", false);
            configChanges.reCheckSuperEISPro();
        }
        if (getTipsState(FragmentTopAlert.TIP_CVTYPE)) {
            setTipsState(FragmentTopAlert.TIP_CVTYPE, false);
            configChanges.reCheckCvType();
        }
        if (getTipsState(FragmentTopAlert.TIP_LIVE_SHOT)) {
            setTipsState(FragmentTopAlert.TIP_LIVE_SHOT, false);
            configChanges.reCheckLiveShot();
        }
        if (!isExtraMenuShowing()) {
            configChanges.reCheckColorEnhance();
        }
        if (getTipsState(FragmentTopAlert.TIP_ULTRA_WIDE_BOKEH)) {
            setTipsState(FragmentTopAlert.TIP_ULTRA_WIDE_BOKEH, false);
            configChanges.reCheckUltraWideBokeh();
        }
        if (getTipsState(FragmentTopAlert.TIP_PORTRAIT_REPAIR)) {
            setTipsState(FragmentTopAlert.TIP_PORTRAIT_REPAIR, false);
            configChanges.reCheckPortraitRepair();
        }
        if (getTipsState(FragmentTopAlert.TIP_AI_AUDIO)) {
            setTipsState(FragmentTopAlert.TIP_AI_AUDIO, false);
            configChanges.reCheckAiAudio();
        }
        if (getTipsState(FragmentTopAlert.TIP_MI_LIVE_DURATION)) {
            setTipsState(FragmentTopAlert.TIP_MI_LIVE_DURATION, false);
            configChanges.reCheckAiAudio();
        }
        if (this.mIsShowRecommendLandscapeTips && CameraSettings.isFrontCamera() && !Display.isLandscape() && o000Oo0.OooO00o.o000o0o0().o0O00OoO()) {
            this.mIsShowRecommendLandscapeTips = false;
            configChanges.reCheckRecommendLandscapeDescTip();
        }
        int i = this.mCurrentMode;
        boolean z2 = (i == 162 || i == 169) && RunningStateUtil.isRecording();
        if (!isExtraMenuShowing() && !z2) {
            setTipsState("macro", false);
            configChanges.reCheckMacroMode();
        }
        if (!isExtraMenuShowing()) {
            setTipsState(FragmentTopAlert.TIP_TIMER_BURST, false);
            configChanges.reCheckTimerBurst();
        }
        if (!isExtraMenuShowing()) {
            configChanges.reCheckFrontBokenTip();
        }
        if (!isExtraMenuShowing()) {
            configChanges.reCheckHandGesture();
        }
        if (!isExtraMenuShowing()) {
            configChanges.reCheckSubtitleMode();
        }
        if (!isExtraMenuShowing()) {
            configChanges.reCheckAiAudio();
        }
        if (!isExtraMenuShowing()) {
            configChanges.reCheckAiAudioSingle();
        }
        VideoCastStateProtocol videoCastStateProtocolImpl2 = VideoCastStateProtocol.impl2();
        if (this.mIsVideoCastIntent && videoCastStateProtocolImpl2 != null) {
            if (videoCastStateProtocolImpl2.isVideoCastStatePaused()) {
                configChanges.reCheckVideoCastPauseState();
            }
            if (!isExtraMenuShowing() && (topAlert = getTopAlert()) != null) {
                topAlert.hideRecordingTime();
            }
        }
        if (!isExtraMenuShowing()) {
            configChanges.reCheckAiEnhancedVideo();
        }
        CameraModuleSpecial cameraModuleSpecialImpl2 = CameraModuleSpecial.impl2();
        if (!isExtraMenuShowing() && (cameraModuleSpecialImpl2 == null || !cameraModuleSpecialImpl2.isStartCountCapture())) {
            configChanges.reCheckTilt();
        }
        FragmentTopAlert topAlert2 = getTopAlert();
        if (!isExtraMenuShowing() && ((CameraSettings.isProVideoHistogramOpen(this.mCurrentMode) || CameraSettings.isProPhotoHistogramOpen(this.mCurrentMode)) && topAlert2 != null)) {
            topAlert2.alertHistogram(0);
        }
        if (!isExtraMenuShowing() && CameraSettings.isProVideoAudioMapOpen(this.mCurrentMode) && topAlert2 != null) {
            topAlert2.alertAudioMap(0);
            topAlert2.getVolumeControlPanel().gainValueResetHorizontal(CameraSettings.getGainValueReset());
            topAlert2.setAudioMapVisibility(0);
        }
        if (isExtraMenuShowing()) {
            return;
        }
        configChanges.reConfigESPDisplay(false);
    }

    private void switchExtraReferenceLineMenu() {
        boolean z = !this.mIsShowExtraReferenceLineMenu;
        this.mIsShowExtraReferenceLineMenu = z;
        if (z) {
            this.mTopExtraMenu.setVisibility(8);
            this.mReferencelineMenu.setVisibility(0);
            animatorExtraMenuBackground(getMenuViewBackgroundHeight(this.mReferencelineMenu), false, true);
        } else {
            this.mTopExtraMenu.setVisibility(0);
            this.mReferencelineMenu.setVisibility(8);
            animatorExtraMenuBackground(getMenuViewBackgroundHeight(this.mTopExtraMenu), false, true);
        }
        MiThemeCompat.getOperationTopMenu().scaleExtraSubMenu(this.mReferencelineMenu, this.mTopExtraMenu, this.mIsShowExtraReferenceLineMenu);
    }

    private void switchExtraReferenceLineMenuAndNotify() {
        switchExtraReferenceLineMenu();
        this.mExtraAdapter.notifyDataSetChanged();
    }

    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    private void switchExtraTimerBurstMenu() {
        boolean z = !this.mIsShowExtraTimerMenu;
        this.mIsShowExtraTimerMenu = z;
        if (z) {
            MistatsWrapper.commonKeyTriggerEvent(MistatsConstants.FeatureName.VALUE_GOTO_TIMER_BURST_MENU, null, null);
            this.mTopExtraMenu.setVisibility(8);
            this.mLlTimerMenu.setVisibility(0);
            animatorExtraMenuBackground(getMenuViewBackgroundHeight(this.mLlTimerMenu), false, true);
        } else {
            this.mTopExtraMenu.setVisibility(0);
            this.mLlTimerMenu.setVisibility(8);
            animatorExtraMenuBackground(getMenuViewBackgroundHeight(this.mTopExtraMenu), false, true);
        }
        MiThemeCompat.getOperationTopMenu().scaleExtraSubMenu(this.mLlTimerMenu, this.mTopExtraMenu, this.mIsShowExtraTimerMenu);
    }

    private void switchExtraTimerBurstMenuAndNotify() {
        switchExtraTimerBurstMenu();
        this.mExtraAdapter.notifyDataSetChanged();
    }

    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    private void updateTimerBurstTitle() {
        final TextView textView = (TextView) getView().findViewById(R.id.iv_timer_burst_title);
        textView.setTextColor(ThemeResource.getInstance().getColor(R.color.menu_text_normal));
        if (textView.getPaint().measureText(getContext().getString(R.string.timer_burst)) + 50.0f > ((((Display.getAppBoundWidth() - Display.getMarginStart()) - Display.getMarginEnd()) - (getResources().getDimension(R.dimen.timer_menu_top_navigation_layout_margin) * 2.0f)) - (getResources().getDimension(R.dimen.timer_menu_iv_timer_burst_title_margin) * 2.0f)) * 2.0f) {
            textView.setSingleLine(true);
            textView.post(new Runnable() { // from class: com.android.camera.fragment.top.o00O00OO
                @Override // java.lang.Runnable
                public final void run() {
                    textView.setSelected(true);
                }
            });
        } else {
            textView.setMaxLines(2);
            textView.setSingleLine(false);
            textView.setSelected(false);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public void alert960FpsDirectOverheatHint(int i) {
        FragmentTopAlert topAlert = getTopAlert();
        boolean zIsFPS960Direct = SlowMotionModule.isFPS960Direct(DataRepository.dataItemConfig().getComponentConfigSlowMotion().getComponentValue(172));
        if (topAlert == null || !zIsFPS960Direct) {
            return;
        }
        topAlert.alertRecommendTipHint(i, getString(R.string.moiton_detection_video_temperature_stop_tip, 3), 3000L);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudio(int i, @StringRes int i2) {
        if (Util.isWiredHeadsetOn()) {
            i = 8;
        }
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertAiAudio(i, i2, !(!this.mIsExtraMenuShowing));
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioBGHint(int i, int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertAiAudioBGHint(i, i2);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioMutexToastIfNeed(int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertAiAudioMutexToastIfNeed(i);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioNewDescTip(String str, int i, int i2) {
        alertAiAudioNewDescTip(str, i, i2, 3000L);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioSingleBGHint(int i, int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertAiAudioSingleBGHint(i, i2);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioSingleDescTip(String str, int i, int i2) {
        alertAiAudioSingleDescTip(str, i, i2, 3000L);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertAiDetectTipHint(int i, int i2, long j) {
        alertAiDetectTipHint(i, i2 <= 0 ? null : getString(i2), j);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "supportAiEnhancedVideo", type = 2)
    public void alertAiEnhancedVideoHint(int i, int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertAiEnhancedVideoHint(i, i2);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertAmbientLightTip(boolean z) {
        alertRecommendDescTip(FragmentTopAlert.TIP_AMBIENT_LIGHT_NEED_FLASH_DESC, z ? 0 : 8, R.string.ambient_lighting_need_flash_on_tip);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void alertAutoHibernationDescTip(String str, int i, int i2, long j) {
        int i3;
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertRecommendDescTip(str, i, i2, j);
        }
        if (i == 0 && ((i3 = this.mDegree) == 0 || i3 == 180)) {
            if (this.mCaptureDelayNumber.getVisibility() == 0) {
                setTopTipMarin(this.mCaptureDelayNumber, true);
            }
            this.mCaptureNumberAutoHibernationOffset = true;
        } else {
            if (this.mCaptureDelayNumber.getVisibility() == 0) {
                setTopTipMarin(this.mCaptureDelayNumber, false);
            }
            this.mCaptureNumberAutoHibernationOffset = false;
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void alertCastVideoHint(int i, int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertCastVideoHint(i, i2);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertDocumentTip(@StringRes int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertDocumentTip(i);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public void alertDualVideoHint(int i, int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertDualVideoHint(i, i2, true);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public void alertESPFeatureTip(boolean z) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertESPFeatureTip(z);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertFaceDetect(boolean z, int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertFaceDetect(z, i);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportFastMotionMode", type = 0)
    public void alertFastmotionIndicator(int i, String str, String str2, String str3, boolean z) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertFastmotionIndicator(i, str, str2, str3, z);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportFastmotionEnhancePro", type = 0)
    public void alertFastmotionProValue(String str, String str2, String str3, boolean z, boolean z2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertFastmotionProTip(str, str2, str3, z, z2);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportFastMotionMode", type = 0)
    public void alertFastmotionValue(String str, String str2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertFastmotionTip(str, str2);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertFlash(int i, String str, boolean z) {
        alertFlash(i, str, z, true);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public void alertFlashFrontAdjustSwitchLayout(boolean z, boolean z2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertSoftlightCapsuleSwitchView(z, z2);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public void alertFocusViewDescTip(String str, int i, int i2, long j) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertFocusViewDescTip(str, i, i2, j);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportHandGesture", type = 0)
    public void alertHandGestureHint(int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertHandGestureHint(i);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isLightingVersion1", type = 2)
    public void alertLightingTip(int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertLightingTip(i);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public void alertLiveShotHint(int i, int i2) {
        alertSwitchTip(FragmentTopAlert.TIP_LIVE_SHOT, i, i2);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportMacroMode", type = 0)
    public void alertMacroModeHint(int i, int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertMacroModeHint(i, i2, isTopConfig(255));
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public void alertMotionDetectionTip(int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !CameraSettings.isMotionDetectionOn()) {
            return;
        }
        topAlert.alertMotionDetectionHint(i, getString(R.string.moiton_detection_tip));
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportMiLiveModule", type = 0)
    public void alertMusicClose(boolean z) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertMusicClose(z);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertParameterDescriptionTip(int i, int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertParameterDescriptionTip(i, i2, true);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertParameterResetTip(boolean z, int i, @StringRes int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertParameterResetTip(z, i, i2, Util.getDisplayRect(0).top + getResources().getDimensionPixelSize(R.dimen.reset_manually_parameter_tip_margin_top), !(!this.mIsExtraMenuShowing));
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportedColorEnhance", type = 2)
    public void alertProColourHint(int i, int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertProColourHint(i, i2);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertRecommendDescTip(String str, int i, int i2) {
        alertRecommendDescTip(str, i, i2, 3000L);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertRecommendTipHint(int i, String str, long j) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertRecommendTipHint(i, str, j);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertSlideSwitchLayout(boolean z, int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertSlideSwitchLayout(z, i);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertSlowMotionDisableRecordTip(int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null && ThermalDetector.getInstance().getCameraHalThermalResult() / 1000 >= 46) {
            topAlert.alertRecommendTipHint(i, getString(R.string.moiton_detection_video_temperature_tip), 3000L);
        }
        if (topAlert != null && Util.isAsyncLowPower(20) && CameraSettings.isAlgoFPS(this.mCurrentMode)) {
            topAlert.alertRecommendTipHint(i, getString(R.string.moiton_detection_video_electric_quantity_tip), 3000L);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertSubtitleHint(int i, int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertSubtitleHint(i, i2);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertSuperNightSeTip(int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null) {
            return;
        }
        MiviSuperNightData miviSuperNightData = DataRepository.dataItemRunning().getMiviSuperNightData();
        if (i == 0 && miviSuperNightData != null && miviSuperNightData.isSuperNightOwlDetected() && Util.isZhCn()) {
            topAlert.alertRecommendTipHint(i, R.string.super_night_owl_toast, -1L);
        } else {
            topAlert.alertRecommendTipHint(i, o000Oo0.OooO0O0.f10383OooO0OO ? R.string.pad_super_night_toast : R.string.super_night_toast, -1L);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertSwitchTip(String str, int i, int i2, String str2, long j) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertSwitchTip(str, i, i2, str2, j);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertTimerBurstHint(int i, int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertTimerBurstHint(i, i2, isTopConfig(170));
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertTopHint(int i, @StringRes int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertTopHint(i, i2);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertTopTip(boolean z, int i, int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertTopTip(z, i, i2);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertUpdateValue(int i, @StringRes int i2, String str) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertUpdateValue(i, i2, str);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertVideoLowBatteryHint(int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertRecommendTipHint(i, getString(R.string.video_low_battery_tip_content), 5000L);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertVideoOverheatHint(int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertRecommendTipHint(i, getString(R.string.video_overheat_tip_content), 5000L);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertVideoUltraClear(int i, @StringRes int i2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertVideoUltraClear(i, i2, !(!this.mIsExtraMenuShowing));
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void animTopBlackCover() {
        ExtraAdapter extraAdapter = this.mExtraAdapter;
        if ((extraAdapter == null || !extraAdapter.animationRunning()) && ((Integer) this.mTopBackgroundView.getTag()).intValue() != this.mTopBackgroundView.getCurrentMaskHeight()) {
            ShapeBackGroundView shapeBackGroundView = this.mTopBackgroundView;
            shapeBackGroundView.setMaskSpecificHeight(((Integer) shapeBackGroundView.getTag()).intValue(), null, true);
        }
    }

    @Override // com.android.camera.protocol.protocols.AccessibilityProtocol
    public void changeViewAccessibility(boolean z) {
        FrameLayout frameLayout = this.mTopAlertLayout;
        if (frameLayout == null || this.mTopConfigViewGroup == null) {
            return;
        }
        frameLayout.setImportantForAccessibility(z ? 1 : 4);
        this.mTopConfigViewGroup.setImportantForAccessibility(z ? 1 : 4);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void clearAlertStatus() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.clearAlertStatus();
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void clearAllTipsState() {
        this.mTipsState.clear();
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportFastMotionMode", type = 0)
    public void clearFastmotionValue() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.clearFastmotionTip();
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void clearVideoUltraClear() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.clearVideoUltraClear();
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void disableMenuItem(boolean z, int... iArr) {
        ImageView topImage;
        if (iArr == null || this.mDisabledFunctionMenu == null) {
            return;
        }
        for (int i : iArr) {
            this.mDisabledFunctionMenu.put(i, z);
            if (z && (topImage = getTopImage(i)) != null) {
                AlphaOutOnSubscribe.directSetResult(topImage);
            }
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void enableMenuItem(boolean z, int... iArr) {
        ImageView topImage;
        SparseBooleanArray sparseBooleanArray = this.mDisabledFunctionMenu;
        if (sparseBooleanArray == null || sparseBooleanArray.size() == 0) {
            return;
        }
        for (int i : iArr) {
            this.mDisabledFunctionMenu.delete(i);
            if (z && (topImage = getTopImage(i)) != null) {
                AlphaInOnSubscribe.directSetResult(topImage);
            }
        }
    }

    @Override // com.android.camera.ui.SlideSwitchButton.SlideSwitchListener
    public boolean enableSwitch() {
        ExtraAdapter extraAdapter;
        return (!isEnableClick() || (extraAdapter = this.mExtraAdapter) == null || extraAdapter.animationRunning() || RunningStateUtil.isDoingAction()) ? false : true;
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void endTopExpendAnim() {
        TopBarAnimationComponent topBarAnimationComponent = this.mTopBarAnimationComponent;
        if (topBarAnimationComponent != null) {
            topBarAnimationComponent.endTopExpendAnim();
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void expandExtraView(ComponentData componentData, View view, int i) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.hideRecordingTime();
        }
        if (reverseExpandTopBar(true)) {
            return;
        }
        TopExpandAdapter topExpandAdapter = new TopExpandAdapter(componentData, this);
        topExpandAdapter.setAnchorViewX(this.mIsRTL ? view.getRight() : view.getLeft());
        if (isBothLandscapeMode()) {
            this.mTopExpandView.setRotation(this.mDegree >= 180 ? FUCameraConstants.FRONT_CAMERA_ORIENTATION : 90);
        } else if (!isLeftLandscapeMode() || Display.isSupportLandscape()) {
            this.mTopExpandView.setRotation(this.mDegree);
        } else {
            this.mTopExpandView.setRotation(90);
        }
        this.mTopExpandView.setAdapter(topExpandAdapter);
        this.mTopExpandView.setOnClickListener(new View.OnClickListener() { // from class: com.android.camera.fragment.top.o000OOo0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4612o0000o.lambda$expandExtraView$34(view2);
            }
        });
        TopBarAnimationComponent topBarAnimationComponent = this.mTopBarAnimationComponent;
        topBarAnimationComponent.mTopExpendView = this.mTopExpandView;
        topBarAnimationComponent.mReverseLeft = view.getLeft();
        this.mTopBarAnimationComponent.hideOtherViews(i, this.mConfigViews);
        TopBarAnimationComponent topBarAnimationComponent2 = this.mTopBarAnimationComponent;
        topBarAnimationComponent2.mAnchorView = view;
        topBarAnimationComponent2.spacesItemWidth = this.mSpacesItemWidth;
        topBarAnimationComponent2.showExpendView();
        if (componentData.getComponentValue(this.mCurrentMode).equals(ComponentConfigFlash.FLASH_VALUE_FRONT_SOFT_LIGHT_ADJUST)) {
            alertFlashFrontAdjustSwitchLayout(true, getFlashConfigItemIndexInTop(193) > TopViewPositionArray.getConfigViewCount() / 2);
        }
    }

    public int getConfigsSize(List<TopConfigItem> list) {
        if (list.isEmpty()) {
            return 0;
        }
        return list.get(list.size() - 1).getIndex() + 1;
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public int getCurrentAiSceneLevel() {
        return this.mCurrentAiSceneLevel;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public int getFragmentInto() {
        return 244;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public int getLayoutResourceId() {
        return R.layout.fragment_top_config;
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public boolean getTipsState(String str) {
        Boolean bool;
        return (isExtraMenuShowing() || (bool = this.mTipsState.get(str)) == null || !bool.booleanValue()) ? false : true;
    }

    @Override // com.android.camera.fragment.top.TopExpandAdapter.ExpandListener
    public ImageView getTopImage(int i) {
        for (ImageView imageView : this.mConfigViews) {
            TopConfigItem topConfigItem = (TopConfigItem) imageView.getTag();
            if (topConfigItem != null && topConfigItem.getConfigItem() == i) {
                return imageView;
            }
        }
        return null;
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public VideoTagView getVideoTag() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null) {
            return null;
        }
        return topAlert.getVideoTag();
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public String getVideoTagContent() {
        FragmentTopAlert fragmentTopAlert = this.mFragmentTopAlert;
        return fragmentTopAlert == null ? "" : fragmentTopAlert.getVideoTagContent();
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void hideAlert() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || this.mCaptureNumberAutoHibernationOffset) {
            return;
        }
        topAlert.clear(true);
        topAlert.setShow(false);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void hideConfigMenu(boolean z) {
        animateViews(-1, z, this.mTopConfigMenu);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void hideDelayNumber() {
        PresentationDisplayProtocol presentationDisplayProtocolImpl2;
        if (this.mCaptureDelayNumber.getVisibility() != 8) {
            this.mCaptureDelayNumber.setVisibility(8);
        }
        if (!o000Oo0.OooO00o.o000o0o0().o0O00O() || (presentationDisplayProtocolImpl2 = PresentationDisplayProtocol.impl2()) == null) {
            return;
        }
        presentationDisplayProtocolImpl2.hideDelayNumber();
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void hideExtraMenu() {
        if (isExtraMenuShowing()) {
            onBackEvent(6);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void hideRecommendDescTip(String str) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.hideRecommendDescTip(str);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void hideSwitchTip() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.hideSwitchTip();
    }

    @Override // com.android.camera.fragment.BaseFragment
    public void initView(View view) {
        this.mIsRTL = Util.isLayoutRTL(getContext());
        this.mTopBarAnimationComponent = new TopBarAnimationComponent();
        this.mMultiSnapNum = (TextView) view.findViewById(R.id.v6_multi_snap_number);
        this.mCaptureDelayNumber = (TextView) view.findViewById(R.id.v6_capture_delay_number);
        this.mDisabledFunctionMenu = new SparseBooleanArray(1);
        this.mTopBackgroundView = (ShapeBackGroundView) view.findViewById(R.id.top_config_background);
        this.mTopConfigViewGroup = (ViewGroup) view.findViewById(R.id.top_config);
        this.mReferenceRecyclerView = (RecyclerView) view.findViewById(R.id.config_extra_recyclerview);
        this.mTopExtraMenu = (RecyclerView) view.findViewById(R.id.top_config_extra_recyclerview);
        this.mTopConfigMenu = view.findViewById(R.id.top_config_menu);
        this.mLlTimerMenu = (LinearLayout) view.findViewById(R.id.layout_burst_menu);
        this.mImageViewBack = (ImageView) view.findViewById(R.id.iv_timer_burst_back);
        this.mReferencelineMenu = (LinearLayout) view.findViewById(R.id.layout_reference_line);
        this.mReferenceLineTitle = (TextView) view.findViewById(R.id.rl_reference_line_title);
        ImageView imageView = (ImageView) view.findViewById(R.id.rl_reference_line_back);
        this.mReferencelineBack = imageView;
        FolmeUtils.touchTint(imageView);
        this.mReferencelineBack.setOnClickListener(this);
        FolmeUtils.touchTint(this.mImageViewBack);
        this.mImageViewBack.setOnClickListener(this);
        this.mTvShotInterval = (TextView) view.findViewById(R.id.tv_shot_interval);
        this.mTvShotCount = (TextView) view.findViewById(R.id.tv_shot_count);
        this.mTvShotCountDot = (TextView) view.findViewById(R.id.tv_shot_count_dot);
        this.mTvShotCountInfinity = (TextView) view.findViewById(R.id.tv_shot_count_infinity);
        this.mCustomSeekBarInterval = (TimerBurstSeekBar) view.findViewById(R.id.csb_interval);
        TimerBurstSeekBar timerBurstSeekBar = (TimerBurstSeekBar) view.findViewById(R.id.csb_count);
        this.mCustomSeekBarCount = timerBurstSeekBar;
        timerBurstSeekBar.setVisibility(0);
        this.mLayoutCount = view.findViewById(R.id.ll_shot_count);
        this.mLayoutInterval = view.findViewById(R.id.ll_shot_interval);
        this.mTopAlertLayout = (FrameLayout) view.findViewById(R.id.top_alert);
        this.mTopExpandView = (TopExpendView) view.findViewById(R.id.top_config_expand_view);
        initTopView();
        provideAnimateElement(this.mCurrentMode, null, 2);
        this.mIsVideoCastIntent = DataRepository.dataItemGlobal().isVideoCastIntent();
        this.mIsShowRecommendLandscapeTips = true;
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isLightingVersion1", type = 2)
    public boolean isContainAlertLightingTip(int i) {
        FragmentTopAlert topAlert = getTopAlert();
        return topAlert != null && isTopAlertShowing(topAlert) && topAlert.isContainAlertRecommendTip(topAlert.parseLightingRes(i));
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public boolean isContainAlertRecommendTip(int... iArr) {
        FragmentTopAlert topAlert = getTopAlert();
        return topAlert != null && topAlert.isContainAlertRecommendTip(iArr);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoForceIgnore
    public boolean isCurrentRecommendTipText(int i) {
        FragmentTopAlert topAlert = getTopAlert();
        return topAlert != null && isTopAlertShowing(topAlert) && topAlert.isCurrentRecommendTipText(i);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public boolean isExtraMenuShowing() {
        return this.mIsExtraMenuShowing;
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public boolean isHDRShowing() {
        FragmentTopAlert topAlert = getTopAlert();
        return topAlert != null && topAlert.isHDRShowing();
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public boolean isShowBacklightSelector() {
        FragmentTopAlert topAlert = getTopAlert();
        return topAlert != null && topAlert.isShowBacklightSelector();
    }

    public boolean isTopAlertShowing(FragmentTopAlert fragmentTopAlert) {
        return (fragmentTopAlert == null || !fragmentTopAlert.isShow() || isExtraMenuShowing()) ? false : true;
    }

    public boolean isTopConfig(int i) {
        List<TopConfigItem> list = this.mSupportedConfigs;
        if (list != null && list.size() > 0) {
            Iterator<TopConfigItem> it = this.mSupportedConfigs.iterator();
            while (it.hasNext()) {
                if (it.next().getConfigItem() == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public boolean isTopExpendAnimRunning() {
        TopBarAnimationComponent topBarAnimationComponent = this.mTopBarAnimationComponent;
        return topBarAnimationComponent != null && topBarAnimationComponent.isTopExpendAnimRuning();
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public boolean isZoomTipShowing() {
        FragmentTopAlert topAlert = getTopAlert();
        return topAlert != null && topAlert.isZoomTipShowing();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.animation.AnimationDelegate.AnimationResource
    @JacocoForceIgnore
    public boolean needViewClear() {
        return true;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.animation.AnimationDelegate.AnimationResource
    public void notifyAfterFrameAvailable(int i) {
        ExtraAdapter extraAdapter;
        super.notifyAfterFrameAvailable(i);
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null && isTopAlertShowing(topAlert)) {
            topAlert.notifyAfterFrameAvailable(i);
        }
        int i2 = this.mCurrentMode;
        if (i2 != 254 && i2 != 209 && i2 != 210 && getTopAlert() != null && (this.mCurrentMode != 184 || !((MimojiProcessing) DataRepository.dataItemObservable().get(MimojiProcessing.class)).isInMimojiCreate())) {
            clearVideoUltraClear();
            reConfigTipOfFlash(false);
            reConfigTipOfMusicHint(false);
            if (this.mCurrentMode != 162) {
                alertUpdateValue(0, 0, null);
            }
        }
        if (this.mCurrentMode != 204) {
            animTopBlackCover();
        }
        if (isExtraMenuShowing()) {
            RecyclerView recyclerView = this.mTopExtraMenu;
            if (recyclerView == null || recyclerView.getAdapter() == null || (extraAdapter = this.mExtraAdapter) == null || extraAdapter.animationRunning()) {
                return;
            }
            if (Display.fitDisplayFat()) {
                configTopCoverVerticalOffset(DataRepository.dataItemRunning().getPaintCondition(), null, true, false);
            }
            int totalRow = this.mExtraAdapter.getTotalRow(1);
            if (totalRow != 0) {
                this.mExtraAdapter.notifyItemRangeChanged(0, totalRow);
            }
        }
        ConfigChanges configChangesImpl2 = ConfigChanges.impl2();
        if (this.mCurrentMode != 254 && configChangesImpl2 != null) {
            showTips(configChangesImpl2, false);
        }
        VideoCastStateProtocol videoCastStateProtocolImpl2 = VideoCastStateProtocol.impl2();
        DollyZoomProcess dollyZoomProcessImpl2 = DollyZoomProcess.impl2();
        MiLivePlayerControl miLivePlayerControlImpl2 = MiLivePlayerControl.impl2();
        if (!isExtraMenuShowing() && RunningStateUtil.notRecording()) {
            if (!this.mIsVideoCastIntent || videoCastStateProtocolImpl2 == null) {
                if ((dollyZoomProcessImpl2 == null || !dollyZoomProcessImpl2.isPreviewResult()) && (miLivePlayerControlImpl2 == null || !miLivePlayerControlImpl2.isShowing())) {
                    animateViews(1, false, this.mTopConfigMenu);
                }
            } else if (!videoCastStateProtocolImpl2.isVideoCastStatePaused() && !videoCastStateProtocolImpl2.isVideoCastStateRecording()) {
                animateViews(1, false, this.mTopConfigMenu);
            }
        }
        checkFeatureState();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.animation.AnimationDelegate.AnimationResource
    public void notifyDataChanged(int i, int i2) {
        super.notifyDataChanged(i, i2);
        this.mDeferAnimVerticalOffset = true;
        int i3 = this.mCurrentMode;
        int i4 = this.mResetType;
        if (i4 != 64 && (i4 & 256) != 256 && i4 != 16) {
            i4 = 2;
        }
        provideAnimateElement(i3, null, i4);
        if (this.mFragmentTopAlert == null) {
            FragmentTopAlert fragmentTopAlert = new FragmentTopAlert();
            this.mFragmentTopAlert = fragmentTopAlert;
            fragmentTopAlert.setShow(true ^ isExtraMenuShowing());
            this.mFragmentTopAlert.setDegree(this.mDegree);
            FragmentManager childFragmentManager = getChildFragmentManager();
            FragmentTopAlert fragmentTopAlert2 = this.mFragmentTopAlert;
            FragmentUtils.addFragmentWithTag(childFragmentManager, R.id.top_alert, fragmentTopAlert2, fragmentTopAlert2.getFragmentTag());
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.animation.AnimationDelegate.AnimationResource
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public void notifyThemeChanged(int i, List<Completable> list, int i2) {
        int i3 = 0;
        while (true) {
            boolean z = true;
            if (i3 >= this.mSupportedConfigs.size()) {
                break;
            }
            ImageView imageView = this.mConfigViews.get(i3);
            imageView.setEnabled(true);
            TopConfigItem topConfigItem = this.mSupportedConfigs.get(i3);
            if (list == null) {
                z = false;
            }
            setTopImageResource(topConfigItem, imageView, i, z);
            i3++;
        }
        PaintConditionReferred paintCondition = DataRepository.dataItemRunning().getPaintCondition();
        if (paintCondition != null) {
            configTopCoverBackground(paintCondition, list, i, 1);
        }
        TopExpendView topExpendView = this.mTopExpandView;
        if (topExpendView != null) {
            topExpendView.updateTheme();
        }
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.notifyThemeChanged(i, list, i2);
        }
        if (i == 162) {
            int bogusCameraId = CameraSettings.getBogusCameraId();
            DataRepository.dataItemConfig().getComponentConfigVideoQuality().reInit(i, bogusCameraId, Camera2DataContainer.getInstance().getCapabilities(bogusCameraId), DataRepository.dataItemGlobal().getIntentType());
        }
    }

    @Override // com.android.camera.protocol.protocols.HandleBackTrace
    public boolean onBackEvent(int i) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        if (this.mCurrentMode == 188 && i == 3) {
            alertAiDetectTipHint(8, R.string.super_moon_improve_effect_tips, -1L);
        }
        FragmentTopAlert topAlert = getTopAlert();
        if (this.mCurrentMode == 180 && DataRepository.dataItemGlobal().getBoolean(CameraSettings.KEY_CAMERA_AUDIO_MAP, true) && topAlert != null && topAlert.getAudioMapVisibilityState() == 8) {
            topAlert.removeHandlerCallBack();
            topAlert.setAudioMapVisibility(0);
            topAlert.setVolumeControlAnimationViewVisibility(8);
            topAlert.setVolumeControlPanelVisibility(8);
        }
        if (i != 7) {
            if (reverseExpandTopBar(i != 4) && topAlert != null) {
                alertFlashFrontAdjustSwitchLayout(false, false);
                topAlert.showRecordingTime();
                return true;
            }
        }
        boolean z = this.mIsExtraMenuShowing || this.mIsShowExtraTimerMenu;
        RecyclerView recyclerView = this.mTopExtraMenu;
        if ((recyclerView == null || recyclerView.getVisibility() != 0) && (((linearLayout = this.mLlTimerMenu) == null || linearLayout.getVisibility() != 0) && ((linearLayout2 = this.mReferencelineMenu) == null || linearLayout2.getVisibility() != 0))) {
            return false;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 4 && i != 6) {
                    if (i != 7) {
                        directHiddenExtraMenu();
                    }
                    if (i != 4 && i != 7) {
                        reInitAlert(true);
                    }
                    this.mIsExtraMenuShowing = z;
                    FlashHalo.getInstance().reConfigScreenHaloRequest(this.mCurrentMode, false, false, false);
                    Log.d(TAG, "onBackEvent ShowExtraMenuTemp:" + z, new Object[0]);
                    if (!this.mIsExtraMenuShowing && i != 3) {
                        changeTopAlertForAccessibility(true);
                        notifyExtraMenuVisibilityChange(false);
                        this.mIsShowExtraTimerMenu = false;
                        this.mIsShowExtraReferenceLineMenu = false;
                        this.mTopExtraMenu.setVisibility(8);
                        this.mReferencelineMenu.setVisibility(8);
                        this.mLlTimerMenu.setVisibility(8);
                    }
                    return true;
                }
                animatorExtraMenuBackground(-1, true, false);
            } else {
                if (!this.mIsExtraMenuShowing) {
                    return false;
                }
                animatorExtraMenuBackground(-1, true, false);
                if (CameraSettings.isVideoPrompterEnabled(this.mCurrentMode)) {
                    VideoPrompterProtocol.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o00O0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((VideoPrompterProtocol) obj).moveUpVideoPrompter();
                        }
                    });
                }
            }
        } else {
            if (!this.mIsExtraMenuShowing) {
                return false;
            }
            if (this.mIsShowExtraReferenceLineMenu) {
                switchExtraReferenceLineMenuAndNotify();
                return true;
            }
            if (this.mIsShowExtraTimerMenu) {
                switchExtraTimerBurstMenuAndNotify();
                return true;
            }
            animatorExtraMenuBackground(-1, true, false);
            if (CameraSettings.isVideoPrompterEnabled(this.mCurrentMode)) {
                VideoPrompterProtocol.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o00O0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((VideoPrompterProtocol) obj).moveUpVideoPrompter();
                    }
                });
            }
        }
        z = false;
        if (i != 4) {
            reInitAlert(true);
        }
        this.mIsExtraMenuShowing = z;
        FlashHalo.getInstance().reConfigScreenHaloRequest(this.mCurrentMode, false, false, false);
        Log.d(TAG, "onBackEvent ShowExtraMenuTemp:" + z, new Object[0]);
        if (!this.mIsExtraMenuShowing) {
            changeTopAlertForAccessibility(true);
            notifyExtraMenuVisibilityChange(false);
            this.mIsShowExtraTimerMenu = false;
            this.mIsShowExtraReferenceLineMenu = false;
            this.mTopExtraMenu.setVisibility(8);
            this.mReferencelineMenu.setVisibility(8);
            this.mLlTimerMenu.setVisibility(8);
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(final View view) {
        LogU.i(TAG, "top config onclick");
        if (isEnableClick()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.mLastClickTime < 200) {
                Log.d(TAG, "onClick: two clicks time interval too short, curTime = " + jElapsedRealtime + " mLastClickTime = " + this.mLastClickTime, new Object[0]);
                return;
            }
            this.mLastClickTime = jElapsedRealtime;
            int id = view.getId();
            if (id == R.id.iv_timer_burst_back) {
                LogU.i(TAG, "onClick timer burst back");
                switchExtraTimerBurstMenuAndNotify();
                return;
            }
            if (id == R.id.rl_reference_line_back) {
                LogU.i(TAG, "onClick reference line back");
                switchExtraReferenceLineMenuAndNotify();
                return;
            }
            MoreModePopupController moreModePopupControllerImpl2 = MoreModePopupController.impl2();
            if (moreModePopupControllerImpl2 != null && moreModePopupControllerImpl2.isExpanded()) {
                moreModePopupControllerImpl2.shrink(true);
                return;
            }
            ModeChangeController modeChangeControllerImpl2 = ModeChangeController.impl2();
            if (moreModePopupControllerImpl2 != null && modeChangeControllerImpl2.modeChanging()) {
                Log.d(TAG, "onClick: mode changing", new Object[0]);
                return;
            }
            if (RunningStateUtil.isDoingAction()) {
                return;
            }
            if (CameraSettings.isFrontCamera() && ((Camera) getContext()).isScreenSlideOff()) {
                return;
            }
            if (this.mIsExtraMenuShowing) {
                onClickByExtraMenu(view);
                return;
            }
            Object tag = this.mTopConfigMenu.getTag();
            if (tag != null && (tag instanceof Integer) && ((Integer) tag).intValue() == -1) {
                return;
            }
            Object tag2 = view.getTag();
            Log.d(TAG, "top config item:" + tag2, new Object[0]);
            if (!(tag2 instanceof TopConfigItem)) {
                StringBuilder sb = new StringBuilder();
                sb.append("main menu click exception:");
                sb.append(new RuntimeException("invalid tag: " + getResources().getResourceEntryName(view.getId())));
                Log.e(TAG, sb.toString(), new Object[0]);
                return;
            }
            TopConfigItem topConfigItem = (TopConfigItem) tag2;
            Locale locale = Locale.ENGLISH;
            LogU.i(TAG, String.format(locale, "top config onclick, ConfigItem=0x%x", Integer.valueOf(topConfigItem.getConfigItem())));
            if (this.mDisabledFunctionMenu.size() > 0 && this.mDisabledFunctionMenu.indexOfKey(topConfigItem.getConfigItem()) >= 0) {
                Log.w(TAG, String.format(locale, "top config onclick is disabled, ConfigItem=0x%x", Integer.valueOf(topConfigItem.getConfigItem())), new Object[0]);
                return;
            }
            if (Util.isAccessible() && topConfigItem.getConfigItem() != 164 && topConfigItem.getConfigItem() != 225 && topConfigItem.getConfigItem() != 166 && topConfigItem.getConfigItem() != 179) {
                view.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o000OO0O
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4609o0000o.lambda$onClick$0(view);
                    }
                }, 100L);
            }
            if (topConfigItem.getOnClickListener() != null) {
                topConfigItem.getOnClickListener().onClick(view);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x010a  */
    @Override // com.android.camera.fragment.top.TopExpandAdapter.ExpandListener
    public void onExpandValueChange(ComponentData componentData, String str, final String str2) {
        boolean z;
        if (isEnableClick()) {
            DataItemConfig dataItemConfig = DataRepository.dataItemConfig();
            FragmentTopAlert topAlert = getTopAlert();
            if (topAlert != null) {
                topAlert.showRecordingTime();
            }
            if (str != null && str2 != null && str.equals(str2)) {
                if (str2 != ComponentConfigFlash.FLASH_VALUE_FRONT_SOFT_LIGHT_ADJUST) {
                    reverseExpandTopBar(true);
                    return;
                } else if (topAlert != null && topAlert.isSoftlightCapsuleShown()) {
                    return;
                }
            }
            if (RunningStateUtil.isDoingAction()) {
                return;
            }
            boolean z2 = false;
            switch (componentData.getDisplayTitleString()) {
                case R.string.cv_display_title /* 2131952492 */:
                    MistatsWrapper.moduleUIClickEvent(componentData.getKey(this.mCurrentMode), MistatsConstants.FeatureName.VALUE_CV_TYPE, str2.equals("0") ? MistatsConstants.BaseEvent.CV_TYPE_DEFAULT : "classic");
                    updateConfigItem(190);
                    ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o000O00
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((ConfigChanges) obj).onConfigChanged(190);
                        }
                    });
                    final ImageView topImage = getTopImage(190);
                    if (Util.isAccessible() && topImage != null) {
                        topImage.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o000O00O
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f4603o0000o.lambda$onExpandValueChange$13(topImage);
                            }
                        }, 400L);
                    }
                    break;
                case R.string.pref_camera_ai_audio /* 2131953410 */:
                    updateConfigItem(168);
                    ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o0000O00
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((ConfigChanges) obj).onConfigChanged(168);
                        }
                    });
                    CameraStatUtils.trackAIAudio(str2);
                    final ImageView topImage2 = getTopImage(168);
                    if (Util.isAccessible() && topImage2 != null) {
                        topImage2.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o0000oo
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f4598o0000o.lambda$onExpandValueChange$17(topImage2);
                            }
                        }, 400L);
                    }
                    break;
                case R.string.pref_camera_autoexposure_title /* 2131953436 */:
                    MistatsWrapper.moduleUIClickEvent(componentData.getKey(this.mCurrentMode), MistatsConstants.Manual.AUTOEXPOSURE, str2);
                    updateConfigItem(214);
                    ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o000O0o
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((ConfigChanges) obj).configMeter(str2);
                        }
                    });
                    final ImageView topImage3 = getTopImage(214);
                    if (Util.isAccessible() && topImage3 != null) {
                        topImage3.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o000Oo0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f4613o0000o.lambda$onExpandValueChange$11(topImage3);
                            }
                        }, 400L);
                    }
                    break;
                case R.string.pref_camera_eis_title /* 2131953493 */:
                    DataRepository.dataItemRunning().getComponentRunningEisPro().setComponentPreValue(str);
                    updateConfigItem(165);
                    ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o000O0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((ConfigChanges) obj).onConfigChanged(165);
                        }
                    });
                    final ImageView topImage4 = getTopImage(165);
                    if (Util.isAccessible() && topImage4 != null) {
                        topImage4.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o0000
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f4584o0000o.lambda$onExpandValueChange$15(topImage4);
                            }
                        }, 400L);
                    }
                    break;
                case R.string.pref_camera_flashmode_title /* 2131953576 */:
                    if (componentData.getDisplayTitleString() != R.string.pref_camera_flashmode_title) {
                        z = false;
                    } else {
                        if (((ActivityBase) getActivity()) != null) {
                            ((ActivityBase) getActivity()).setBrightness(-1);
                        }
                        if (!str.equals(str2)) {
                            FlashHalo.getInstance().reConfigScreenHaloRequest(this.mCurrentMode, false, false, false);
                        }
                        if (str2 == ComponentConfigFlash.FLASH_VALUE_FRONT_SOFT_LIGHT_ADJUST) {
                            this.mTopExpandView.updateSelectedWhenExpandViewNoReverse();
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    CameraStatUtils.trackFlashChanged(this.mCurrentMode, str2);
                    updateConfigItem(193);
                    dataItemConfig.getComponentHdr().getComponentValue(this.mCurrentMode);
                    final boolean zReConfigHDRIfFlashChanged = dataItemConfig.reConfigHDRIfFlashChanged(this.mCurrentMode, str, str2);
                    dataItemConfig.getComponentHdr().getComponentValue(this.mCurrentMode);
                    if (zReConfigHDRIfFlashChanged) {
                        updateConfigItem(194);
                    }
                    Log.d(TAG, "flash change", new Object[0]);
                    ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o0000Ooo
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((ConfigChanges) obj).configFlash(str2, zReConfigHDRIfFlashChanged);
                        }
                    });
                    final ImageView topImage5 = getTopImage(193);
                    if (Util.isAccessible() && topImage5 != null) {
                        topImage5.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o000OO
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f4607o0000o.lambda$onExpandValueChange$6(topImage5);
                            }
                        }, 400L);
                    }
                    z2 = z;
                    break;
                case R.string.pref_camera_hdr_title /* 2131953598 */:
                    CameraStatUtils.trackHdrChanged(this.mCurrentMode, str2);
                    updateConfigItem(194);
                    ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o0000O
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((ConfigChanges) obj).restoreMutexFlash(SupportedConfigFactory.CLOSE_BY_AI);
                        }
                    });
                    if (dataItemConfig.reConfigFlashIfHdrChanged(this.mCurrentMode, str2)) {
                        updateConfigItem(193);
                    }
                    ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o0000OO0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((ConfigChanges) obj).configHdr(str2);
                        }
                    });
                    final ImageView topImage6 = getTopImage(194);
                    if (Util.isAccessible() && topImage6 != null) {
                        topImage6.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o000O000
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f4601o0000o.lambda$onExpandValueChange$9(topImage6);
                            }
                        }, 400L);
                    }
                    Log.d(TAG, "hdr change", new Object[0]);
                    break;
                case R.string.pref_live_duration_title /* 2131953898 */:
                    componentData.setComponentValue(this.mCurrentMode, str2);
                    updateConfigItem(198);
                    LiveSpeedChanges liveSpeedChangesImpl2 = LiveSpeedChanges.impl2();
                    if (liveSpeedChangesImpl2 != null) {
                        liveSpeedChangesImpl2.setMaxDuration(Integer.parseInt(str2));
                    }
                    ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o0000O0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((ConfigChanges) obj).reCheckLiveDurationTip();
                        }
                    });
                    final ImageView topImage7 = getTopImage(198);
                    if (Util.isAccessible() && topImage7 != null) {
                        topImage7.postDelayed(new Runnable() { // from class: com.android.camera.fragment.top.o0000O0O
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f4593o0000o.lambda$onExpandValueChange$19(topImage7);
                            }
                        }, 400L);
                    }
                    break;
            }
            if (z2) {
                return;
            }
            reverseExpandTopBar(true);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void onFlashClick(View view) {
        ComponentConfigFlash componentFlash = ((DataItemConfig) DataRepository.provider().dataConfig()).getComponentFlash();
        if (componentFlash.isDisabled(this.mCurrentMode) || componentFlash.isEmpty() || componentFlash.getItems().size() < 2) {
            return;
        }
        if (componentFlash.getComponentValue(this.mCurrentMode).equals(ComponentConfigFlash.FLASH_VALUE_AMBIENT_LIGHT_WITHOUT_SOFT_LIGHT_ADJUST)) {
            ToastUtils.showToast(getActivity(), getResources().getString(R.string.ambient_lighting_not_adjust_ambient), 80);
            return;
        }
        ColorImageView colorImageView = (ColorImageView) view;
        if (colorImageView.getTag(R.id.top_image_animating) != null) {
            colorImageView.cancelAnimation();
        }
        MistatsWrapper.commonKeyTriggerEvent(MistatsConstants.BaseEvent.FEATURE_NAME, MistatsConstants.FlashAttr.VALUE_FLASH_OUT_BUTTON, null);
        if (componentFlash.disableUpdate()) {
            int disableReasonString = componentFlash.getDisableReasonString();
            if (disableReasonString != 0) {
                ToastUtils.showToast(getActivity(), disableReasonString, 80);
            }
            Log.w(TAG, "ignore click flash for disable update", new Object[0]);
            return;
        }
        if (componentFlash.isNeenExpand()) {
            expandExtraView(componentFlash, view, 193);
            return;
        }
        String componentValue = componentFlash.getComponentValue(this.mCurrentMode);
        String str = componentValue == "0" ? componentFlash.getItems().get(1).mValue : "0";
        componentFlash.setComponentValue(this.mCurrentMode, str);
        onExpandValueChange(componentFlash, componentValue, str);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void onHdrClick(View view) {
        ComponentConfigHdr componentHdr = DataRepository.dataItemConfig().getComponentHdr();
        if (componentHdr.isEmpty() || componentHdr.getItems().size() < 2) {
            return;
        }
        ColorImageView colorImageView = (ColorImageView) view;
        if (colorImageView.getTag(R.id.top_image_animating) != null) {
            colorImageView.cancelAnimation();
        }
        MistatsWrapper.commonKeyTriggerEvent(MistatsConstants.BaseEvent.FEATURE_NAME, MistatsConstants.AlgoAttr.VALUE_HDR_OUT_BUTTON, null);
        if (componentHdr.isNeenExpand()) {
            expandExtraView(componentHdr, view, 194);
            return;
        }
        String componentValue = componentHdr.getComponentValue(this.mCurrentMode);
        String str = componentValue.equals("off") ? componentHdr.getItems().get(1).mValue : "off";
        componentHdr.setComponentValue(this.mCurrentMode, str);
        onExpandValueChange(componentHdr, componentValue, str);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        ValueAnimator valueAnimator = this.mExtraMenuHideAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.mExtraMenuHideAnimator = null;
        }
        super.onStop();
        this.mIsShowTopLyingDirectHint = false;
        directHiddenExtraMenu();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.animation.AnimationDelegate.AnimationResource
    public void provideAnimateElement(int i, List<Completable> list, int i2) {
        boolean z;
        if (isTopExpendAnimRunning()) {
            endTopExpendAnim();
        }
        int i3 = this.mCurrentMode;
        boolean z2 = i2 == 4;
        if (i != i3 && o000Oo0.OooO00o.o000o0o0().o0O00OoO()) {
            this.mIsShowRecommendLandscapeTips = true;
        }
        super.provideAnimateElement(i, list, i2);
        if (isInModeChanging() || i2 == 4) {
            this.mIsShowTopLyingDirectHint = false;
        }
        hideDelayNumber();
        onBackEvent((i2 == 64 || i2 == 16) ? 7 : 4);
        PaintConditionReferred paintCondition = DataRepository.dataItemRunning().getPaintCondition();
        configTopCoverBackground(paintCondition, list, i, i2);
        boolean z3 = this.mDeferAnimVerticalOffset || list != null;
        this.mDeferAnimVerticalOffset = false;
        configTopCoverVerticalOffset(paintCondition, list, list != null, z3);
        if (z2) {
            enableAllDisabledMenuItem();
        }
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.provideAnimateElement(i, list, i2);
        }
        if (this.mTopConfigMenu.getVisibility() != 0 && z2) {
            animateViews(1, false, this.mTopConfigMenu);
        }
        VideoCastStateProtocol videoCastStateProtocolImpl2 = VideoCastStateProtocol.impl2();
        if (this.mIsVideoCastIntent && videoCastStateProtocolImpl2 != null && (videoCastStateProtocolImpl2.isVideoCastStateRecording() || videoCastStateProtocolImpl2.isVideoCastStatePaused())) {
            animateViews(-1, false, this.mTopConfigMenu);
        }
        Optional map = Optional.of(this.mAppController.get()).map(new Function() { // from class: com.android.camera.fragment.top.oo00o
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((AppController) obj).getModeUI();
            }
        });
        if (map.isPresent()) {
            this.mSupportedConfigs = TopViewPositionArray.fillNotUseViewPosition(((IModeUI) map.get()).getTopConfigItems());
            for (int i4 = 0; i4 < this.mSupportedConfigs.size(); i4++) {
                ImageView imageView = this.mConfigViews.get(i4);
                imageView.setEnabled(true);
                TopConfigItem topConfigItem = this.mSupportedConfigs.get(i4);
                TopConfigItem topConfigItem2 = (TopConfigItem) imageView.getTag();
                if (topConfigItem.getConfigItem() == 176) {
                    z = false;
                } else {
                    setTopImageResource(topConfigItem, imageView, i, list != null);
                    z = true;
                }
                if (topConfigItem2 == null || topConfigItem2.getConfigItem() != topConfigItem.getConfigItem()) {
                    imageView.setTag(topConfigItem);
                    if (!z || this.mDisabledFunctionMenu.indexOfKey(topConfigItem.getConfigItem()) < 0 || !this.mDisabledFunctionMenu.get(topConfigItem.getConfigItem())) {
                        configDetectionRectState();
                        if (list == null) {
                            if (z) {
                                AlphaInOnSubscribe.directSetResult(imageView);
                            } else {
                                AlphaOutOnSubscribe.directSetResult(imageView);
                            }
                        } else if (z) {
                            AlphaInOnSubscribe alphaInOnSubscribe = new AlphaInOnSubscribe(imageView);
                            if (this.mCurrentMode == 167 && 193 == topConfigItem.getConfigItem()) {
                                alphaInOnSubscribe.setTargetAlpha(DataRepository.dataItemConfig().getComponentFlash().isDisabled(i) ? 0.4f : 1.0f);
                            }
                            alphaInOnSubscribe.setStartDelayTime(150).setDurationTime(150);
                            list.add(Completable.create(alphaInOnSubscribe));
                        } else {
                            list.add(Completable.create(new AlphaOutOnSubscribe(imageView).setDurationTime(150)));
                        }
                    }
                } else {
                    imageView.setTag(topConfigItem);
                }
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.animation.AnimationDelegate.AnimationResource
    public void provideRotateItem(final List<View> list, final int i) {
        super.provideRotateItem(list, i);
        rotateExtraMenu();
        if (ModuleManager.isPanoramaModule()) {
            this.mConfigViews.forEach(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o00O000o
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    FragmentTopConfig.lambda$provideRotateItem$30(list, (ImageView) obj);
                }
            });
        } else if (isBothLandscapeMode()) {
            this.mConfigViews.forEach(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o00O00
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    FragmentTopConfig.lambda$provideRotateItem$31(i, list, (ImageView) obj);
                }
            });
        } else if (!isLeftLandscapeMode()) {
            list.addAll(this.mConfigViews);
        }
        list.add(this.mMultiSnapNum);
        list.add(this.mCaptureDelayNumber);
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.provideRotateItem(list, i);
        }
        if (this.mTopExpandView == null || isLeftLandscapeMode()) {
            return;
        }
        this.mTopExpandView.provideRotateItem(list, i);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void reInitAlert(final boolean z) {
        if (!CameraSettings.isHandGestureOpen() || DataRepository.dataItemRunning().getHandGestureRunning()) {
            if (!CameraSchedulers.isOnMainThread() || this.mIsExtraMenuShowing) {
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: com.android.camera.fragment.top.o00oOoo
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4631o0000o.lambda$reInitAlert$32(z);
                    }
                }, this.mIsExtraMenuShowing ? 120L : 0L, TimeUnit.MILLISECONDS);
            } else {
                lambda$reInitAlert$32(z);
            }
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public void recheckFlashFrontAdjust(String str) {
        int flashConfigItemIndexInTop = getFlashConfigItemIndexInTop(193);
        if (str != ComponentConfigFlash.FLASH_VALUE_FRONT_SOFT_LIGHT_ADJUST) {
            alertFlashFrontAdjustSwitchLayout(false, false);
            return;
        }
        boolean z = flashConfigItemIndexInTop <= TopViewPositionArray.getConfigViewCount() / 2;
        if (this.mTopExpandView.isShown()) {
            alertFlashFrontAdjustSwitchLayout(true, z);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void refreshExtraMenu() {
        RecyclerView recyclerView;
        if (!this.mIsExtraMenuShowing || (recyclerView = this.mTopExtraMenu) == null || recyclerView.getAdapter() == null) {
            return;
        }
        this.mTopExtraMenu.getAdapter().notifyDataSetChanged();
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void refreshHistogramStatsView() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.refreshHistogramStatsView();
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void refreshTimerBurstText() {
        if (this.mTvShotCountInfinity == null || this.mTvShotCountDot == null) {
            return;
        }
        if (!DataRepository.dataItemLive().getTimerBurstController().isInfinity()) {
            this.mTvShotCountDot.setVisibility(8);
            this.mTvShotCountInfinity.setVisibility(8);
        } else {
            this.mTvShotCountDot.setTextColor(ThemeResource.getInstance().getColor(R.color.timer_burst_tv_shot_count_dot_infinity));
            this.mTvShotCountInfinity.setTextColor(ThemeResource.getInstance().getColor(R.color.timer_burst_tv_shot_count_dot_infinity));
            this.mTvShotCountDot.setVisibility(0);
            this.mTvShotCountInfinity.setVisibility(0);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    public void register(ModeCoordinator modeCoordinator) {
        super.register(modeCoordinator);
        registerBackStack(modeCoordinator, this);
        modeCoordinator.attachProtocol(TopAlert.class, this);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void removeExtraMenu(int i) {
        onBackEvent(i);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void resetTipsWidth() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.checkTipsWidth();
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public boolean reverseExpandTopBar(boolean z) {
        return this.mTopBarAnimationComponent.reverse(z);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void setAiSceneImageLevel(int i) {
        this.mCurrentAiSceneLevel = i;
        Drawable aiSceneDrawable = getAiSceneDrawable(i);
        Drawable aiSceneShadowDrawable = getAiSceneShadowDrawable(i);
        if (aiSceneDrawable == null || aiSceneShadowDrawable == null) {
            aiSceneDrawable = getResources().getDrawable(MiThemeCompat.getOperationTop().getTopConfigRes(getContext(), R.drawable.ic_new_ai_scene_off));
            aiSceneShadowDrawable = getResources().getDrawable(MiThemeCompat.getOperationTop().getTopConfigBgRes(getContext(), R.drawable.ic_new_ai_scene_off));
        }
        ImageView topImage = getTopImage(201);
        if (aiSceneDrawable == null || topImage == null || aiSceneShadowDrawable == null) {
            return;
        }
        topImage.setImageDrawable(aiSceneDrawable);
        if (FlashHalo.getInstance().getHaloEnable()) {
            aiSceneShadowDrawable = null;
        }
        topImage.setBackground(aiSceneShadowDrawable);
        configBottomPopupTips(AiSceneModeConstant.isPopTipRequired(i));
        topImage.setContentDescription(getString(CameraSettings.getAiSceneOpen(this.mCurrentMode) ? R.string.accessibility_ai_scene_on : R.string.accessibility_ai_scene_off));
        if (Util.isAccessible()) {
            String[] stringArray = topImage.getContext().getResources().getStringArray(R.array.ai_scene_res);
            if (!isAdded() || i <= 0 || i >= stringArray.length) {
                return;
            }
            topImage.announceForAccessibility(getString(R.string.accessibility_ai_identify) + stringArray[i]);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void setAlertAnim(boolean z) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.setAlertAnim(z);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.animation.AnimationDelegate.AnimationResource
    public void setClickEnable(boolean z) {
        super.setClickEnable(z);
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.setClickEnable(z);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void setConfigMenuResetWhenRestartmode() {
        this.mTopConfigMenu.setTag(-1);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void setRecordingTimeState(int i) {
        setRecordingTimeState(i, false);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void setShow(boolean z) {
        if (getTopAlert() != null) {
            getTopAlert().setShow(z);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void setTipsState(String str, boolean z) {
        this.mTipsState.put(str, Boolean.valueOf(z));
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setVolumeValue(float[] fArr) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.setAudioMapMoveVolumeValue(fArr);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void showConfigMenu() {
        if (isAdded()) {
            animateViews(1, true, this.mTopConfigMenu);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void showDelayNumber(int i) {
        PresentationDisplayProtocol presentationDisplayProtocolImpl2;
        if (this.mCaptureDelayNumber.getVisibility() != 0) {
            setTopTipMarin(this.mCaptureDelayNumber, this.mCaptureNumberAutoHibernationOffset);
            Completable.create(new AlphaInOnSubscribe(this.mCaptureDelayNumber)).subscribe();
        }
        this.mCaptureDelayNumber.setText(String.valueOf(i));
        if (!o000Oo0.OooO00o.o000o0o0().o0O00O() || (presentationDisplayProtocolImpl2 = PresentationDisplayProtocol.impl2()) == null) {
            return;
        }
        presentationDisplayProtocolImpl2.showDelayNumber(i, false);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void showExtraMenu() {
        FragmentTopAlert topAlert;
        LogU.i(TAG, "config showExtraMenu");
        hideSwitchTip();
        hideAlert();
        initExtraMenu(false);
        animatorExtraMenuBackground(getMenuViewBackgroundHeight(this.mTopExtraMenu), true, true);
        changeTopAlertForAccessibility(false);
        this.mIsExtraMenuShowing = true;
        this.mTopExtraMenu.setVisibility(0);
        this.mTopBackgroundView.setVisibility(0);
        notifyExtraMenuVisibilityChange(true);
        if (this.mIsVideoCastIntent && (topAlert = getTopAlert()) != null) {
            topAlert.hideRecordingTime();
        }
        if (o000Oo0.OooO00o.o000o0o0().o00OO000()) {
            showSimpleAnimation();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public void showJsonAnimation(View view, int i, TopItemResource topItemResource) {
        final ColorImageView colorImageView = (ColorImageView) view;
        if (colorImageView.getTag(R.id.top_image_animating) != null) {
            colorImageView.cancelAnimation();
        }
        int topSelectedAnimID = topItemResource.getTopSelectedAnimID();
        final int newImageResourceId = topItemResource.getNewImageResourceId();
        final int newBackgroundResourceId = topItemResource.getNewBackgroundResourceId();
        colorImageView.setScale(CameraSettings.getResourceFloat(R.dimen.menu_item_scale_size, 0.38f));
        colorImageView.setAnimation(topSelectedAnimID);
        colorImageView.setProgress(1.0f);
        colorImageView.addAnimatorListener(new Animator.AnimatorListener() { // from class: com.android.camera.fragment.top.FragmentTopConfig.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                colorImageView.setTag(R.id.top_image_animating, null);
                colorImageView.clearAnimation();
                colorImageView.removeAllAnimatorListeners();
                colorImageView.setImageResource(newImageResourceId);
                colorImageView.setBackgroundResource(newBackgroundResourceId);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                colorImageView.setTag(R.id.top_image_animating, null);
                colorImageView.clearAnimation();
                colorImageView.removeAllAnimatorListeners();
                colorImageView.setImageResource(newImageResourceId);
                colorImageView.setBackgroundResource(newBackgroundResourceId);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                colorImageView.setBackgroundResource(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            @JacocoForceIgnore
            public void onAnimationRepeat(Animator animator) {
            }
        });
        colorImageView.setTag(R.id.top_image_animating, 1);
        colorImageView.playAnimation();
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public void startLiveShotAnimation() {
        ImageView topImage = getTopImage(206);
        if (topImage != null) {
            Drawable drawable = topImage.getDrawable();
            if (drawable instanceof LayerDrawable) {
                RotateDrawable rotateDrawable = (RotateDrawable) ((LayerDrawable) drawable).getDrawable(0);
                ObjectAnimator objectAnimator = this.mLiveShotAnimator;
                if (objectAnimator == null || objectAnimator.getTarget() != rotateDrawable) {
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(rotateDrawable, a.d, 0, 10000);
                    this.mLiveShotAnimator = objectAnimatorOfInt;
                    objectAnimatorOfInt.setDuration(1000L);
                    this.mLiveShotAnimator.setInterpolator(new CubicEaseInOutInterpolator());
                }
                if (this.mLiveShotAnimator.isRunning()) {
                    this.mLiveShotAnimator.cancel();
                }
                this.mLiveShotAnimator.start();
            }
        }
    }

    @Override // com.android.camera.ui.SlideSwitchButton.SlideSwitchListener
    public void toSlideSwitch(final int i, final String str, String str2) {
        if (isEnableClick()) {
            ConfigChanges.impl().ifPresent(new java.util.function.Consumer() { // from class: com.android.camera.fragment.top.o0O0ooO
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((ConfigChanges) obj).onConfigValueChanged(i, str);
                }
            });
            ExtraAdapter extraAdapter = this.mExtraAdapter;
            if (extraAdapter != null) {
                extraAdapter.notifyDataSetChanged();
            }
            if (Util.isAccessible() && DataRepository.dataItemRunning().isSwitchOn("pref_speech_shutter")) {
                TTSHelper.speakingTextInTalkbackMode(((AppController) getActivity()).getTTSHelper(), str2);
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    public void unRegister(ModeCoordinator modeCoordinator) {
        super.unRegister(modeCoordinator);
        unRegisterBackStack(modeCoordinator, this);
        modeCoordinator.detachProtocol(TopAlert.class, this);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void updateConfigItem(int... iArr) {
        for (int i : iArr) {
            ImageView topImage = getTopImage(i);
            if (topImage != null) {
                setTopImageResource((TopConfigItem) topImage.getTag(), topImage, this.mCurrentMode, false);
            }
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void updateFastmotionProRecordingTime(String str, String str2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.updateFastmotionProRecordingTime(str, str2);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void updateHistogramStatsData(int[] iArr) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.updateHistogramStatsData(iArr);
    }

    @Override // com.android.camera.protocol.protocols.LyingDirectHint
    @JacocoIgnore(ignore = false, key = "supportLyingDirectHint", type = 0)
    public void updateLyingDirectHint(boolean z, boolean z2) {
        FragmentTopAlert topAlert;
        if (!z2) {
            this.mIsShowTopLyingDirectHint = z;
        }
        if (isExtraMenuShowing() || (topAlert = getTopAlert()) == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.updateLyingDirectHint(this.mIsShowTopLyingDirectHint);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    public void updateProVideoRecordingSimpleView(boolean z) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.updateProVideoRecordingSimpleView(z);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void updateRecordingTime(String str) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.updateRecordingTime(str);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void updateRecordingTimeStyle(boolean z) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.updateRecordingTimeStyle(z);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void updateTopAlertLayout() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.updateTopAlertLayout();
    }

    @Override // com.android.camera.fragment.BaseFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mTopConfigMenu.getLayoutParams();
        layoutParams.width = Display.getTopBarWidth(getContext());
        layoutParams.height = Display.getTopBarHeight();
        layoutParams.topMargin = Display.getTopMargin();
        this.mTopConfigMenu.setLayoutParams(layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mTopConfigViewGroup.getLayoutParams();
        marginLayoutParams.height = layoutParams.topMargin + layoutParams.height;
        this.mTopConfigViewGroup.setLayoutParams(marginLayoutParams);
        this.mTopConfigMenuHeight = marginLayoutParams.height;
        this.mTopBackgroundHeight = Display.getTopCoverHeight();
        this.mTopBackgroundView.initWidthHeight(Display.getAppBoundWidth(), this.mTopBackgroundHeight);
        ((ViewGroup.MarginLayoutParams) this.mTopBackgroundView.getLayoutParams()).height = o000Oo0.OooO00o.o000o0o0().o00OO000() ? (int) (((double) this.mTopBackgroundHeight) * 1.2d) : this.mTopBackgroundHeight;
        if (Display.fitDisplayFat()) {
            this.mTopBackgroundView.setTopFloating(true, Display.getBackgroundLeftMargin());
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioNewDescTip(String str, int i, int i2, long j) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertAiAudioNewDescTip(str, i, i2, j);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioSingleDescTip(String str, int i, int i2, long j) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertAiAudioSingleDescTip(str, i, i2, j);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertAiDetectTipHint(int i, String str, long j) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertRecommendTipHint(i, str, j);
    }

    public void alertFlash(int i, String str, boolean z, boolean z2) {
        ImageView topImage;
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        if (z2 && i == 0 && z && (topImage = getTopImage(193)) != null) {
            topImage.performClick();
        }
        topAlert.alertFlash(i, str);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertRecommendDescTip(String str, int i, int i2, long j) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertRecommendDescTip(str, i, i2, j);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void setRecordingTimeState(int i, boolean z) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.setRecordingTimeState(i, z);
        } else {
            FragmentTopAlert.setPendingRecordingState(i);
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertSwitchTip(String str, int i, String str2) {
        alertSwitchTip(str, i, 1, str2, 3000L);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertTopHint(int i, int i2, long j) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertTopHint(i, i2, j);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertVideoUltraClear(int i, String str) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertVideoUltraClear(i, str, !(!this.mIsExtraMenuShowing));
        }
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertRecommendDescTip(String str, int i, String str2) {
        alertRecommendDescTip(str, i, str2, 3000L);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertSwitchTip(String str, int i, int i2) {
        alertSwitchTip(str, i, getString(i2));
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertHDR(int i, boolean z, boolean z2) {
        alertHDR(i, z, z2, true);
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void alertRecommendDescTip(String str, int i, String str2, long j) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing(topAlert)) {
            return;
        }
        topAlert.alertRecommendDescTip(str, i, str2, j);
    }

    @Override // com.android.camera.protocol.protocols.LyingDirectHint
    @JacocoForceIgnore
    public void directHideLyingDirectHint() {
    }

    @Override // com.android.camera.protocol.protocols.TopAlert
    public void onTopAnimClick(View view) {
    }
}
