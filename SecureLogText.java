package com.defract;

import android.content.Context;
import android.util.Xml;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class SecureLogText {
    private final Locale locale;
    private final Map<String, String> strings = new HashMap();

    public SecureLogText(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        this.locale = locale;
        read(context, "en");
        if ("en".equals(locale.getLanguage())) {
            return;
        }
        read(context, locale.getLanguage());
    }

    private void read(Context context, String str) {
        try {
            InputStream inputStreamOpen = context.getAssets().open("defract/secure_log/text/" + str + ".xml");
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(inputStreamOpen, "UTF-8");
                String attributeValue = null;
                for (int next = xmlPullParserNewPullParser.next(); next != 1; next = xmlPullParserNewPullParser.next()) {
                    if (next == 3 && "plurals".equals(xmlPullParserNewPullParser.getName())) {
                        attributeValue = null;
                    }
                    if (next == 2) {
                        if ("plurals".equals(xmlPullParserNewPullParser.getName())) {
                            attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "name");
                        } else if ("string".equals(xmlPullParserNewPullParser.getName())) {
                            this.strings.put(xmlPullParserNewPullParser.getAttributeValue(null, "name"), xmlPullParserNewPullParser.nextText());
                        } else if ("item".equals(xmlPullParserNewPullParser.getName()) && attributeValue != null) {
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(null, FirebaseAnalytics.Param.QUANTITY);
                            this.strings.put(attributeValue + ":" + attributeValue2, xmlPullParserNewPullParser.nextText());
                        }
                    }
                }
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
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
        } catch (FileNotFoundException e) {
            if ("en".equals(str)) {
                throw new IllegalStateException("Secure Log UI text is unavailable", e);
            }
        } catch (IOException e2) {
            e = e2;
            throw new IllegalStateException("Secure Log UI text is damaged", e);
        } catch (XmlPullParserException e3) {
            e = e3;
            throw new IllegalStateException("Secure Log UI text is damaged", e);
        }
    }

    public String get(String str, Object... objArr) {
        String str2 = this.strings.get(str);
        if (str2 != null) {
            return objArr.length == 0 ? str2 : String.format(this.locale, str2, objArr);
        }
        throw new IllegalArgumentException("Unknown UI text: " + str);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    public String count(int i) {
        String str = "one";
        String str2 = i == 1 ? "one" : "other";
        String language = this.locale.getLanguage();
        if ("ar".equals(language)) {
            int i2 = i % 100;
            if (i == 0) {
                str = "zero";
            } else if (i == 2) {
                str = "two";
            } else if (i2 >= 3 && i2 <= 10) {
                str = "few";
            } else if (i2 < 11 || i2 > 99) {
                str = str2;
            } else {
                str = "many";
            }
        } else if ("zh".equals(language)) {
            str = "other";
        } else if ((!"fr".equals(language) && !"pt".equals(language)) || i != 0) {
            str = str2;
        }
        String strConcat = "sl_count:".concat(str);
        if (!this.strings.containsKey(strConcat)) {
            strConcat = "sl_count:other";
        }
        return get(strConcat, Integer.valueOf(i));
    }
}
