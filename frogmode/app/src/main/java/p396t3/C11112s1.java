package p396t3;

import android.os.Bundle;
import android.text.TextUtils;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: t3.s1 */
/* loaded from: classes3.dex */
public final class C11112s1 {

    /* renamed from: d */
    public static final C8354n0 f47297d = AbstractC8318Q.m13924t(40010);

    /* renamed from: e */
    public static final C8354n0 f47298e;

    /* renamed from: f */
    public static final String f47299f;

    /* renamed from: g */
    public static final String f47300g;

    /* renamed from: h */
    public static final String f47301h;

    /* renamed from: a */
    public final int f47302a;

    /* renamed from: b */
    public final String f47303b;

    /* renamed from: c */
    public final Bundle f47304c;

    static {
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        AbstractC8367u.m13977e(objArr);
        f47298e = AbstractC8318Q.m13920n(7, objArr);
        String str = AbstractC5617G.f22445a;
        f47299f = Integer.toString(0, 36);
        f47300g = Integer.toString(1, 36);
        f47301h = Integer.toString(2, 36);
    }

    public C11112s1(int i8) {
        AbstractC3489c.m6488y("commandCode shouldn't be COMMAND_CODE_CUSTOM", i8 != 0);
        this.f47302a = i8;
        this.f47303b = "";
        this.f47304c = Bundle.EMPTY;
    }

    /* renamed from: a */
    public static C11112s1 m18367a(Bundle bundle) {
        int i8 = bundle.getInt(f47299f, 0);
        if (i8 != 0) {
            return new C11112s1(i8);
        }
        String string = bundle.getString(f47300g);
        string.getClass();
        Bundle bundle2 = bundle.getBundle(f47301h);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C11112s1(string, bundle2);
    }

    /* renamed from: b */
    public final Bundle m18368b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f47299f, this.f47302a);
        bundle.putString(f47300g, this.f47303b);
        bundle.putBundle(f47301h, this.f47304c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11112s1)) {
            return false;
        }
        C11112s1 c11112s1 = (C11112s1) obj;
        return this.f47302a == c11112s1.f47302a && TextUtils.equals(this.f47303b, c11112s1.f47303b);
    }

    public final int hashCode() {
        return Objects.hash(this.f47303b, Integer.valueOf(this.f47302a));
    }

    public C11112s1(String str, Bundle bundle) {
        this.f47302a = 0;
        str.getClass();
        this.f47303b = str;
        bundle.getClass();
        this.f47304c = new Bundle(bundle);
    }
}
