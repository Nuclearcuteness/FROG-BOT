package p172U1;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: U1.q0 */
/* loaded from: classes3.dex */
public final class C4708q0 {

    /* renamed from: f */
    public static final String f18447f;

    /* renamed from: g */
    public static final String f18448g;

    /* renamed from: a */
    public final int f18449a;

    /* renamed from: b */
    public final String f18450b;

    /* renamed from: c */
    public final int f18451c;

    /* renamed from: d */
    public final C4711s[] f18452d;

    /* renamed from: e */
    public int f18453e;

    static {
        String str = AbstractC5617G.f22445a;
        f18447f = Integer.toString(0, 36);
        f18448g = Integer.toString(1, 36);
    }

    public C4708q0(String str, C4711s... c4711sArr) {
        AbstractC3489c.m6489z(c4711sArr.length > 0);
        this.f18450b = str;
        this.f18452d = c4711sArr;
        this.f18449a = c4711sArr.length;
        int m7734i = AbstractC4668T.m7734i(c4711sArr[0].f18564n);
        this.f18451c = m7734i == -1 ? AbstractC4668T.m7734i(c4711sArr[0].f18563m) : m7734i;
        String str2 = c4711sArr[0].f18554d;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i8 = c4711sArr[0].f18556f | 16384;
        for (int i9 = 1; i9 < c4711sArr.length; i9++) {
            String str3 = c4711sArr[i9].f18554d;
            if (!str2.equals((str3 == null || str3.equals("und")) ? "" : str3)) {
                m7801c(i9, "languages", c4711sArr[0].f18554d, c4711sArr[i9].f18554d);
                return;
            } else {
                if (i8 != (c4711sArr[i9].f18556f | 16384)) {
                    m7801c(i9, "role flags", Integer.toBinaryString(c4711sArr[0].f18556f), Integer.toBinaryString(c4711sArr[i9].f18556f));
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public static C4708q0 m7800a(Bundle bundle) {
        C8354n0 m9359f;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f18447f);
        if (parcelableArrayList == null) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            m9359f = C8354n0.f35980q;
        } else {
            m9359f = AbstractC5622e.m9359f(new C4693j(9), parcelableArrayList);
        }
        return new C4708q0(bundle.getString(f18448g, ""), (C4711s[]) m9359f.toArray(new C4711s[0]));
    }

    /* renamed from: c */
    public static void m7801c(int i8, String str, String str2, String str3) {
        StringBuilder m519t = AbstractC0203L.m519t("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        m519t.append(str3);
        m519t.append("' (track ");
        m519t.append(i8);
        m519t.append(")");
        AbstractC5622e.m9358e("TrackGroup", "", new IllegalStateException(m519t.toString()));
    }

    /* renamed from: b */
    public final int m7802b(C4711s c4711s) {
        int i8 = 0;
        while (true) {
            C4711s[] c4711sArr = this.f18452d;
            if (i8 >= c4711sArr.length) {
                return -1;
            }
            if (c4711s == c4711sArr[i8]) {
                return i8;
            }
            i8++;
        }
    }

    /* renamed from: d */
    public final Bundle m7803d() {
        Bundle bundle = new Bundle();
        C4711s[] c4711sArr = this.f18452d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(c4711sArr.length);
        for (C4711s c4711s : c4711sArr) {
            c4711s.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putString(C4711s.f18500R, c4711s.f18551a);
            bundle2.putString(C4711s.f18501S, c4711s.f18552b);
            AbstractC8318Q abstractC8318Q = c4711s.f18553c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(abstractC8318Q.size());
            int size = abstractC8318Q.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = abstractC8318Q.get(i8);
                i8++;
                C4725z c4725z = (C4725z) obj;
                c4725z.getClass();
                Bundle bundle3 = new Bundle();
                String str = c4725z.f18713a;
                if (str != null) {
                    bundle3.putString(C4725z.f18711c, str);
                }
                bundle3.putString(C4725z.f18712d, c4725z.f18714b);
                arrayList2.add(bundle3);
            }
            bundle2.putParcelableArrayList(C4711s.f18531w0, arrayList2);
            bundle2.putString(C4711s.f18502T, c4711s.f18554d);
            bundle2.putInt(C4711s.f18503U, c4711s.f18555e);
            bundle2.putInt(C4711s.f18504V, c4711s.f18556f);
            int i9 = C4711s.f18499Q.f18557g;
            int i10 = c4711s.f18557g;
            if (i10 != i9) {
                bundle2.putInt(C4711s.f18532x0, i10);
            }
            bundle2.putInt(C4711s.f18505W, c4711s.f18558h);
            bundle2.putInt(C4711s.f18506X, c4711s.f18559i);
            bundle2.putString(C4711s.f18507Y, c4711s.f18561k);
            bundle2.putString(C4711s.f18508Z, c4711s.f18563m);
            bundle2.putString(C4711s.f18509a0, c4711s.f18564n);
            bundle2.putInt(C4711s.f18510b0, c4711s.f18565o);
            int i11 = 0;
            while (true) {
                List list = c4711s.f18567q;
                if (i11 >= list.size()) {
                    break;
                }
                bundle2.putByteArray(C4711s.f18511c0 + "_" + Integer.toString(i11, 36), (byte[]) list.get(i11));
                i11++;
            }
            bundle2.putParcelable(C4711s.f18512d0, c4711s.f18568r);
            bundle2.putLong(C4711s.f18513e0, c4711s.f18569s);
            bundle2.putInt(C4711s.f18514f0, c4711s.f18571u);
            bundle2.putInt(C4711s.f18515g0, c4711s.f18572v);
            bundle2.putInt(C4711s.f18534z0, c4711s.f18573w);
            bundle2.putInt(C4711s.f18498A0, c4711s.f18574x);
            bundle2.putFloat(C4711s.f18516h0, c4711s.f18575y);
            bundle2.putInt(C4711s.f18517i0, c4711s.f18576z);
            bundle2.putFloat(C4711s.f18518j0, c4711s.f18535A);
            bundle2.putByteArray(C4711s.f18519k0, c4711s.f18536B);
            bundle2.putInt(C4711s.f18520l0, c4711s.f18537C);
            C4689h c4689h = c4711s.f18538D;
            if (c4689h != null) {
                Bundle bundle4 = new Bundle();
                bundle4.putInt(C4689h.f18341j, c4689h.f18347a);
                bundle4.putInt(C4689h.f18342k, c4689h.f18348b);
                bundle4.putInt(C4689h.f18343l, c4689h.f18349c);
                bundle4.putByteArray(C4689h.f18344m, c4689h.f18350d);
                bundle4.putInt(C4689h.f18345n, c4689h.f18351e);
                bundle4.putInt(C4689h.f18346o, c4689h.f18352f);
                bundle2.putBundle(C4711s.f18521m0, bundle4);
            }
            bundle2.putInt(C4711s.f18533y0, c4711s.f18539E);
            bundle2.putInt(C4711s.f18522n0, c4711s.f18540F);
            bundle2.putInt(C4711s.f18523o0, c4711s.f18541G);
            bundle2.putInt(C4711s.f18524p0, c4711s.f18542H);
            bundle2.putInt(C4711s.f18525q0, c4711s.f18543I);
            bundle2.putInt(C4711s.f18526r0, c4711s.f18544J);
            bundle2.putInt(C4711s.f18527s0, c4711s.f18545K);
            bundle2.putInt(C4711s.f18529u0, c4711s.f18547M);
            bundle2.putInt(C4711s.f18530v0, c4711s.f18548N);
            bundle2.putInt(C4711s.f18528t0, c4711s.f18549O);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(f18447f, arrayList);
        bundle.putString(f18448g, this.f18450b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4708q0.class == obj.getClass()) {
            C4708q0 c4708q0 = (C4708q0) obj;
            if (this.f18450b.equals(c4708q0.f18450b) && Arrays.equals(this.f18452d, c4708q0.f18452d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f18453e == 0) {
            this.f18453e = Arrays.hashCode(this.f18452d) + AbstractC0203L.m503d(527, 31, this.f18450b);
        }
        return this.f18453e;
    }

    public final String toString() {
        return this.f18450b + ": " + Arrays.toString(this.f18452d);
    }
}
