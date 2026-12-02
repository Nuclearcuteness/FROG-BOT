package p403u3;

import android.content.ContentResolver;
import android.content.Context;

/* renamed from: u3.T */
/* loaded from: classes3.dex */
public final class C11273T {

    /* renamed from: c */
    public static final boolean f47928c = C11277X.f47935b;

    /* renamed from: a */
    public Context f47929a;

    /* renamed from: b */
    public ContentResolver f47930b;

    /* renamed from: a */
    public final boolean m18522a(C11276W c11276w, String str) {
        int i8 = c11276w.f47933b;
        Context context = this.f47929a;
        return i8 < 0 ? context.getPackageManager().checkPermission(str, c11276w.f47932a) == 0 : context.checkPermission(str, i8, c11276w.f47934c) == 0;
    }
}
