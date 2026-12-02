package p158S3;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p149R3.AbstractC3753a;

/* renamed from: S3.h */
/* loaded from: classes3.dex */
public final class C4049h extends AbstractC4044c {

    /* renamed from: d */
    public final Pattern f14827d;

    public C4049h() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f14827d = Pattern.compile("\\A\\d+");
    }

    @Override // p158S3.AbstractC4044c
    /* renamed from: a */
    public final boolean mo7212a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // p158S3.AbstractC4044c
    /* renamed from: b */
    public final boolean mo7213b() {
        int i8;
        PackageInfo packageInfo;
        boolean mo7213b = super.mo7213b();
        if (!mo7213b || (i8 = Build.VERSION.SDK_INT) >= 29) {
            return mo7213b;
        }
        boolean z8 = AbstractC3753a.f13566a;
        if (i8 >= 26) {
            packageInfo = WebView.getCurrentWebViewPackage();
        } else {
            try {
                packageInfo = AbstractC3753a.m6975b();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                packageInfo = null;
            }
        }
        if (packageInfo == null) {
            return false;
        }
        Matcher matcher = this.f14827d.matcher(packageInfo.versionName);
        return matcher.find() && Integer.parseInt(packageInfo.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
