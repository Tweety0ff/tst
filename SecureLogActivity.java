package com.defract;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.format.Formatter;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.text.DateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public final class SecureLogActivity extends Activity {
    private static final int ACCENT = -5850881;
    private static final int BACKGROUND = -15986664;
    private static final int EXPORT = 4701;
    private static final int EXPORT_ATTESTATION = 4702;
    private static final int GREEN = -8331600;
    private static final int INK = -854532;
    private static final String[] LANGUAGES = {HttpUrl.FRAGMENT_ENCODE_SET, "en", "de", "es", "fr", "pt", "ar", "zh"};
    private static final int MATCH = -1;
    private static final int MUTED = -5655352;
    private static final int PAGE_SIZE = 10;
    private static final int SURFACE = -15262165;
    private static final int WRAP = -2;
    private boolean collectingAttestation;
    private LinearLayout content;
    private boolean logsSelected;
    private OverlayTouches overlayTouches;
    private int page;
    private byte[] pendingAttestation;
    private File pendingExport;
    private SecureLogText texts;

    void observeDialogTouches(OverlayTouches overlayTouches) {
        this.overlayTouches = overlayTouches;
    }

    private AlertDialog showDialog(AlertDialog.Builder builder) {
        AlertDialog alertDialogShow = builder.show();
        OverlayTouches overlayTouches = this.overlayTouches;
        if (overlayTouches != null) {
            overlayTouches.attach(alertDialogShow.getWindow());
        }
        return alertDialogShow;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        String string = context.getSharedPreferences("secure_log_ui", 0).getString("language", HttpUrl.FRAGMENT_ENCODE_SET);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        if (!string.isEmpty()) {
            Locale localeForLanguageTag = Locale.forLanguageTag(string);
            configuration.setLocale(localeForLanguageTag);
            configuration.setLayoutDirection(localeForLanguageTag);
        }
        super.attachBaseContext(context.createConfigurationContext(configuration));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        setTheme(R.style.Theme.Material.NoActionBar);
        super.onCreate(bundle);
        this.texts = new SecureLogText(this);
        ShieldRuntime.load("talefract", this);
        if (bundle != null) {
            this.logsSelected = bundle.getBoolean("logs");
            this.page = bundle.getInt("page");
            String string = bundle.getString("export");
            if (string != null && new File(string).getName().equals(string)) {
                this.pendingExport = new File(SecureLog.directory(this), string);
            }
            byte[] byteArray = bundle.getByteArray("attestation");
            if (byteArray != null && byteArray.length <= 48000) {
                this.pendingAttestation = byteArray;
            }
        }
        getWindow().setStatusBarColor(BACKGROUND);
        getWindow().setNavigationBarColor(BACKGROUND);
        getWindow().getDecorView().setSystemUiVisibility(0);
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(BACKGROUND);
        scrollView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.defract.SecureLogActivity.24
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return SecureLogActivity.lambda$onCreate$0(view, windowInsets);
            }
        });
        FrameLayout frameLayout = new FrameLayout(this);
        LinearLayout linearLayout = new LinearLayout(this) { // from class: com.defract.SecureLogActivity.1
            @Override // android.widget.LinearLayout, android.view.View
            protected void onMeasure(int i, int i2) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), SecureLogActivity.this.m2985dp(680)), 1073741824), i2);
            }
        };
        this.content = linearLayout;
        linearLayout.setOrientation(1);
        this.content.setPadding(m2985dp(20), m2985dp(20), m2985dp(20), m2985dp(24));
        frameLayout.addView(this.content, new FrameLayout.LayoutParams(-1, -2, 49));
        scrollView.addView(frameLayout);
        setContentView(scrollView);
    }

    static /* synthetic */ WindowInsets lambda$onCreate$0(View view, WindowInsets windowInsets) {
        view.setPadding(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        return windowInsets;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        render();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("logs", this.logsSelected);
        bundle.putInt("page", this.page);
        File file = this.pendingExport;
        if (file != null) {
            bundle.putString("export", file.getName());
        }
        byte[] bArr = this.pendingAttestation;
        if (bArr != null) {
            bundle.putByteArray("attestation", bArr);
        }
        super.onSaveInstanceState(bundle);
    }

    private void render() {
        boolean zEnabled = SecureLog.enabled(SecureLog.directory(this).getAbsolutePath());
        File[] fileArrRuns = SecureLog.runs(this);
        boolean z = zEnabled || fileArrRuns.length > 0;
        if (!z) {
            this.logsSelected = false;
        }
        this.content.removeAllViews();
        header();
        TextView textViewLabel = label(text("sl_title", new Object[0]), 32, INK, true);
        textViewLabel.setPadding(0, m2985dp(26), 0, m2985dp(6));
        this.content.addView(textViewLabel);
        paragraph(this.content, text("sl_intro", new Object[0]), 15);
        LinearLayout linearLayoutCard = card(this.content);
        linearLayoutCard.addView(label(text(zEnabled ? "sl_on" : "sl_off", new Object[0]), 17, zEnabled ? GREEN : MUTED, true));
        paragraph(linearLayoutCard, text(zEnabled ? "sl_on_detail" : "sl_off_detail", new Object[0]), 14);
        if (z) {
            tabs();
        }
        if (this.logsSelected) {
            logs(fileArrRuns);
        } else {
            setup(zEnabled);
            if (KeyAttestation.supported()) {
                LinearLayout linearLayoutCard2 = card(this.content);
                linearLayoutCard2.addView(label(text("sl_attestation", new Object[0]), 18, INK, true));
                paragraph(linearLayoutCard2, text("sl_attestation_detail", new Object[0]), 14);
                action(linearLayoutCard2, "sl_attestation_export", new View.OnClickListener() { // from class: com.defract.SecureLogActivity.12
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SecureLogActivity.this.m15367lambda$render$1$comdefractSecureLogActivity(view);
                    }
                }, false);
            }
        }
        contact();
        TextView textViewLabel2 = label(text("sl_private", new Object[0]), 12, MUTED, false);
        textViewLabel2.setGravity(17);
        textViewLabel2.setPadding(m2985dp(8), m2985dp(12), m2985dp(8), 0);
        this.content.addView(textViewLabel2);
    }

    /* JADX INFO: renamed from: lambda$render$1$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15367lambda$render$1$comdefractSecureLogActivity(View view) {
        attest();
    }

    private void header() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setGravity(16);
        ImageView imageView = new ImageView(this);
        try {
            InputStream inputStreamOpen = getAssets().open("defract/secure_log/mark.png");
            try {
                imageView.setImageBitmap(BitmapFactory.decodeStream(inputStreamOpen));
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                imageView.setImageTintList(ColorStateList.valueOf(INK));
                imageView.setContentDescription("Defract");
                linearLayout.addView(imageView, new LinearLayout.LayoutParams(m2985dp(36), m2985dp(36)));
                TextView textViewLabel = label("DEFRACT", 12, INK, true);
                textViewLabel.setLetterSpacing(0.16f);
                textViewLabel.setPaddingRelative(m2985dp(10), 0, m2985dp(8), 0);
                linearLayout.addView(textViewLabel, new LinearLayout.LayoutParams(0, -2, 1.0f));
                Button button = button(text("sl_translate", new Object[0]), new View.OnClickListener() { // from class: com.defract.SecureLogActivity.26
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SecureLogActivity.this.m15358lambda$header$2$comdefractSecureLogActivity(view);
                    }
                }, false);
                button.setContentDescription("Secure Log language");
                linearLayout.addView(button, new LinearLayout.LayoutParams(-2, -2));
                this.content.addView(linearLayout);
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            throw new IllegalStateException("Secure Log logo is unavailable", e);
        }
    }

    /* JADX INFO: renamed from: lambda$header$2$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15358lambda$header$2$comdefractSecureLogActivity(View view) {
        languages();
    }

    private void tabs() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setPadding(0, m2985dp(2), 0, m2985dp(14));
        Button button = button(text("sl_setup", new Object[0]), new View.OnClickListener() { // from class: com.defract.SecureLogActivity.21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SecureLogActivity.this.m15374lambda$tabs$3$comdefractSecureLogActivity(view);
            }
        }, !this.logsSelected);
        Button button2 = button(text("sl_logs", new Object[0]), new View.OnClickListener() { // from class: com.defract.SecureLogActivity.22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SecureLogActivity.this.m15375lambda$tabs$4$comdefractSecureLogActivity(view);
            }
        }, this.logsSelected);
        button.setSelected(!this.logsSelected);
        button2.setSelected(this.logsSelected);
        linearLayout.addView(button, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(m2985dp(8));
        linearLayout.addView(button2, layoutParams);
        this.content.addView(linearLayout);
    }

    /* JADX INFO: renamed from: lambda$tabs$3$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15374lambda$tabs$3$comdefractSecureLogActivity(View view) {
        select(false);
    }

    /* JADX INFO: renamed from: lambda$tabs$4$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15375lambda$tabs$4$comdefractSecureLogActivity(View view) {
        select(true);
    }

    private void select(boolean z) {
        this.logsSelected = z;
        render();
    }

    /* JADX INFO: renamed from: lambda$setup$5$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15371lambda$setup$5$comdefractSecureLogActivity(View view) {
        select(true);
    }

    private void setup(boolean z) {
        LinearLayout linearLayout = this.content;
        if (z) {
            LinearLayout linearLayoutCard = card(linearLayout);
            linearLayoutCard.addView(label(text("sl_activated", new Object[0]), 18, INK, true));
            paragraph(linearLayoutCard, text("sl_on_detail", new Object[0]), 14);
            action(linearLayoutCard, "sl_logs", new View.OnClickListener() { // from class: com.defract.SecureLogActivity.6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecureLogActivity.this.m15371lambda$setup$5$comdefractSecureLogActivity(view);
                }
            }, true);
            return;
        }
        LinearLayout linearLayoutCard2 = card(linearLayout);
        linearLayoutCard2.addView(label(text("sl_request_title", new Object[0]), 18, INK, true));
        paragraph(linearLayoutCard2, text("sl_request_detail", new Object[0]), 14);
        action(linearLayoutCard2, "sl_request", new View.OnClickListener() { // from class: com.defract.SecureLogActivity.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SecureLogActivity.this.m15372lambda$setup$6$comdefractSecureLogActivity(view);
            }
        }, true);
        LinearLayout linearLayoutCard3 = card(this.content);
        linearLayoutCard3.addView(label(text("sl_activate_title", new Object[0]), 18, INK, true));
        paragraph(linearLayoutCard3, text("sl_activate_detail", new Object[0]), 14);
        action(linearLayoutCard3, "sl_enter", new View.OnClickListener() { // from class: com.defract.SecureLogActivity.8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SecureLogActivity.this.m15373lambda$setup$7$comdefractSecureLogActivity(view);
            }
        }, false);
    }

    /* JADX INFO: renamed from: lambda$setup$6$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15372lambda$setup$6$comdefractSecureLogActivity(View view) {
        request();
    }

    /* JADX INFO: renamed from: lambda$setup$7$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15373lambda$setup$7$comdefractSecureLogActivity(View view) {
        activate();
    }

    private void logs(File[] fileArr) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setGravity(16);
        linearLayout.addView(label(text("sl_saved", new Object[0]), 20, INK, true), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(button(text("sl_refresh", new Object[0]), new View.OnClickListener() { // from class: com.defract.SecureLogActivity.13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SecureLogActivity.this.m15363lambda$logs$8$comdefractSecureLogActivity(view);
            }
        }, false));
        this.content.addView(linearLayout);
        paragraph(this.content, this.texts.count(fileArr.length), 13);
        paragraph(this.content, text("sl_logs_detail", new Object[0]), 14);
        if (fileArr.length == 0) {
            LinearLayout linearLayoutCard = card(this.content);
            linearLayoutCard.addView(label(text("sl_empty_title", new Object[0]), 18, INK, true));
            paragraph(linearLayoutCard, text("sl_empty_detail", new Object[0]), 14);
        }
        int iMax = Math.max(0, Math.min(this.page, Math.max(0, (fileArr.length - 1) / 10)));
        this.page = iMax;
        int iMin = Math.min(fileArr.length, (iMax + 1) * 10);
        for (int i = this.page * 10; i < iMin; i++) {
            final File file = fileArr[i];
            LinearLayout linearLayoutCard2 = card(this.content);
            linearLayoutCard2.addView(label(runTitle(file), 18, INK, true));
            paragraph(linearLayoutCard2, runDate(file), 14);
            paragraph(linearLayoutCard2, text("sl_size", Formatter.formatFileSize(this, file.length())) + "  ·  " + text("sl_encrypted", new Object[0]), 12);
            action(linearLayoutCard2, "sl_run_detail", new View.OnClickListener() { // from class: com.defract.SecureLogActivity.14
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecureLogActivity.this.m15364lambda$logs$9$comdefractSecureLogActivity(file, view);
                }
            }, false);
            action(linearLayoutCard2, "sl_export", new View.OnClickListener() { // from class: com.defract.SecureLogActivity.15
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecureLogActivity.this.m15360lambda$logs$10$comdefractSecureLogActivity(file, view);
                }
            }, true);
        }
        if (this.page > 0) {
            action(this.content, "sl_newer", new View.OnClickListener() { // from class: com.defract.SecureLogActivity.16
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecureLogActivity.this.m15361lambda$logs$11$comdefractSecureLogActivity(view);
                }
            }, false);
        }
        if (iMin < fileArr.length) {
            action(this.content, "sl_older", new View.OnClickListener() { // from class: com.defract.SecureLogActivity.17
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecureLogActivity.this.m15362lambda$logs$12$comdefractSecureLogActivity(view);
                }
            }, false);
        }
    }

    /* JADX INFO: renamed from: lambda$logs$8$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15363lambda$logs$8$comdefractSecureLogActivity(View view) {
        render();
    }

    /* JADX INFO: renamed from: lambda$logs$9$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15364lambda$logs$9$comdefractSecureLogActivity(File file, View view) {
        details(file);
    }

    /* JADX INFO: renamed from: lambda$logs$10$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15360lambda$logs$10$comdefractSecureLogActivity(File file, View view) {
        export(file);
    }

    /* JADX INFO: renamed from: lambda$logs$11$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15361lambda$logs$11$comdefractSecureLogActivity(View view) {
        this.page--;
        render();
    }

    /* JADX INFO: renamed from: lambda$logs$12$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15362lambda$logs$12$comdefractSecureLogActivity(View view) {
        this.page++;
        render();
    }

    private String runTitle(File file) {
        return text("sl_run", new BigInteger(file.getName().substring(21, 41)).toString());
    }

    private String runDate(File file) {
        return DateFormat.getDateTimeInstance(2, 3, getResources().getConfiguration().locale).format(new Date(new BigInteger(file.getName().substring(0, 20)).divide(BigInteger.valueOf(1000L)).longValue()));
    }

    private void details(final File file) {
        showDialog(new AlertDialog.Builder(this).setTitle(runTitle(file)).setMessage(text("sl_saved_at", runDate(file)) + "\n\n" + text("sl_size", Formatter.formatFileSize(this, file.length())) + "\n\n" + text("sl_file", file.getName()) + "\n\n" + text("sl_export_note", new Object[0])).setPositiveButton(text("sl_export", new Object[0]), new DialogInterface.OnClickListener() { // from class: com.defract.SecureLogActivity.25
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SecureLogActivity.this.m15357lambda$details$13$comdefractSecureLogActivity(file, dialogInterface, i);
            }
        }).setNegativeButton(text("sl_close", new Object[0]), (DialogInterface.OnClickListener) null)).getButton(-1).setFilterTouchesWhenObscured(true);
    }

    /* JADX INFO: renamed from: lambda$details$13$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15357lambda$details$13$comdefractSecureLogActivity(File file, DialogInterface dialogInterface, int i) {
        export(file);
    }

    private void request() {
        final String strCreateRequest = SecureLog.createRequest(this);
        if (strCreateRequest == null) {
            m15369lambda$saveAttestation$20$comdefractSecureLogActivity("sl_request_failed");
        } else {
            render();
            showDialog(new AlertDialog.Builder(this).setTitle(text("sl_request_dialog", new Object[0])).setMessage(strCreateRequest).setPositiveButton(text("sl_copy", new Object[0]), new DialogInterface.OnClickListener() { // from class: com.defract.SecureLogActivity.9
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    SecureLogActivity.this.m15368lambda$request$14$comdefractSecureLogActivity(strCreateRequest, dialogInterface, i);
                }
            }).setNegativeButton(text("sl_close", new Object[0]), (DialogInterface.OnClickListener) null));
        }
    }

    /* JADX INFO: renamed from: lambda$request$14$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15368lambda$request$14$comdefractSecureLogActivity(String str, DialogInterface dialogInterface, int i) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Secure Log request", str));
        m15369lambda$saveAttestation$20$comdefractSecureLogActivity("sl_copied");
    }

    private void activate() {
        final EditText editText = new EditText(this);
        editText.setHint(text("sl_code_hint", new Object[0]));
        editText.setInputType(655361);
        editText.setMaxLines(5);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(NotificationCompat.FLAG_GROUP_SUMMARY)});
        editText.setTextSize(14.0f);
        editText.setPadding(m2985dp(24), m2985dp(16), m2985dp(24), m2985dp(16));
        showDialog(new AlertDialog.Builder(this).setTitle(text("sl_enter", new Object[0])).setView(editText).setPositiveButton(text("sl_activate", new Object[0]), new DialogInterface.OnClickListener() { // from class: com.defract.SecureLogActivity.10
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SecureLogActivity.this.m15351lambda$activate$15$comdefractSecureLogActivity(editText, dialogInterface, i);
            }
        }).setNegativeButton(text("sl_cancel", new Object[0]), (DialogInterface.OnClickListener) null)).getButton(-1).setFilterTouchesWhenObscured(true);
    }

    /* JADX INFO: renamed from: lambda$activate$15$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15351lambda$activate$15$comdefractSecureLogActivity(EditText editText, DialogInterface dialogInterface, int i) {
        if (!SecureLog.activateCode(this, editText.getText().toString())) {
            m15369lambda$saveAttestation$20$comdefractSecureLogActivity("sl_invalid");
            return;
        }
        this.logsSelected = true;
        render();
        showDialog(new AlertDialog.Builder(this).setTitle(text("sl_activated", new Object[0])).setMessage(text("sl_next_run", new Object[0])).setPositiveButton(text("sl_done", new Object[0]), (DialogInterface.OnClickListener) null));
    }

    private void export(File file) {
        this.pendingExport = file;
        try {
            startActivityForResult(new Intent("android.intent.action.CREATE_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("application/octet-stream").putExtra("android.intent.extra.TITLE", file.getName()), EXPORT);
        } catch (ActivityNotFoundException unused) {
            this.pendingExport = null;
            m15369lambda$saveAttestation$20$comdefractSecureLogActivity("sl_export_failed");
        }
    }

    private void attest() {
        if (this.collectingAttestation || this.pendingAttestation != null) {
            return;
        }
        final EditText editText = new EditText(this);
        editText.setSingleLine(true);
        editText.setInputType(524289);
        editText.setHint(text("sl_attestation_challenge", new Object[0]));
        final AlertDialog alertDialogShowDialog = showDialog(new AlertDialog.Builder(this).setTitle(text("sl_attestation", new Object[0])).setView(editText).setPositiveButton(text("sl_attestation_export", new Object[0]), (DialogInterface.OnClickListener) null).setNegativeButton(text("sl_cancel", new Object[0]), (DialogInterface.OnClickListener) null));
        alertDialogShowDialog.getButton(-1).setFilterTouchesWhenObscured(true);
        alertDialogShowDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.defract.SecureLogActivity.18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SecureLogActivity.this.m15355lambda$attest$19$comdefractSecureLogActivity(editText, alertDialogShowDialog, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$attest$19$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15355lambda$attest$19$comdefractSecureLogActivity(EditText editText, AlertDialog alertDialog, View view) {
        try {
            final byte[] bArrChallenge = KeyAttestation.challenge(editText.getText().toString().trim());
            this.collectingAttestation = true;
            alertDialog.dismiss();
            new Thread(new Runnable() { // from class: com.defract.SecureLogActivity.11
                @Override // java.lang.Runnable
                public final void run() {
                    SecureLogActivity.this.m15354lambda$attest$18$comdefractSecureLogActivity(bArrChallenge);
                }
            }, "defract-key-attestation").start();
        } catch (IllegalArgumentException unused) {
            editText.setError(text("sl_attestation_challenge", new Object[0]));
        }
    }

    /* JADX INFO: renamed from: lambda$attest$18$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15354lambda$attest$18$comdefractSecureLogActivity(byte[] bArr) {
        try {
            final byte[] bArrCollect = KeyAttestation.collect(bArr);
            runOnUiThread(new Runnable() { // from class: com.defract.SecureLogActivity.3
                @Override // java.lang.Runnable
                public final void run() {
                    SecureLogActivity.this.m15352lambda$attest$16$comdefractSecureLogActivity(bArrCollect);
                }
            });
        } catch (IOException | RuntimeException | GeneralSecurityException unused) {
            runOnUiThread(new Runnable() { // from class: com.defract.SecureLogActivity.4
                @Override // java.lang.Runnable
                public final void run() {
                    SecureLogActivity.this.m15353lambda$attest$17$comdefractSecureLogActivity();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$attest$17$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15353lambda$attest$17$comdefractSecureLogActivity() {
        this.collectingAttestation = false;
        if (isFinishing() || isDestroyed()) {
            return;
        }
        m15369lambda$saveAttestation$20$comdefractSecureLogActivity("sl_attestation_unavailable");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: exportAttestation, reason: merged with bridge method [inline-methods] */
    public void m15352lambda$attest$16$comdefractSecureLogActivity(byte[] bArr) {
        this.collectingAttestation = false;
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.pendingAttestation = bArr;
        try {
            startActivityForResult(new Intent("android.intent.action.CREATE_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("application/x-pem-file").putExtra("android.intent.extra.TITLE", "defract-key-attestation.pem"), EXPORT_ATTESTATION);
        } catch (ActivityNotFoundException | SecurityException unused) {
            this.pendingAttestation = null;
            m15369lambda$saveAttestation$20$comdefractSecureLogActivity("sl_export_failed");
        }
    }

    private void saveAttestation(final Uri uri, final byte[] bArr) {
        new Thread(new Runnable() { // from class: com.defract.SecureLogActivity.20
            @Override // java.lang.Runnable
            public final void run() {
                SecureLogActivity.this.m15370lambda$saveAttestation$21$comdefractSecureLogActivity(uri, bArr);
            }
        }, "defract-attestation-export").start();
    }

    /* JADX INFO: renamed from: lambda$saveAttestation$21$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15370lambda$saveAttestation$21$comdefractSecureLogActivity(Uri uri, byte[] bArr) {
        final String str;
        try {
            OutputStream outputStreamOpenOutputStream = getContentResolver().openOutputStream(uri, "wt");
            try {
                if (outputStreamOpenOutputStream == null) {
                    throw new IOException("Document provider is unavailable");
                }
                outputStreamOpenOutputStream.write(bArr);
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.close();
                }
                str = "sl_exported";
                runOnUiThread(new Runnable() { // from class: com.defract.SecureLogActivity.0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SecureLogActivity.this.m15369lambda$saveAttestation$20$comdefractSecureLogActivity(str);
                    }
                });
            } catch (Throwable th) {
                if (outputStreamOpenOutputStream != null) {
                    try {
                        outputStreamOpenOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException | SecurityException unused) {
            str = "sl_export_failed";
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == EXPORT_ATTESTATION) {
            byte[] bArr = this.pendingAttestation;
            this.pendingAttestation = null;
            if (i2 != -1 || intent == null || intent.getData() == null || bArr == null) {
                return;
            }
            saveAttestation(intent.getData(), bArr);
            return;
        }
        if (i != EXPORT) {
            return;
        }
        final File file = this.pendingExport;
        this.pendingExport = null;
        if (i2 != -1 || intent == null || intent.getData() == null || file == null) {
            return;
        }
        final Uri data = intent.getData();
        new Thread(new Runnable() { // from class: com.defract.SecureLogActivity.2
            @Override // java.lang.Runnable
            public final void run() {
                SecureLogActivity.this.m15366lambda$onActivityResult$23$comdefractSecureLogActivity(file, data);
            }
        }, "secure-log-export").start();
    }

    /* JADX INFO: renamed from: lambda$onActivityResult$23$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15366lambda$onActivityResult$23$comdefractSecureLogActivity(File file, Uri uri) {
        final String str;
        try {
            SecureLog.export(getApplicationContext(), file, uri);
            str = "sl_exported";
        } catch (IOException | SecurityException unused) {
            str = "sl_export_failed";
        }
        runOnUiThread(new Runnable() { // from class: com.defract.SecureLogActivity.23
            @Override // java.lang.Runnable
            public final void run() {
                SecureLogActivity.this.m15365lambda$onActivityResult$22$comdefractSecureLogActivity(str);
            }
        });
    }

    private void contact() {
        LinearLayout linearLayoutCard = card(this.content);
        linearLayoutCard.addView(label(text("sl_help_title", new Object[0]), 17, INK, true));
        paragraph(linearLayoutCard, text("sl_contact", new Object[0]), 14);
        TextView textViewLabel = label("@defractshield", 15, INK, true);
        textViewLabel.setTextIsSelectable(true);
        linearLayoutCard.addView(textViewLabel);
        View viewButton = button("t.me/defractshield", new View.OnClickListener() { // from class: com.defract.SecureLogActivity.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SecureLogActivity.this.m15356lambda$contact$24$comdefractSecureLogActivity(view);
            }
        }, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = m2985dp(12);
        linearLayoutCard.addView(viewButton, layoutParams);
    }

    /* JADX INFO: renamed from: lambda$contact$24$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15356lambda$contact$24$comdefractSecureLogActivity(View view) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/defractshield")));
        } catch (ActivityNotFoundException unused) {
            m15369lambda$saveAttestation$20$comdefractSecureLogActivity("sl_contact_missing");
        }
    }

    private void languages() {
        showDialog(new AlertDialog.Builder(this).setTitle(text("sl_language", new Object[0])).setSingleChoiceItems(new String[]{text("sl_system", new Object[0]), "English", "Deutsch", "Español", "Français", "Português", "العربية", "简体中文"}, Arrays.asList(LANGUAGES).indexOf(getSharedPreferences("secure_log_ui", 0).getString("language", HttpUrl.FRAGMENT_ENCODE_SET)), new DialogInterface.OnClickListener() { // from class: com.defract.SecureLogActivity.19
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SecureLogActivity.this.m15359lambda$languages$25$comdefractSecureLogActivity(dialogInterface, i);
            }
        }).setNegativeButton(text("sl_cancel", new Object[0]), (DialogInterface.OnClickListener) null));
    }

    /* JADX INFO: renamed from: lambda$languages$25$com-defract-SecureLogActivity, reason: not valid java name */
    /* synthetic */ void m15359lambda$languages$25$comdefractSecureLogActivity(DialogInterface dialogInterface, int i) {
        getSharedPreferences("secure_log_ui", 0).edit().putString("language", LANGUAGES[i]).apply();
        dialogInterface.dismiss();
        recreate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: message, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void m15369lambda$saveAttestation$20$comdefractSecureLogActivity(String str) {
        Toast.makeText(this, text(str, new Object[0]), 1).show();
    }

    private String text(String str, Object... objArr) {
        return this.texts.get(str, objArr);
    }

    private LinearLayout column() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    private LinearLayout card(LinearLayout linearLayout) {
        LinearLayout linearLayoutColumn = column();
        linearLayoutColumn.setPadding(m2985dp(18), m2985dp(18), m2985dp(18), m2985dp(18));
        linearLayoutColumn.setBackground(surface(SURFACE, 18));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = m2985dp(12);
        layoutParams.bottomMargin = m2985dp(4);
        linearLayout.addView(linearLayoutColumn, layoutParams);
        return linearLayoutColumn;
    }

    private void paragraph(LinearLayout linearLayout, String str, int i) {
        TextView textViewLabel = label(str, i, MUTED, false);
        textViewLabel.setPadding(0, m2985dp(8), 0, m2985dp(10));
        textViewLabel.setLineSpacing(m2985dp(3), 1.0f);
        linearLayout.addView(textViewLabel);
    }

    private void action(LinearLayout linearLayout, String str, View.OnClickListener onClickListener, boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = m2985dp(8);
        Button button = button(text(str, new Object[0]), onClickListener, z);
        if ("sl_export".equals(str)) {
            button.setFilterTouchesWhenObscured(true);
        }
        linearLayout.addView(button, layoutParams);
    }

    private Button button(String str, View.OnClickListener onClickListener, boolean z) {
        Button button = new Button(this);
        button.setText(str);
        button.setAllCaps(false);
        button.setTextSize(2, 14.0f);
        button.setTypeface(Typeface.create("sans-serif-medium", 0));
        int i = ACCENT;
        button.setTextColor(z ? BACKGROUND : ACCENT);
        button.setStateListAnimator(null);
        button.setElevation(0.0f);
        button.setMinWidth(0);
        button.setMinimumWidth(0);
        button.setMinHeight(m2985dp(48));
        button.setPadding(m2985dp(16), m2985dp(10), m2985dp(16), m2985dp(10));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(587202559);
        if (!z) {
            i = -14537405;
        }
        button.setBackground(new RippleDrawable(colorStateListValueOf, surface(i, 12), null));
        button.setOnClickListener(onClickListener);
        return button;
    }

    private TextView label(String str, int i, int i2, boolean z) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(2, i);
        textView.setTextColor(i2);
        textView.setTypeface(Typeface.create(z ? "sans-serif-medium" : "sans-serif", 0));
        return textView;
    }

    private GradientDrawable surface(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(m2985dp(i2));
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dp */
    public int m2985dp(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }
}
