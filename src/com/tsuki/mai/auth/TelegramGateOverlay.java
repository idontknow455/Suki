package com.tsuki.mai.auth;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.CountDownTimer;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes3.dex */
public final class TelegramGateOverlay {
    private static final String OVERLAY_TAG = "tsuki_telegram_gate_overlay";
    private static WeakReference<Activity> activeActivity = new WeakReference<>(null);
    private static CountDownTimer activeTimer;
    private static String lastVerifyCheckMessage;
    private static boolean lastVerifyCheckOk;
    private static boolean manualCodeVisible;
    private static String pendingCode;
    private static long pendingCodeExpiresAtMs;
    private static String pendingDeepLink;
    private static FrameLayout rootOverlay;

    public static void showOrUpdate(Activity activity, AccountPolicyManager accountPolicyManager) {
    }

    private TelegramGateOverlay() {
    }

    private static void showOrUpdateInternal(Activity activity, AccountPolicyManager accountPolicyManager) {
        ViewGroup decor;
        if (activity == null || activity.isFinishing() || (decor = getDecor(activity)) == null) {
        }
        cancelTimer();
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        if (rootOverlay == null || activeActivity.get() != activity || rootOverlay.getParent() != decor) {
            dismiss(activeActivity.get());
            rootOverlay = buildOverlayFrame(activity);
            activeActivity = new WeakReference<>(activity);
            decor.addView(rootOverlay, new ViewGroup.LayoutParams(-1, -1));
        }
        rootOverlay.removeAllViews();
        rootOverlay.bringToFront();
        rootOverlay.requestFocus();
        ScrollView scrollView = new ScrollView(activity);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setOverScrollMode(2);
        rootOverlay.addView(scrollView, new FrameLayout.LayoutParams(-1, -2, 17));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(m22dp(displayMetrics, 20.0f), m22dp(displayMetrics, 28.0f), m22dp(displayMetrics, 20.0f), m22dp(displayMetrics, 28.0f));
        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(m22dp(displayMetrics, 22.0f), m22dp(displayMetrics, 24.0f), m22dp(displayMetrics, 22.0f), m22dp(displayMetrics, 22.0f));
        linearLayout2.setBackground(makeRoundedCard(displayMetrics, -15329764, 654311423, 24.0f));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(Math.min(m22dp(displayMetrics, 400.0f), displayMetrics.widthPixels - m22dp(displayMetrics, 40.0f)), -2));
        AccountPolicy currentPolicy = accountPolicyManager.getCurrentPolicy();
        if (accountPolicyManager.isOfflinePromptActive()) {
            renderOfflinePrompt(activity, accountPolicyManager, linearLayout2, displayMetrics);
            return;
        }
        if (currentPolicy == null) {
            renderChecking(activity, linearLayout2, displayMetrics);
            return;
        }
        switch (currentPolicy.getGateState()) {
            case RESTRICTED_LOCK:
                renderRestrictedLock(activity, accountPolicyManager, currentPolicy, linearLayout2, displayMetrics);
                break;
            case LINK_REQUIRED:
                renderTelegramVerify(activity, accountPolicyManager, currentPolicy, false, linearLayout2, displayMetrics);
                break;
            case REFRESH_REQUIRED:
                renderTelegramVerify(activity, accountPolicyManager, currentPolicy, true, linearLayout2, displayMetrics);
                break;
            case CHECKING:
            case VERIFIED:
                renderChecking(activity, linearLayout2, displayMetrics);
                break;
        }
    }

    public static void dismiss(Activity activity) {
        ViewGroup decor;
        View viewFindViewWithTag;
        ViewGroup viewGroup;
        cancelTimer();
        lastVerifyCheckMessage = null;
        lastVerifyCheckOk = false;
        if (rootOverlay != null) {
            if (rootOverlay.getParent() instanceof ViewGroup) {
                viewGroup = (ViewGroup) rootOverlay.getParent();
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(rootOverlay);
            }
            rootOverlay = null;
        }
        if (activity == null || (decor = getDecor(activity)) == null || (viewFindViewWithTag = decor.findViewWithTag(OVERLAY_TAG)) == null) {
            return;
        }
        decor.removeView(viewFindViewWithTag);
    }

    private static FrameLayout buildOverlayFrame(final Activity activity) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setTag(OVERLAY_TAG);
        frameLayout.setBackgroundColor(-15921904);
        frameLayout.setClickable(true);
        frameLayout.setFocusable(true);
        frameLayout.setFocusableInTouchMode(true);
        frameLayout.setElevation(998.0f);
        frameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.14
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return TelegramGateOverlay.lambda$buildOverlayFrame$0(view, motionEvent);
            }
        });
        frameLayout.setOnKeyListener(new View.OnKeyListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.15
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return TelegramGateOverlay.lambda$buildOverlayFrame$1(activity, view, i, keyEvent);
            }
        });
        return frameLayout;
    }

    static /* synthetic */ boolean lambda$buildOverlayFrame$0(View view, MotionEvent motionEvent) {
        return true;
    }

    static /* synthetic */ boolean lambda$buildOverlayFrame$1(Activity activity, View view, int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 1) {
            return i == 4;
        }
        activity.moveTaskToBack(true);
        return true;
    }

    private static void renderChecking(Activity activity, LinearLayout linearLayout, DisplayMetrics displayMetrics) {
        addBadge(activity, linearLayout, displayMetrics, "TSUKI", -14326805);
        addTitle(activity, linearLayout, displayMetrics, "Checking Account...");
        addSubtitle(activity, linearLayout, displayMetrics, "Verifying your Tsuki session and Telegram status.");
    }

    private static void renderOfflinePrompt(final Activity activity, final AccountPolicyManager accountPolicyManager, LinearLayout linearLayout, DisplayMetrics displayMetrics) {
        String str;
        addBadge(activity, linearLayout, displayMetrics, "OFFLINE", -2525434);
        addTitle(activity, linearLayout, displayMetrics, "Connection Required");
        String lastSyncError = accountPolicyManager.getLastSyncError();
        if (lastSyncError != null && !lastSyncError.isEmpty()) {
            str = "Could not reach Tsuki verification server (" + lastSyncError + ").";
        } else {
            str = "Connect to the internet to verify your Telegram account.";
        }
        addSubtitle(activity, linearLayout, displayMetrics, str);
        TextView textViewMakePrimaryButton = makePrimaryButton(activity, displayMetrics, "Retry Connection", -14326805);
        textViewMakePrimaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                accountPolicyManager.manualRefreshNow(activity);
            }
        });
        linearLayout.addView(textViewMakePrimaryButton, lpTop(displayMetrics, 16, -1, m22dp(displayMetrics, 52.0f)));
        AccountPolicy currentPolicy = accountPolicyManager.getCurrentPolicy();
        if (currentPolicy == null || !currentPolicy.isBannedOrSuspended()) {
            TextView textViewMakeGhostButton = makeGhostButton(activity, displayMetrics, "Work Offline (Local Only)");
            textViewMakeGhostButton.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    accountPolicyManager.enterOfflineLocalMode();
                }
            });
            linearLayout.addView(textViewMakeGhostButton, lpTop(displayMetrics, 10, -1, m22dp(displayMetrics, 46.0f)));
        }
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [com.tsuki.mai.auth.TelegramGateOverlay$1] */
    private static void renderRestrictedLock(Activity activity, AccountPolicyManager accountPolicyManager, AccountPolicy accountPolicy, LinearLayout linearLayout, DisplayMetrics displayMetrics) {
        String str;
        final Activity activity2;
        final AccountPolicyManager accountPolicyManager2;
        boolean zEquals = "BANNED".equals(accountPolicy.accountStatus);
        addBadge(activity, linearLayout, displayMetrics, zEquals ? "BANNED" : "TEMP-BANNED", zEquals ? -2349530 : -2525434);
        addTitle(activity, linearLayout, displayMetrics, zEquals ? "Account Banned" : "Account Suspended");
        if (zEquals) {
            str = "Your access to Tsuki has been permanently revoked.";
        } else {
            str = "Your access to Tsuki is temporarily suspended.";
        }
        addSubtitle(activity, linearLayout, displayMetrics, "Reason: " + accountPolicy.getDisplayMessage(str).replaceFirst("^\\[(TBAN|TMUTE)\\]\\s*", ""));
        if (zEquals || accountPolicy.suspensionExpiresAtMs <= System.currentTimeMillis()) {
            activity2 = activity;
            accountPolicyManager2 = accountPolicyManager;
        } else {
            final TextView textView = new TextView(activity);
            textView.setTextColor(-278748);
            textView.setTextSize(2, 14.0f);
            textView.setTypeface(Typeface.MONOSPACE, 1);
            textView.setGravity(17);
            textView.setPadding(m22dp(displayMetrics, 12.0f), m22dp(displayMetrics, 10.0f), m22dp(displayMetrics, 12.0f), m22dp(displayMetrics, 10.0f));
            textView.setBackground(makeRoundedCard(displayMetrics, 452706084, 872136484, 14.0f));
            linearLayout.addView(textView, lpTop(displayMetrics, 14, -1, -2));
            long jMax = Math.max(0L, accountPolicy.suspensionExpiresAtMs - System.currentTimeMillis());
            textView.setText("Unlocks in " + formatDuration(jMax));
            activity2 = activity;
            accountPolicyManager2 = accountPolicyManager;
            activeTimer = new CountDownTimer(jMax, 1000L) { // from class: com.tsuki.mai.auth.TelegramGateOverlay.1
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    textView.setText("Unlocks in " + TelegramGateOverlay.formatDuration(j));
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    textView.setText("Suspension expired — checking...");
                    accountPolicyManager2.manualRefreshNow(activity2);
                }
            }.start();
        }
        final TextView textViewMakeGhostButton = makeGhostButton(activity2, displayMetrics, "Check Status");
        textViewMakeGhostButton.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TelegramGateOverlay.lambda$renderRestrictedLock$5(textViewMakeGhostButton, accountPolicyManager2, activity2, view);
            }
        });
        linearLayout.addView(textViewMakeGhostButton, lpTop(displayMetrics, 16, -1, m22dp(displayMetrics, 48.0f)));
    }

    static /* synthetic */ void lambda$renderRestrictedLock$5(final TextView textView, AccountPolicyManager accountPolicyManager, final Activity activity, View view) {
        textView.setEnabled(false);
        textView.setText("Checking...");
        accountPolicyManager.manualRefreshNow(activity, new AccountPolicyManager.ActionCallback() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.18
            @Override // com.tsuki.mai.auth.AccountPolicyManager.ActionCallback
            public final void onComplete(boolean z, String str) {
                TelegramGateOverlay.lambda$renderRestrictedLock$4(textView, activity, z, str);
            }
        });
    }

    static /* synthetic */ void lambda$renderRestrictedLock$4(TextView textView, Activity activity, boolean z, String str) {
        textView.setEnabled(true);
        textView.setText("Check Status");
        if (z) {
            str = "Verified!";
        }
        Toast.makeText(activity, str, 0).show();
    }

    private static void renderTelegramVerify(final Activity activity, final AccountPolicyManager accountPolicyManager, final AccountPolicy accountPolicy, final boolean z, LinearLayout linearLayout, final DisplayMetrics displayMetrics) {
        int i;
        TextView textView;
        LinearLayout linearLayout2;
        int i2;
        String str;
        String str2;
        String str3;
        addBadge(activity, linearLayout, displayMetrics, z ? "REFRESH" : "TELEGRAM", -14326805);
        addTitle(activity, linearLayout, displayMetrics, z ? "Refresh Verification" : "Verify with Telegram");
        if (!z) {
            addSubtitle(activity, linearLayout, displayMetrics, "1) Tap Get Verification Code\n2) Copy your unique code\n3) Continue to bot and send  /link YOUR_CODE");
        } else {
            if ("BOT_UNREACHABLE".equals(accountPolicy.verificationReason)) {
                str = "Your Telegram bot chat is unreachable or blocked. Generate a new code and verify again.";
            } else {
                str = "Your Telegram username changed. Generate a code and verify again to continue.";
            }
            addSubtitle(activity, linearLayout, displayMetrics, str);
            if (accountPolicy.telegramUsername != null) {
                str2 = "@" + accountPolicy.telegramUsername;
            } else {
                str2 = "(none)";
            }
            if (accountPolicy.pendingTelegramUsername != null) {
                str3 = "@" + accountPolicy.pendingTelegramUsername;
            } else {
                str3 = "(updated)";
            }
            addPill(activity, linearLayout, displayMetrics, str2 + "  →  " + str3, -7092739);
        }
        final TextView textViewMakePrimaryButton = makePrimaryButton(activity, displayMetrics, z ? "Get Refresh Code" : "Get Verification Code", -14326805);
        linearLayout.addView(textViewMakePrimaryButton, lpTop(displayMetrics, 18, -1, m22dp(displayMetrics, 52.0f)));
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(1);
        if ((pendingCode != null && System.currentTimeMillis() < pendingCodeExpiresAtMs) || manualCodeVisible) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout3.setVisibility(i);
        linearLayout.addView(linearLayout3, lpTop(displayMetrics, 12, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(activity);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        linearLayout3.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 16.0f);
        textView2.setTypeface(Typeface.MONOSPACE, 1);
        textView2.setGravity(17);
        textView2.setPadding(m22dp(displayMetrics, 14.0f), m22dp(displayMetrics, 12.0f), m22dp(displayMetrics, 14.0f), m22dp(displayMetrics, 12.0f));
        textView2.setBackground(makeRoundedCard(displayMetrics, -15921904, 1442840575, 14.0f));
        textView2.setTextIsSelectable(true);
        linearLayout4.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(activity);
        textView3.setText("Copy");
        textView3.setTextColor(-1);
        textView3.setTextSize(2, 13.0f);
        textView3.setTypeface(Typeface.SANS_SERIF, 1);
        textView3.setGravity(17);
        textView3.setPadding(m22dp(displayMetrics, 16.0f), m22dp(displayMetrics, 12.0f), m22dp(displayMetrics, 16.0f), m22dp(displayMetrics, 12.0f));
        textView3.setBackground(makeRoundedCard(displayMetrics, -13156015, 0, 12.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = m22dp(displayMetrics, 8.0f);
        linearLayout4.addView(textView3, layoutParams);
        final TextView textView4 = new TextView(activity);
        textView4.setTextColor(-6511697);
        textView4.setTextSize(2, 12.0f);
        textView4.setGravity(17);
        linearLayout3.addView(textView4, lpTop(displayMetrics, 6, -1, -2));
        TextView textView5 = new TextView(activity);
        textView5.setTextColor(-4208683);
        textView5.setTextSize(2, 12.0f);
        textView5.setGravity(17);
        textView5.setText("Copy the code, then open bot and send: /link YOUR_CODE");
        linearLayout3.addView(textView5, lpTop(displayMetrics, 6, -1, -2));
        TextView textViewMakePrimaryButton2 = makePrimaryButton(activity, displayMetrics, "Continue to Telegram Bot", -15293622);
        textViewMakePrimaryButton2.setVisibility(8);
        linearLayout3.addView(textViewMakePrimaryButton2, lpTop(displayMetrics, 10, -1, m22dp(displayMetrics, 48.0f)));
        if (pendingCode == null || System.currentTimeMillis() >= pendingCodeExpiresAtMs) {
            textView = textViewMakePrimaryButton2;
            linearLayout2 = linearLayout3;
            i2 = 0;
        } else {
            linearLayout2 = linearLayout3;
            textView = textViewMakePrimaryButton2;
            i2 = 0;
            bindPendingCodeUi(activity, z, pendingCode, pendingCodeExpiresAtMs, linearLayout2, textView2, textView4);
            textView.setVisibility(0);
            manualCodeVisible = true;
            linearLayout2.setVisibility(0);
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TelegramGateOverlay.lambda$renderTelegramVerify$6(activity, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TelegramGateOverlay.lambda$renderTelegramVerify$7(activity, accountPolicy, accountPolicyManager, view);
            }
        });
        final LinearLayout linearLayout5 = linearLayout2;
        final TextView textView6 = textView;
        textViewMakePrimaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TelegramGateOverlay.lambda$renderTelegramVerify$8(textViewMakePrimaryButton, accountPolicyManager, z, linearLayout5, textView6, activity, textView2, textView4, view);
            }
        });
        final TextView textView7 = new TextView(activity);
        textView7.setTextSize(2, 13.0f);
        textView7.setTypeface(Typeface.SANS_SERIF, 1);
        textView7.setGravity(17);
        textView7.setPadding(m22dp(displayMetrics, 12.0f), m22dp(displayMetrics, 8.0f), m22dp(displayMetrics, 12.0f), m22dp(displayMetrics, 8.0f));
        if (lastVerifyCheckMessage != null && !lastVerifyCheckMessage.isEmpty()) {
            textView7.setVisibility(i2);
            textView7.setText(lastVerifyCheckMessage);
            textView7.setTextColor(lastVerifyCheckOk ? -11870592 : -495247);
            textView7.setBackground(makeRoundedCard(displayMetrics, lastVerifyCheckOk ? 438486366 : 451888196, lastVerifyCheckOk ? 1143129438 : 1156531268, 12.0f));
        } else {
            textView7.setVisibility(8);
        }
        linearLayout.addView(textView7, lpTop(displayMetrics, 10, -1, -2));
        final TextView textViewMakeGhostButton = makeGhostButton(activity, displayMetrics, "I've verified — Check status");
        textViewMakeGhostButton.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TelegramGateOverlay.lambda$renderTelegramVerify$10(accountPolicyManager, textViewMakeGhostButton, activity, textView7, displayMetrics, view);
            }
        });
        linearLayout.addView(textViewMakeGhostButton, lpTop(displayMetrics, 8, -1, m22dp(displayMetrics, 42.0f)));
        if (z) {
            TextView textViewMakeGhostButton2 = makeGhostButton(activity, displayMetrics, "Sign out / Switch account");
            textViewMakeGhostButton2.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.25
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TelegramGateOverlay.confirmSignOut(activity, accountPolicyManager);
                }
            });
            linearLayout.addView(textViewMakeGhostButton2, lpTop(displayMetrics, 6, -1, m22dp(displayMetrics, 42.0f)));
        }
    }

    static /* synthetic */ void lambda$renderTelegramVerify$6(Activity activity, View view) {
        String str = pendingCode;
        if (str == null || str.trim().isEmpty()) {
            Toast.makeText(activity, "Generate code first", 0).show();
        } else {
            copyToClipboard(activity, str);
            Toast.makeText(activity, "Code copied", 0).show();
        }
    }

    static /* synthetic */ void lambda$renderTelegramVerify$7(Activity activity, AccountPolicy accountPolicy, AccountPolicyManager accountPolicyManager, View view) {
        String str = pendingCode;
        if (str == null || str.trim().isEmpty()) {
            Toast.makeText(activity, "Generate code first", 0).show();
            return;
        }
        String str2 = pendingDeepLink;
        if ((str2 == null || str2.isEmpty()) && accountPolicy != null && accountPolicy.botUsername != null && !accountPolicy.botUsername.isEmpty()) {
            str2 = "https://t.me/" + accountPolicy.botUsername;
        }
        if (str2 == null || str2.isEmpty()) {
            Toast.makeText(activity, "Bot link unavailable. Open Telegram and send /link " + str, 1).show();
            return;
        }
        accountPolicyManager.getStore().setPendingTelegramReturn(true);
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2));
            intent.addFlags(268435456);
            activity.startActivity(intent);
        } catch (Throwable th) {
            Toast.makeText(activity, "Could not open Telegram. Send /link " + str + " to the bot.", 1).show();
        }
    }

    static /* synthetic */ void lambda$renderTelegramVerify$8(final TextView textView, AccountPolicyManager accountPolicyManager, final boolean z, final LinearLayout linearLayout, final TextView textView2, final Activity activity, final TextView textView3, final TextView textView4, View view) {
        textView.setEnabled(false);
        textView.setText("Generating code...");
        accountPolicyManager.requestLinkCode(z, new AccountPolicyManager.CodeCallback() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.2
            @Override // com.tsuki.mai.auth.AccountPolicyManager.CodeCallback
            public void onSuccess(String str, String str2, String str3, long j) {
                textView.setEnabled(true);
                textView.setText("Get New Code");
                TelegramGateOverlay.pendingCode = str;
                TelegramGateOverlay.pendingDeepLink = str2;
                TelegramGateOverlay.pendingCodeExpiresAtMs = System.currentTimeMillis() + (j * 1000);
                TelegramGateOverlay.manualCodeVisible = true;
                linearLayout.setVisibility(0);
                textView2.setVisibility(0);
                TelegramGateOverlay.bindPendingCodeUi(activity, z, str, TelegramGateOverlay.pendingCodeExpiresAtMs, linearLayout, textView3, textView4);
                TelegramGateOverlay.copyToClipboard(activity, str);
                Toast.makeText(activity, "Code copied. Continue to bot, then send /link " + str, 1).show();
            }

            @Override // com.tsuki.mai.auth.AccountPolicyManager.CodeCallback
            public void onError(String str) {
                textView.setEnabled(true);
                textView.setText(z ? "Get Refresh Code" : "Get Verification Code");
                Toast.makeText(activity, str, 1).show();
            }
        });
    }

    static /* synthetic */ void lambda$renderTelegramVerify$10(AccountPolicyManager accountPolicyManager, final TextView textView, final Activity activity, final TextView textView2, final DisplayMetrics displayMetrics, View view) {
        accountPolicyManager.getStore().setPendingTelegramReturn(false);
        textView.setEnabled(false);
        textView.setText("Checking...");
        accountPolicyManager.manualRefreshNow(activity, new AccountPolicyManager.ActionCallback() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.16
            @Override // com.tsuki.mai.auth.AccountPolicyManager.ActionCallback
            public final void onComplete(boolean z, String str) {
                TelegramGateOverlay.lambda$renderTelegramVerify$9(textView, textView2, displayMetrics, activity, z, str);
            }
        });
    }

    static /* synthetic */ void lambda$renderTelegramVerify$9(TextView textView, TextView textView2, DisplayMetrics displayMetrics, Activity activity, boolean z, String str) {
        textView.setEnabled(true);
        textView.setText("I've verified — Check status");
        lastVerifyCheckOk = z;
        if (z) {
            str = "Verified";
        } else if (str == null || str.isEmpty()) {
            str = "Not verified";
        }
        lastVerifyCheckMessage = str;
        textView2.setVisibility(0);
        textView2.setText(lastVerifyCheckMessage);
        textView2.setTextColor(z ? -11870592 : -495247);
        textView2.setBackground(makeRoundedCard(displayMetrics, z ? 438486366 : 451888196, z ? 1143129438 : 1156531268, 12.0f));
        Toast.makeText(activity, lastVerifyCheckMessage, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void confirmSignOut(final Activity activity, final AccountPolicyManager accountPolicyManager) {
        new AlertDialog.Builder(activity).setTitle("Sign out / Switch account").setMessage("This will clear local session on this device. You will need to verify again.").setPositiveButton("Sign out", new DialogInterface.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                accountPolicyManager.signOutAndReset(activity);
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tsuki.mai.auth.TelegramGateOverlay$3] */
    public static void bindPendingCodeUi(final Activity activity, boolean z, String str, long j, LinearLayout linearLayout, TextView textView, final TextView textView2) {
        linearLayout.setVisibility(0);
        final String str2 = (z ? "/refresh " : "/link ") + str;
        textView.setText(str2);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TelegramGateOverlay.lambda$bindPendingCodeUi$13(activity, str2, view);
            }
        });
        cancelTimer();
        activeTimer = new CountDownTimer(Math.max(1000L, j - System.currentTimeMillis()), 1000L) { // from class: com.tsuki.mai.auth.TelegramGateOverlay.3
            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                textView2.setText("Tap code to copy • expires in " + TelegramGateOverlay.formatDuration(j2));
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                textView2.setText("Code expired — tap button above for a new one.");
            }
        }.start();
    }

    static /* synthetic */ void lambda$bindPendingCodeUi$13(Activity activity, String str, View view) {
        copyToClipboard(activity, str);
        Toast.makeText(activity, "Copied " + str, 0).show();
    }

    public static void showFeatureRestrictedDialog(Activity activity, String str, String str2) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        new AlertDialog.Builder(activity, 4).setTitle("Feature Restricted (" + str + ")").setMessage(str2).setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
    }

    public static void showAccountSheet(Context context) {
        String string;
        String str;
        String strJoin;
        String str2;
        StringBuilder sb;
        String str3;
        if (context instanceof Activity) {
            final Activity activity = (Activity) context;
            if (activity.isFinishing()) {
                return;
            }
            final AccountPolicyManager accountPolicyManager = AccountPolicyManager.getInstance(activity);
            AccountPolicy currentPolicy = accountPolicyManager.getCurrentPolicy();
            DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setOrientation(1);
            linearLayout.setPadding(m22dp(displayMetrics, 20.0f), m22dp(displayMetrics, 14.0f), m22dp(displayMetrics, 20.0f), m22dp(displayMetrics, 10.0f));
            final String str4 = (currentPolicy == null || currentPolicy.uid == null || currentPolicy.uid.isEmpty()) ? "(none)" : currentPolicy.uid;
            if (currentPolicy != null && currentPolicy.telegramLinked) {
                if (currentPolicy.telegramUsername != null) {
                    str2 = currentPolicy.telegramUsername;
                    sb = new StringBuilder();
                    str3 = "@";
                } else {
                    str2 = currentPolicy.telegramId;
                    sb = new StringBuilder();
                    str3 = "ID ";
                }
                string = sb.append(str3).append(str2).toString();
            } else {
                string = "Not Linked";
            }
            if (currentPolicy == null || currentPolicy.userNumber <= 0) {
                str = "Pending";
            } else {
                str = "#" + currentPolicy.userNumber;
            }
            String str5 = currentPolicy != null ? currentPolicy.accountStatus : "CHECKING";
            if (currentPolicy != null && !currentPolicy.authProviders.isEmpty()) {
                strJoin = String.join(", ", currentPolicy.authProviders);
            } else {
                strJoin = "anonymous";
            }
            addInfoLine(activity, linearLayout, displayMetrics, "Member ID", str);
            addInfoLine(activity, linearLayout, displayMetrics, "Status", str5);
            addInfoLine(activity, linearLayout, displayMetrics, "Telegram", string);
            addInfoLine(activity, linearLayout, displayMetrics, "Providers", strJoin);
            TextView textView = new TextView(activity);
            textView.setText("UID (tap to copy): " + str4);
            textView.setTextColor(-7092739);
            textView.setTextSize(2, 12.0f);
            textView.setTypeface(Typeface.MONOSPACE);
            textView.setPadding(0, m22dp(displayMetrics, 8.0f), 0, m22dp(displayMetrics, 4.0f));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TelegramGateOverlay.lambda$showAccountSheet$14(activity, str4, view);
                }
            });
            linearLayout.addView(textView);
            AlertDialog.Builder neutralButton = new AlertDialog.Builder(activity, 4).setTitle("Tsuki Identity & Telegram").setView(linearLayout).setPositiveButton("Close", (DialogInterface.OnClickListener) null).setNeutralButton("Sync Policy", new DialogInterface.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.10
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    accountPolicyManager.manualRefreshNow(activity);
                }
            });
            if (currentPolicy != null && currentPolicy.telegramLinked && "ACTIVE".equals(currentPolicy.accountStatus)) {
                neutralButton.setNegativeButton("Link Email / Unlink", new DialogInterface.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.11
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        TelegramGateOverlay.showAccountActionsDialog(activity, accountPolicyManager);
                    }
                });
            } else {
                neutralButton.setNegativeButton("Link Email / Sign Out", new DialogInterface.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.12
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        TelegramGateOverlay.showAccountActionsDialog(activity, accountPolicyManager);
                    }
                });
            }
            neutralButton.show();
        }
    }

    static /* synthetic */ void lambda$showAccountSheet$14(Activity activity, String str, View view) {
        copyToClipboard(activity, str);
        Toast.makeText(activity, "UID copied", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showAccountActionsDialog(final Activity activity, final AccountPolicyManager accountPolicyManager) {
        final String[] strArr;
        AccountPolicy currentPolicy = accountPolicyManager.getCurrentPolicy();
        if (currentPolicy != null && currentPolicy.telegramLinked && "ACTIVE".equals(currentPolicy.accountStatus)) {
            strArr = new String[]{"Link Email & Password (Keep UID)", "Unlink Telegram", "Sign Out"};
        } else {
            strArr = new String[]{"Link Email & Password (Keep UID)", "Sign Out"};
        }
        new AlertDialog.Builder(activity, 4).setTitle("Account Actions").setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                TelegramGateOverlay.lambda$showAccountActionsDialog$20(strArr, activity, accountPolicyManager, dialogInterface, i);
            }
        }).show();
    }

    static /* synthetic */ void lambda$showAccountActionsDialog$20(String[] strArr, final Activity activity, final AccountPolicyManager accountPolicyManager, DialogInterface dialogInterface, int i) {
        String str = strArr[i];
        if (str.startsWith("Link Email")) {
            showLinkEmailDialog(activity, accountPolicyManager);
        } else if (str.equals("Unlink Telegram")) {
            accountPolicyManager.unlinkTelegram(new AccountPolicyManager.ActionCallback() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.19
                @Override // com.tsuki.mai.auth.AccountPolicyManager.ActionCallback
                public final void onComplete(boolean z, String str2) {
                    TelegramGateOverlay.lambda$showAccountActionsDialog$18(activity, z, str2);
                }
            });
        } else if (str.equals("Sign Out")) {
            new AlertDialog.Builder(activity, 4).setTitle("Sign Out?").setMessage("Signing out of an anonymous account resets your local session and requires re-verifying Telegram.").setPositiveButton("Sign Out", new DialogInterface.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.20
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface2, int i2) {
                    accountPolicyManager.signOutAndReset(activity);
                }
            }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
        }
    }

    static /* synthetic */ void lambda$showAccountActionsDialog$18(Activity activity, boolean z, String str) {
        Toast.makeText(activity, str, 1).show();
    }

    private static void showLinkEmailDialog(final Activity activity, final AccountPolicyManager accountPolicyManager) {
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(m22dp(displayMetrics, 20.0f), m22dp(displayMetrics, 10.0f), m22dp(displayMetrics, 20.0f), m22dp(displayMetrics, 10.0f));
        final EditText editText = new EditText(activity);
        editText.setHint("Email");
        editText.setInputType(33);
        linearLayout.addView(editText);
        final EditText editText2 = new EditText(activity);
        editText2.setHint("Password (min 6 chars)");
        editText2.setInputType(Token.FINALLY);
        linearLayout.addView(editText2);
        new AlertDialog.Builder(activity, 4).setTitle("Upgrade Account with Email").setView(linearLayout).setPositiveButton("Link", new DialogInterface.OnClickListener() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.13
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                TelegramGateOverlay.lambda$showLinkEmailDialog$22(editText, editText2, accountPolicyManager, activity, dialogInterface, i);
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    static /* synthetic */ void lambda$showLinkEmailDialog$22(EditText editText, EditText editText2, AccountPolicyManager accountPolicyManager, final Activity activity, DialogInterface dialogInterface, int i) {
        accountPolicyManager.linkEmailPassword(editText.getText().toString().trim(), editText2.getText().toString(), new AccountPolicyManager.ActionCallback() { // from class: com.tsuki.mai.auth.TelegramGateOverlay.26
            @Override // com.tsuki.mai.auth.AccountPolicyManager.ActionCallback
            public final void onComplete(boolean z, String str) {
                TelegramGateOverlay.lambda$showLinkEmailDialog$21(activity, z, str);
            }
        });
    }

    static /* synthetic */ void lambda$showLinkEmailDialog$21(Activity activity, boolean z, String str) {
        Toast.makeText(activity, str, 1).show();
    }

    private static void addInfoLine(Context context, LinearLayout linearLayout, DisplayMetrics displayMetrics, String str, String str2) {
        TextView textView = new TextView(context);
        textView.setText(str + ": " + str2);
        textView.setTextColor(-1710101);
        textView.setTextSize(2, 14.0f);
        textView.setPadding(0, m22dp(displayMetrics, 3.0f), 0, m22dp(displayMetrics, 3.0f));
        linearLayout.addView(textView);
    }

    private static void addBadge(Context context, LinearLayout linearLayout, DisplayMetrics displayMetrics, String str, int i) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(2, 11.0f);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setPadding(m22dp(displayMetrics, 10.0f), m22dp(displayMetrics, 4.0f), m22dp(displayMetrics, 10.0f), m22dp(displayMetrics, 4.0f));
        textView.setBackground(makeRoundedCard(displayMetrics, i, 872415231, 999.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        linearLayout.addView(textView, layoutParams);
    }

    private static void addTitle(Context context, LinearLayout linearLayout, DisplayMetrics displayMetrics, String str) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(2, 21.0f);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setGravity(17);
        linearLayout.addView(textView, lpTop(displayMetrics, 14, -1, -2));
    }

    private static void addSubtitle(Context context, LinearLayout linearLayout, DisplayMetrics displayMetrics, String str) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-6184534);
        textView.setTextSize(2, 13.5f);
        textView.setGravity(17);
        linearLayout.addView(textView, lpTop(displayMetrics, 8, -1, -2));
    }

    private static void addPill(Context context, LinearLayout linearLayout, DisplayMetrics displayMetrics, String str, int i) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(i);
        textView.setTextSize(2, 13.0f);
        textView.setTypeface(Typeface.MONOSPACE, 1);
        textView.setGravity(17);
        textView.setPadding(m22dp(displayMetrics, 12.0f), m22dp(displayMetrics, 8.0f), m22dp(displayMetrics, 12.0f), m22dp(displayMetrics, 8.0f));
        textView.setBackground(makeRoundedCard(displayMetrics, 352321535, 587202559, 12.0f));
        linearLayout.addView(textView, lpTop(displayMetrics, 14, -1, -2));
    }

    private static TextView makePrimaryButton(Context context, DisplayMetrics displayMetrics, String str, int i) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(2, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setGravity(17);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setBackground(makeRoundedCard(displayMetrics, i, 949208573, 16.0f));
        return textView;
    }

    private static TextView makeGhostButton(Context context, DisplayMetrics displayMetrics, String str) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(-1710101);
        textView.setTextSize(2, 14.0f);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setGravity(17);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setBackground(makeRoundedCard(displayMetrics, 352321535, 654311423, 16.0f));
        return textView;
    }

    private static GradientDrawable makeRoundedCard(DisplayMetrics displayMetrics, int i, int i2, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(dpF(displayMetrics, f));
        gradientDrawable.setStroke(Math.max(1, m22dp(displayMetrics, 1.0f)), i2);
        return gradientDrawable;
    }

    private static LinearLayout.LayoutParams lpTop(DisplayMetrics displayMetrics, int i, int i2, int i3) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i3);
        layoutParams.topMargin = m22dp(displayMetrics, i);
        return layoutParams;
    }

    private static ViewGroup getDecor(Activity activity) {
        if (activity == null || activity.getWindow() == null) {
            return null;
        }
        View decorView = activity.getWindow().getDecorView();
        if (decorView instanceof ViewGroup) {
            return (ViewGroup) decorView;
        }
        return null;
    }

    private static void cancelTimer() {
        if (activeTimer != null) {
            activeTimer.cancel();
            activeTimer = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void copyToClipboard(Context context, String str) {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("Tsuki", str));
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatDuration(long j) {
        long jMax = Math.max(0L, j / 1000);
        long j2 = jMax / 86400;
        long j3 = (jMax % 86400) / 3600;
        long j4 = (jMax % 3600) / 60;
        long j5 = jMax % 60;
        if (j2 > 0) {
            return String.format(Locale.US, "%dd %02dh %02dm %02ds", Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5));
        }
        if (j3 > 0) {
            return String.format(Locale.US, "%02dh %02dm %02ds", Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5));
        }
        return String.format(Locale.US, "%02d:%02d", Long.valueOf(j4), Long.valueOf(j5));
    }

    /* JADX INFO: renamed from: dp */
    private static int m22dp(DisplayMetrics displayMetrics, float f) {
        return Math.round(dpF(displayMetrics, f));
    }

    private static float dpF(DisplayMetrics displayMetrics, float f) {
        return TypedValue.applyDimension(1, f, displayMetrics);
    }
}
