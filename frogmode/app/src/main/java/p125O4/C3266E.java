package p125O4;

import android.content.Context;
import android.os.Build;
import p195W6.AbstractC5444k;
import p216Z1.C5787b;
import p216Z1.InterfaceC5786a;
import p316k1.AbstractC8970b;

/* renamed from: O4.E */
/* loaded from: classes.dex */
public final class C3266E {

    /* renamed from: a */
    public static final C3266E f11788a = new C3266E();

    /* renamed from: b */
    public static final C3266E f11789b = new C3266E();

    /* renamed from: c */
    public static volatile C5787b f11790c;

    /* renamed from: c */
    public static boolean m5835c(C3266E c3266e) {
        int i8 = Build.VERSION.SDK_INT;
        c3266e.getClass();
        return 23 <= i8 && i8 < 29;
    }

    /* renamed from: a */
    public boolean m5836a(Context context) {
        AbstractC5444k.m9028h(context, "context");
        return !m5835c(this) || AbstractC8970b.m15025j(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /* renamed from: b */
    public InterfaceC5786a m5837b(Context context) {
        C5787b c5787b;
        AbstractC5444k.m9028h(context, "context");
        C5787b c5787b2 = f11790c;
        if (c5787b2 != null) {
            return c5787b2;
        }
        synchronized (this) {
            c5787b = f11790c;
            if (c5787b == null) {
                c5787b = new C5787b(context.getApplicationContext().getApplicationContext(), "exoplayer_internal.db", null, 1);
                f11790c = c5787b;
            }
        }
        return c5787b;
    }
}
