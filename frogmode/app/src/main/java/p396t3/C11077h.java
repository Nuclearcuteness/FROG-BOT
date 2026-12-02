package p396t3;

import android.os.Bundle;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: t3.h */
/* loaded from: classes3.dex */
public final class C11077h {

    /* renamed from: g */
    public static final String f47080g;

    /* renamed from: h */
    public static final String f47081h;

    /* renamed from: i */
    public static final String f47082i;

    /* renamed from: j */
    public static final String f47083j;

    /* renamed from: k */
    public static final String f47084k;

    /* renamed from: l */
    public static final String f47085l;

    /* renamed from: a */
    public final int f47086a;

    /* renamed from: b */
    public final int f47087b;

    /* renamed from: c */
    public final String f47088c;

    /* renamed from: d */
    public final int f47089d;

    /* renamed from: e */
    public final Bundle f47090e;

    /* renamed from: f */
    public final int f47091f;

    static {
        String str = AbstractC5617G.f22445a;
        f47080g = Integer.toString(0, 36);
        f47081h = Integer.toString(1, 36);
        f47082i = Integer.toString(2, 36);
        f47083j = Integer.toString(3, 36);
        f47084k = Integer.toString(4, 36);
        f47085l = Integer.toString(5, 36);
    }

    public C11077h(String str, int i8, Bundle bundle) {
        this(1008001300, 7, str, i8, new Bundle(bundle), 0);
    }

    /* renamed from: a */
    public static C11077h m18221a(Bundle bundle) {
        int i8 = bundle.getInt(f47080g, 0);
        int i9 = bundle.getInt(f47084k, 0);
        String string = bundle.getString(f47081h);
        string.getClass();
        String str = f47082i;
        AbstractC3489c.m6489z(bundle.containsKey(str));
        int i10 = bundle.getInt(str);
        Bundle bundle2 = bundle.getBundle(f47083j);
        int i11 = bundle.getInt(f47085l, 0);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C11077h(i8, i9, string, i10, bundle2, i11);
    }

    /* renamed from: b */
    public final Bundle m18222b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f47080g, this.f47086a);
        bundle.putString(f47081h, this.f47088c);
        bundle.putInt(f47082i, this.f47089d);
        bundle.putBundle(f47083j, this.f47090e);
        bundle.putInt(f47084k, this.f47087b);
        bundle.putInt(f47085l, this.f47091f);
        return bundle;
    }

    public C11077h(int i8, int i9, String str, int i10, Bundle bundle, int i11) {
        this.f47086a = i8;
        this.f47087b = i9;
        this.f47088c = str;
        this.f47089d = i10;
        this.f47090e = bundle;
        this.f47091f = i11;
    }
}
