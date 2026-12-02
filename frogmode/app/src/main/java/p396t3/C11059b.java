package p396t3;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import p129P.AbstractC3489c;
import p172U1.C4676a0;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p330l6.C10059a;

/* renamed from: t3.b */
/* loaded from: classes3.dex */
public final class C11059b {

    /* renamed from: j */
    public static final String f47012j;

    /* renamed from: k */
    public static final String f47013k;

    /* renamed from: l */
    public static final String f47014l;

    /* renamed from: m */
    public static final String f47015m;

    /* renamed from: n */
    public static final String f47016n;

    /* renamed from: o */
    public static final String f47017o;

    /* renamed from: p */
    public static final String f47018p;

    /* renamed from: q */
    public static final String f47019q;

    /* renamed from: r */
    public static final String f47020r;

    /* renamed from: a */
    public final C11112s1 f47021a;

    /* renamed from: b */
    public final int f47022b;

    /* renamed from: c */
    public final int f47023c;

    /* renamed from: d */
    public final int f47024d;

    /* renamed from: e */
    public final Uri f47025e;

    /* renamed from: f */
    public final CharSequence f47026f;

    /* renamed from: g */
    public final Bundle f47027g;

    /* renamed from: h */
    public final C10059a f47028h;

    /* renamed from: i */
    public final boolean f47029i;

    static {
        String str = AbstractC5617G.f22445a;
        f47012j = Integer.toString(0, 36);
        f47013k = Integer.toString(1, 36);
        f47014l = Integer.toString(2, 36);
        f47015m = Integer.toString(3, 36);
        f47016n = Integer.toString(4, 36);
        f47017o = Integer.toString(5, 36);
        f47018p = Integer.toString(6, 36);
        f47019q = Integer.toString(7, 36);
        f47020r = Integer.toString(8, 36);
    }

    public C11059b(C11112s1 c11112s1, int i8, int i9, int i10, Uri uri, CharSequence charSequence, Bundle bundle, boolean z8, C10059a c10059a) {
        this.f47021a = c11112s1;
        this.f47022b = i8;
        this.f47023c = i9;
        this.f47024d = i10;
        this.f47025e = uri;
        this.f47026f = charSequence;
        this.f47027g = new Bundle(bundle);
        this.f47029i = z8;
        this.f47028h = c10059a;
    }

    /* renamed from: a */
    public static boolean m18186a(int i8, List list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (((C11059b) list.get(i9)).f47028h.m16019a(0) == i8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (r19.m7755a(r6) != false) goto L16;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8354n0 m18187c(List list, C11115t1 c11115t1, C4676a0 c4676a0) {
        C8315N c8315n = new C8315N(4);
        for (int i8 = 0; i8 < list.size(); i8++) {
            C11059b c11059b = (C11059b) list.get(i8);
            C11112s1 c11112s1 = c11059b.f47021a;
            if (c11112s1 != null) {
                c11115t1.getClass();
                if (c11115t1.f47316a.contains(c11112s1)) {
                    c8315n.m13904a(c11059b);
                }
            }
            int i9 = c11059b.f47022b;
            if (i9 == -1) {
            }
            if (c11059b.f47029i) {
                c11059b = new C11059b(c11059b.f47021a, c11059b.f47022b, c11059b.f47023c, c11059b.f47024d, c11059b.f47025e, c11059b.f47026f, new Bundle(c11059b.f47027g), false, c11059b.f47028h);
            }
            c8315n.m13904a(c11059b);
        }
        return c8315n.m13918i();
    }

    /* renamed from: d */
    public static C11059b m18188d(int i8, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f47012j);
        C11112s1 m18367a = bundle2 == null ? null : C11112s1.m18367a(bundle2);
        int i9 = bundle.getInt(f47013k, -1);
        int i10 = bundle.getInt(f47014l, 0);
        CharSequence charSequence = bundle.getCharSequence(f47015m, "");
        Bundle bundle3 = bundle.getBundle(f47016n);
        boolean z8 = i8 < 3 || bundle.getBoolean(f47017o, true);
        Uri uri = (Uri) bundle.getParcelable(f47018p);
        int i11 = bundle.getInt(f47019q, 0);
        int[] intArray = bundle.getIntArray(f47020r);
        C11056a c11056a = new C11056a(i11, i10);
        if (m18367a != null) {
            AbstractC3489c.m6488y("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", c11056a.f46994c == -1);
            c11056a.f46993b = m18367a;
        }
        if (i9 != -1) {
            c11056a.m18174d(i9);
        }
        if (uri != null && (Objects.equals(uri.getScheme(), "content") || Objects.equals(uri.getScheme(), "android.resource"))) {
            c11056a.m18173c(uri);
        }
        c11056a.f46997f = charSequence;
        if (bundle3 == null) {
            bundle3 = Bundle.EMPTY;
        }
        c11056a.f46998g = new Bundle(bundle3);
        c11056a.f46999h = z8;
        if (intArray == null) {
            intArray = new int[]{6};
        }
        AbstractC3489c.m6489z(intArray.length != 0);
        C10059a c10059a = C10059a.f43170o;
        c11056a.f47000i = intArray.length == 0 ? C10059a.f43170o : new C10059a(Arrays.copyOf(intArray, intArray.length));
        return c11056a.m18171a();
    }

    /* renamed from: e */
    public static C8354n0 m18189e(List list, boolean z8, boolean z9) {
        C11112s1 c11112s1;
        C11112s1 c11112s12;
        int m16019a;
        if (list.isEmpty()) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            return C8354n0.f35980q;
        }
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < list.size(); i10++) {
            C11059b c11059b = (C11059b) list.get(i10);
            if (c11059b.f47029i && (c11112s12 = c11059b.f47021a) != null && c11112s12.f47302a == 0) {
                int i11 = 0;
                while (true) {
                    C10059a c10059a = c11059b.f47028h;
                    if (i11 < c10059a.f43172n && (m16019a = c10059a.m16019a(i11)) != 6) {
                        if (z8 && i8 == -1 && m16019a == 2) {
                            i8 = i10;
                            break;
                        }
                        if (z9 && i9 == -1 && m16019a == 3) {
                            i9 = i10;
                            break;
                        }
                        i11++;
                    }
                }
            }
        }
        C8316O c8316o2 = AbstractC8318Q.f35904n;
        C8315N c8315n = new C8315N(4);
        if (i8 != -1) {
            c8315n.m13904a(((C11059b) list.get(i8)).m18191b(C10059a.m16018b(2)));
        }
        if (i9 != -1) {
            c8315n.m13904a(((C11059b) list.get(i9)).m18191b(C10059a.m16018b(3)));
        }
        for (int i12 = 0; i12 < list.size(); i12++) {
            C11059b c11059b2 = (C11059b) list.get(i12);
            if (c11059b2.f47029i && (c11112s1 = c11059b2.f47021a) != null && c11112s1.f47302a == 0 && i12 != i8 && i12 != i9) {
                C10059a c10059a2 = c11059b2.f47028h;
                c10059a2.getClass();
                int i13 = 0;
                while (true) {
                    if (i13 >= c10059a2.f43172n) {
                        i13 = -1;
                        break;
                    }
                    if (c10059a2.f43171m[i13] == 6) {
                        break;
                    }
                    i13++;
                }
                if (i13 >= 0) {
                    c8315n.m13904a(c11059b2.m18191b(C10059a.m16018b(6)));
                }
            }
        }
        return c8315n.m13918i();
    }

    /* renamed from: f */
    public static C8354n0 m18190f(List list, C4676a0 c4676a0, Bundle bundle) {
        if (list.isEmpty()) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            return C8354n0.f35980q;
        }
        boolean m7798a = c4676a0.f18287a.m7798a(7, 6);
        boolean m7798a2 = c4676a0.f18287a.m7798a(9, 8);
        boolean z8 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z9 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        int i8 = (m7798a || z8) ? -1 : 0;
        int i9 = (m7798a2 || z9) ? -1 : i8 == 0 ? 1 : 0;
        C8316O c8316o2 = AbstractC8318Q.f35904n;
        C8315N c8315n = new C8315N(4);
        for (int i10 = 0; i10 < list.size(); i10++) {
            C11059b c11059b = (C11059b) list.get(i10);
            if (i10 == i8) {
                if (i9 == -1) {
                    c8315n.m13904a(c11059b.m18191b(new C10059a(new int[]{2, 6})));
                } else {
                    c8315n.m13904a(c11059b.m18191b(new C10059a(new int[]{2, 3, 6})));
                }
            } else if (i10 == i9) {
                c8315n.m13904a(c11059b.m18191b(new C10059a(new int[]{3, 6})));
            } else {
                c8315n.m13904a(c11059b.m18191b(C10059a.m16018b(6)));
            }
        }
        return c8315n.m13918i();
    }

    /* renamed from: b */
    public final C11059b m18191b(C10059a c10059a) {
        if (this.f47028h.equals(c10059a)) {
            return this;
        }
        Bundle bundle = new Bundle(this.f47027g);
        return new C11059b(this.f47021a, this.f47022b, this.f47023c, this.f47024d, this.f47025e, this.f47026f, bundle, this.f47029i, c10059a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11059b)) {
            return false;
        }
        C11059b c11059b = (C11059b) obj;
        return Objects.equals(this.f47021a, c11059b.f47021a) && this.f47022b == c11059b.f47022b && this.f47023c == c11059b.f47023c && this.f47024d == c11059b.f47024d && Objects.equals(this.f47025e, c11059b.f47025e) && TextUtils.equals(this.f47026f, c11059b.f47026f) && this.f47029i == c11059b.f47029i && this.f47028h.equals(c11059b.f47028h);
    }

    /* renamed from: g */
    public final Bundle m18192g() {
        Bundle bundle = new Bundle();
        C11112s1 c11112s1 = this.f47021a;
        if (c11112s1 != null) {
            bundle.putBundle(f47012j, c11112s1.m18368b());
        }
        int i8 = this.f47022b;
        if (i8 != -1) {
            bundle.putInt(f47013k, i8);
        }
        int i9 = this.f47023c;
        if (i9 != 0) {
            bundle.putInt(f47019q, i9);
        }
        int i10 = this.f47024d;
        if (i10 != 0) {
            bundle.putInt(f47014l, i10);
        }
        CharSequence charSequence = this.f47026f;
        if (charSequence != "") {
            bundle.putCharSequence(f47015m, charSequence);
        }
        Bundle bundle2 = this.f47027g;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(f47016n, bundle2);
        }
        Uri uri = this.f47025e;
        if (uri != null) {
            bundle.putParcelable(f47018p, uri);
        }
        boolean z8 = this.f47029i;
        if (!z8) {
            bundle.putBoolean(f47017o, z8);
        }
        C10059a c10059a = this.f47028h;
        if (c10059a.f43172n == 1 && c10059a.m16019a(0) == 6) {
            return bundle;
        }
        bundle.putIntArray(f47020r, Arrays.copyOfRange(c10059a.f43171m, 0, c10059a.f43172n));
        return bundle;
    }

    public final int hashCode() {
        return Objects.hash(this.f47021a, Integer.valueOf(this.f47022b), Integer.valueOf(this.f47023c), Integer.valueOf(this.f47024d), this.f47026f, Boolean.valueOf(this.f47029i), this.f47025e, this.f47028h);
    }
}
