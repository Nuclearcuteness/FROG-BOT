package p172U1;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p070I0.C1557L0;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p241b7.AbstractC6437i;
import p292h6.InterfaceC7618d;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;

/* renamed from: U1.j */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4693j implements InterfaceC7618d {

    /* renamed from: n */
    public static final C4693j f18364n = new C4693j(0);

    /* renamed from: m */
    public final /* synthetic */ int f18365m;

    public /* synthetic */ C4693j(int i8) {
        this.f18365m = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03f2  */
    @Override // p292h6.InterfaceC7618d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(Object obj) {
        C4677b c4677b;
        C4675a[] c4675aArr;
        int i8;
        C4662M[] c4662mArr;
        ArrayList arrayList;
        C4662M c4662m;
        int i9 = 0;
        switch (this.f18365m) {
            case 1:
                C4725z c4725z = (C4725z) obj;
                return c4725z.f18713a + ": " + c4725z.f18714b;
            case 2:
                Bundle bundle = (Bundle) obj;
                String string = bundle.getString(C4725z.f18711c);
                String string2 = bundle.getString(C4725z.f18712d);
                string2.getClass();
                return new C4725z(string, string2);
            case 3:
                C4692i0 c4692i0 = (C4692i0) obj;
                c4692i0.getClass();
                Bundle bundle2 = new Bundle();
                int i10 = c4692i0.f18361m;
                if (i10 != 0) {
                    bundle2.putInt(C4692i0.f18358p, i10);
                }
                int i11 = c4692i0.f18362n;
                if (i11 != 0) {
                    bundle2.putInt(C4692i0.f18359q, i11);
                }
                int i12 = c4692i0.f18363o;
                if (i12 != 0) {
                    bundle2.putInt(C4692i0.f18360r, i12);
                }
                return bundle2;
            case 4:
                C4661L c4661l = (C4661L) obj;
                c4661l.getClass();
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable(C4661L.f18099h, c4661l.f18106a);
                String str = c4661l.f18107b;
                if (str != null) {
                    bundle3.putString(C4661L.f18100i, str);
                }
                String str2 = c4661l.f18108c;
                if (str2 != null) {
                    bundle3.putString(C4661L.f18101j, str2);
                }
                int i13 = c4661l.f18109d;
                if (i13 != 0) {
                    bundle3.putInt(C4661L.f18102k, i13);
                }
                int i14 = c4661l.f18110e;
                if (i14 != 0) {
                    bundle3.putInt(C4661L.f18103l, i14);
                }
                String str3 = c4661l.f18111f;
                if (str3 != null) {
                    bundle3.putString(C4661L.f18104m, str3);
                }
                String str4 = c4661l.f18112g;
                if (str4 != null) {
                    bundle3.putString(C4661L.f18105n, str4);
                }
                return bundle3;
            case 5:
                Bundle bundle4 = (Bundle) obj;
                return new C4692i0(bundle4.getInt(C4692i0.f18358p, 0), bundle4.getInt(C4692i0.f18359q, 0), bundle4.getInt(C4692i0.f18360r, 0));
            case 6:
                Bundle bundle5 = (Bundle) obj;
                Uri uri = (Uri) bundle5.getParcelable(C4661L.f18099h);
                uri.getClass();
                String string3 = bundle5.getString(C4661L.f18100i);
                String string4 = bundle5.getString(C4661L.f18101j);
                int i15 = bundle5.getInt(C4661L.f18102k, 0);
                int i16 = bundle5.getInt(C4661L.f18103l, 0);
                String string5 = bundle5.getString(C4661L.f18104m);
                String string6 = bundle5.getString(C4661L.f18105n);
                C4660K c4660k = new C4660K(uri);
                c4660k.f18093b = AbstractC4668T.m7742q(string3);
                c4660k.f18094c = string4;
                c4660k.f18095d = i15;
                c4660k.f18096e = i16;
                c4660k.f18097f = string5;
                c4660k.f18098g = string6;
                return new C4661L(c4660k);
            case 7:
                Bundle bundle6 = (Bundle) obj;
                Bundle bundle7 = bundle6.getBundle(C4704o0.f18419t);
                C4662M m7713b = bundle7 != null ? C4662M.m7713b(bundle7) : C4662M.f18113g;
                long j8 = bundle6.getLong(C4704o0.f18420u, -9223372036854775807L);
                long j9 = bundle6.getLong(C4704o0.f18421v, -9223372036854775807L);
                long j10 = bundle6.getLong(C4704o0.f18422w, -9223372036854775807L);
                boolean z8 = bundle6.getBoolean(C4704o0.f18423x, false);
                boolean z9 = bundle6.getBoolean(C4704o0.f18424y, false);
                Bundle bundle8 = bundle6.getBundle(C4704o0.f18425z);
                C4654G m7694b = bundle8 != null ? C4654G.m7694b(bundle8) : null;
                boolean z10 = bundle6.getBoolean(C4704o0.f18410A, false);
                long j11 = bundle6.getLong(C4704o0.f18411B, 0L);
                long j12 = bundle6.getLong(C4704o0.f18412C, -9223372036854775807L);
                int i17 = bundle6.getInt(C4704o0.f18413D, 0);
                int i18 = bundle6.getInt(C4704o0.f18414E, 0);
                long j13 = bundle6.getLong(C4704o0.f18415F, 0L);
                C4704o0 c4704o0 = new C4704o0();
                c4704o0.m7791b(C4704o0.f18417r, m7713b, null, j8, j9, j10, z8, z9, m7694b, j11, j12, i17, i18, j13);
                c4704o0.f18436k = z10;
                return c4704o0;
            case 8:
                Bundle bundle9 = (Bundle) obj;
                int i19 = bundle9.getInt(C4700m0.f18390h, 0);
                long j14 = bundle9.getLong(C4700m0.f18391i, -9223372036854775807L);
                long j15 = bundle9.getLong(C4700m0.f18392j, 0L);
                boolean z11 = bundle9.getBoolean(C4700m0.f18393k, false);
                Bundle bundle10 = bundle9.getBundle(C4700m0.f18394l);
                if (bundle10 != null) {
                    ArrayList parcelableArrayList = bundle10.getParcelableArrayList(C4677b.f18290h);
                    if (parcelableArrayList == null) {
                        c4675aArr = new C4675a[0];
                    } else {
                        C4675a[] c4675aArr2 = new C4675a[parcelableArrayList.size()];
                        int i20 = 0;
                        while (i20 < parcelableArrayList.size()) {
                            Bundle bundle11 = (Bundle) parcelableArrayList.get(i20);
                            long j16 = bundle11.getLong(C4675a.f18263l);
                            int i21 = bundle11.getInt(C4675a.f18264m);
                            int i22 = bundle11.getInt(C4675a.f18270s);
                            ArrayList parcelableArrayList2 = bundle11.getParcelableArrayList(C4675a.f18265n);
                            ArrayList parcelableArrayList3 = bundle11.getParcelableArrayList(C4675a.f18271t);
                            int[] intArray = bundle11.getIntArray(C4675a.f18266o);
                            long[] longArray = bundle11.getLongArray(C4675a.f18267p);
                            long j17 = bundle11.getLong(C4675a.f18268q);
                            boolean z12 = bundle11.getBoolean(C4675a.f18269r);
                            ArrayList<String> stringArrayList = bundle11.getStringArrayList(C4675a.f18272u);
                            boolean z13 = bundle11.getBoolean(C4675a.f18273v);
                            if (intArray == null) {
                                intArray = new int[i9];
                            }
                            int[] iArr = intArray;
                            if (parcelableArrayList3 != null) {
                                C4662M[] c4662mArr2 = new C4662M[parcelableArrayList3.size()];
                                for (int i23 = 0; i23 < parcelableArrayList3.size(); i23++) {
                                    Bundle bundle12 = (Bundle) parcelableArrayList3.get(i23);
                                    c4662mArr2[i23] = bundle12 == null ? null : C4662M.m7713b(bundle12);
                                }
                                c4662mArr = c4662mArr2;
                            } else if (parcelableArrayList2 != null) {
                                C4662M[] c4662mArr3 = new C4662M[parcelableArrayList2.size()];
                                int i24 = 0;
                                while (i24 < parcelableArrayList2.size()) {
                                    Uri uri2 = (Uri) parcelableArrayList2.get(i24);
                                    if (uri2 == null) {
                                        arrayList = parcelableArrayList2;
                                        c4662m = null;
                                    } else {
                                        C4662M c4662m2 = C4662M.f18113g;
                                        C4644B c4644b = new C4644B();
                                        C1557L0 c1557l0 = new C1557L0();
                                        List list = Collections.EMPTY_LIST;
                                        C8354n0 c8354n0 = C8354n0.f35980q;
                                        C4652F c4652f = new C4652F();
                                        C4658I c4658i = C4658I.f18085d;
                                        arrayList = parcelableArrayList2;
                                        AbstractC3489c.m6426F(((Uri) c1557l0.f5498e) == null || ((UUID) c1557l0.f5497d) != null);
                                        c4662m = new C4662M("", new C4648D(c4644b), new C4656H(uri2, null, ((UUID) c1557l0.f5497d) != null ? new C4650E(c1557l0) : null, null, list, null, c8354n0, -9223372036854775807L), new C4654G(c4652f), C4665P.f18163K, c4658i);
                                    }
                                    c4662mArr3[i24] = c4662m;
                                    i24++;
                                    parcelableArrayList2 = arrayList;
                                }
                                c4662mArr = c4662mArr3;
                            } else {
                                i8 = 0;
                                c4662mArr = new C4662M[0];
                                if (longArray == null) {
                                    longArray = new long[i8];
                                }
                                c4675aArr2[i20] = new C4675a(j16, i21, i22, iArr, c4662mArr, longArray, j17, z12, stringArrayList != null ? new String[i8] : (String[]) stringArrayList.toArray(new String[i8]), z13);
                                i20++;
                                i9 = 0;
                            }
                            i8 = 0;
                            if (longArray == null) {
                            }
                            c4675aArr2[i20] = new C4675a(j16, i21, i22, iArr, c4662mArr, longArray, j17, z12, stringArrayList != null ? new String[i8] : (String[]) stringArrayList.toArray(new String[i8]), z13);
                            i20++;
                            i9 = 0;
                        }
                        c4675aArr = c4675aArr2;
                    }
                    c4677b = new C4677b(c4675aArr, bundle10.getLong(C4677b.f18291i, 0L), bundle10.getLong(C4677b.f18292j, -9223372036854775807L), bundle10.getInt(C4677b.f18293k, 0));
                } else {
                    c4677b = C4677b.f18288f;
                }
                C4677b c4677b2 = c4677b;
                C4700m0 c4700m0 = new C4700m0();
                c4700m0.m7788j(null, null, i19, j14, j15, c4677b2, z11);
                return c4700m0;
            case 9:
                Bundle bundle13 = (Bundle) obj;
                C4711s c4711s = C4711s.f18499Q;
                C4709r c4709r = new C4709r();
                if (bundle13 != null) {
                    ClassLoader classLoader = AbstractC5622e.class.getClassLoader();
                    String str5 = AbstractC5617G.f22445a;
                    bundle13.setClassLoader(classLoader);
                }
                String string7 = bundle13.getString(C4711s.f18500R);
                C4711s c4711s2 = C4711s.f18499Q;
                String str6 = c4711s2.f18551a;
                if (string7 == null) {
                    string7 = str6;
                }
                c4709r.f18468a = string7;
                String string8 = bundle13.getString(C4711s.f18501S);
                if (string8 == null) {
                    string8 = c4711s2.f18552b;
                }
                c4709r.f18469b = string8;
                ArrayList parcelableArrayList4 = bundle13.getParcelableArrayList(C4711s.f18531w0);
                c4709r.f18470c = AbstractC8318Q.m13922p(parcelableArrayList4 == null ? C8354n0.f35980q : AbstractC5622e.m9359f(new C4693j(2), parcelableArrayList4));
                String string9 = bundle13.getString(C4711s.f18502T);
                if (string9 == null) {
                    string9 = c4711s2.f18554d;
                }
                c4709r.f18471d = string9;
                c4709r.f18472e = bundle13.getInt(C4711s.f18503U, c4711s2.f18555e);
                c4709r.f18473f = bundle13.getInt(C4711s.f18504V, c4711s2.f18556f);
                c4709r.f18474g = bundle13.getInt(C4711s.f18532x0, c4711s2.f18557g);
                c4709r.f18475h = bundle13.getInt(C4711s.f18505W, c4711s2.f18558h);
                c4709r.f18476i = bundle13.getInt(C4711s.f18506X, c4711s2.f18559i);
                String string10 = bundle13.getString(C4711s.f18507Y);
                if (string10 == null) {
                    string10 = c4711s2.f18561k;
                }
                c4709r.f18477j = string10;
                String string11 = bundle13.getString(C4711s.f18508Z);
                if (string11 == null) {
                    string11 = c4711s2.f18563m;
                }
                c4709r.f18479l = AbstractC4668T.m7742q(string11);
                String string12 = bundle13.getString(C4711s.f18509a0);
                if (string12 == null) {
                    string12 = c4711s2.f18564n;
                }
                c4709r.f18480m = AbstractC4668T.m7742q(string12);
                c4709r.f18481n = bundle13.getInt(C4711s.f18510b0, c4711s2.f18565o);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray = bundle13.getByteArray(C4711s.f18511c0 + "_" + Integer.toString(i9, 36));
                    if (byteArray == null) {
                        c4709r.f18483p = arrayList2;
                        c4709r.f18484q = (C4701n) bundle13.getParcelable(C4711s.f18512d0);
                        c4709r.f18485r = bundle13.getLong(C4711s.f18513e0, c4711s2.f18569s);
                        c4709r.f18487t = bundle13.getInt(C4711s.f18514f0, c4711s2.f18571u);
                        c4709r.f18488u = bundle13.getInt(C4711s.f18515g0, c4711s2.f18572v);
                        c4709r.f18489v = bundle13.getInt(C4711s.f18534z0, c4711s2.f18573w);
                        c4709r.f18490w = bundle13.getInt(C4711s.f18498A0, c4711s2.f18574x);
                        c4709r.f18491x = bundle13.getFloat(C4711s.f18516h0, c4711s2.f18575y);
                        c4709r.f18492y = bundle13.getInt(C4711s.f18517i0, c4711s2.f18576z);
                        c4709r.f18493z = bundle13.getFloat(C4711s.f18518j0, c4711s2.f18535A);
                        c4709r.f18454A = bundle13.getByteArray(C4711s.f18519k0);
                        c4709r.f18455B = bundle13.getInt(C4711s.f18520l0, c4711s2.f18537C);
                        c4709r.f18457D = bundle13.getInt(C4711s.f18533y0, c4711s2.f18539E);
                        Bundle bundle14 = bundle13.getBundle(C4711s.f18521m0);
                        if (bundle14 != null) {
                            c4709r.f18456C = new C4689h(bundle14.getInt(C4689h.f18341j, -1), bundle14.getInt(C4689h.f18342k, -1), bundle14.getInt(C4689h.f18343l, -1), bundle14.getInt(C4689h.f18345n, -1), bundle14.getInt(C4689h.f18346o, -1), bundle14.getByteArray(C4689h.f18344m));
                        }
                        c4709r.f18458E = bundle13.getInt(C4711s.f18522n0, c4711s2.f18540F);
                        c4709r.f18459F = bundle13.getInt(C4711s.f18523o0, c4711s2.f18541G);
                        c4709r.f18460G = bundle13.getInt(C4711s.f18524p0, c4711s2.f18542H);
                        c4709r.f18461H = bundle13.getInt(C4711s.f18525q0, c4711s2.f18543I);
                        c4709r.f18462I = bundle13.getInt(C4711s.f18526r0, c4711s2.f18544J);
                        c4709r.f18463J = bundle13.getInt(C4711s.f18527s0, c4711s2.f18545K);
                        c4709r.f18465L = bundle13.getInt(C4711s.f18529u0, c4711s2.f18547M);
                        c4709r.f18466M = bundle13.getInt(C4711s.f18530v0, c4711s2.f18548N);
                        c4709r.f18467N = bundle13.getInt(C4711s.f18528t0, c4711s2.f18549O);
                        return new C4711s(c4709r);
                    }
                    arrayList2.add(byteArray);
                    i9++;
                }
            case 10:
                Bundle bundle15 = (Bundle) obj;
                Bundle bundle16 = bundle15.getBundle(C4710r0.f18494c);
                bundle16.getClass();
                C4708q0 m7800a = C4708q0.m7800a(bundle16);
                int[] intArray2 = bundle15.getIntArray(C4710r0.f18495d);
                intArray2.getClass();
                return new C4710r0(m7800a, AbstractC6437i.m11048x(intArray2));
            case 11:
                C4720w0 c4720w0 = (C4720w0) obj;
                c4720w0.getClass();
                Bundle bundle17 = new Bundle();
                bundle17.putBundle(C4720w0.f18693f, c4720w0.f18698b.m7803d());
                bundle17.putIntArray(C4720w0.f18694g, c4720w0.f18700d);
                bundle17.putBooleanArray(C4720w0.f18695h, c4720w0.f18701e);
                bundle17.putBoolean(C4720w0.f18696i, c4720w0.f18699c);
                return bundle17;
            default:
                Bundle bundle18 = (Bundle) obj;
                Bundle bundle19 = bundle18.getBundle(C4720w0.f18693f);
                bundle19.getClass();
                C4708q0 m7800a2 = C4708q0.m7800a(bundle19);
                int[] intArray3 = bundle18.getIntArray(C4720w0.f18694g);
                int i25 = m7800a2.f18449a;
                int[] iArr2 = new int[i25];
                if (intArray3 == null) {
                    intArray3 = iArr2;
                }
                boolean[] booleanArray = bundle18.getBooleanArray(C4720w0.f18695h);
                boolean[] zArr = new boolean[i25];
                if (booleanArray == null) {
                    booleanArray = zArr;
                }
                return new C4720w0(m7800a2, bundle18.getBoolean(C4720w0.f18696i, false), intArray3, booleanArray);
        }
    }
}
