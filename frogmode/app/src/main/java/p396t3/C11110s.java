package p396t3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import java.util.Arrays;
import p172U1.BinderC4685f;
import p172U1.C4662M;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;

/* renamed from: t3.s */
/* loaded from: classes3.dex */
public final class C11110s {

    /* renamed from: g */
    public static final String f47285g;

    /* renamed from: h */
    public static final String f47286h;

    /* renamed from: i */
    public static final String f47287i;

    /* renamed from: j */
    public static final String f47288j;

    /* renamed from: k */
    public static final String f47289k;

    /* renamed from: l */
    public static final String f47290l;

    /* renamed from: a */
    public final int f47291a;

    /* renamed from: b */
    public final long f47292b;

    /* renamed from: c */
    public final Object f47293c;

    /* renamed from: d */
    public final int f47294d;

    /* renamed from: e */
    public final C11078h0 f47295e;

    /* renamed from: f */
    public final C11118u1 f47296f;

    static {
        String str = AbstractC5617G.f22445a;
        f47285g = Integer.toString(0, 36);
        f47286h = Integer.toString(1, 36);
        f47287i = Integer.toString(2, 36);
        f47288j = Integer.toString(3, 36);
        f47289k = Integer.toString(4, 36);
        f47290l = Integer.toString(5, 36);
    }

    public C11110s(int i8, long j8, C11078h0 c11078h0, C11118u1 c11118u1, Object obj, int i9) {
        this.f47291a = i8;
        this.f47292b = j8;
        this.f47295e = c11078h0;
        this.f47296f = c11118u1;
        this.f47293c = obj;
        this.f47294d = i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C11110s m18366a(Bundle bundle) {
        C11118u1 c11118u1;
        C11118u1 c11118u12;
        int i8;
        int i9 = 0;
        int i10 = bundle.getInt(f47285g, 0);
        long j8 = bundle.getLong(f47286h, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(f47287i);
        Object obj = null;
        C11078h0 m18223a = bundle2 == null ? null : C11078h0.m18223a(bundle2);
        Bundle bundle3 = bundle.getBundle(f47290l);
        if (bundle3 != null) {
            c11118u12 = C11118u1.m18371a(bundle3);
        } else {
            if (i10 == 0) {
                c11118u1 = null;
                i8 = bundle.getInt(f47289k);
                if (i8 != 1) {
                    String str = f47288j;
                    if (i8 == 2) {
                        Bundle bundle4 = bundle.getBundle(str);
                        if (bundle4 != null) {
                            obj = C4662M.m7713b(bundle4);
                        }
                    } else if (i8 == 3) {
                        IBinder binder = bundle.getBinder(str);
                        if (binder != null) {
                            AbstractC8318Q m7767a = BinderC4685f.m7767a(binder);
                            C8316O c8316o = AbstractC8318Q.f35904n;
                            AbstractC8367u.m13979g(4, "initialCapacity");
                            Object[] objArr = new Object[4];
                            int i11 = 0;
                            while (i9 < m7767a.size()) {
                                Bundle bundle5 = (Bundle) m7767a.get(i9);
                                bundle5.getClass();
                                C4662M m7713b = C4662M.m7713b(bundle5);
                                int i12 = i11 + 1;
                                int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
                                if (m13903g > objArr.length) {
                                    objArr = Arrays.copyOf(objArr, m13903g);
                                }
                                objArr[i11] = m7713b;
                                i9++;
                                i11 = i12;
                            }
                            obj = AbstractC8318Q.m13920n(i11, objArr);
                        }
                    } else if (i8 != 4) {
                        throw new IllegalStateException();
                    }
                }
                return new C11110s(i10, j8, m18223a, c11118u1, obj, i8);
            }
            c11118u12 = new C11118u1(i10);
        }
        c11118u1 = c11118u12;
        i8 = bundle.getInt(f47289k);
        if (i8 != 1) {
        }
        return new C11110s(i10, j8, m18223a, c11118u1, obj, i8);
    }
}
