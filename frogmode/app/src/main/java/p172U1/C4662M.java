package p172U1;

import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.session.C6062z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p058G5.C1300c;
import p070I0.C1557L0;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8321U;
import p301i6.C8316O;
import p301i6.C8354n0;
import p301i6.C8364s0;
import p304j$.util.Objects;

/* renamed from: U1.M */
/* loaded from: classes3.dex */
public final class C4662M {

    /* renamed from: g */
    public static final C4662M f18113g;

    /* renamed from: h */
    public static final String f18114h;

    /* renamed from: i */
    public static final String f18115i;

    /* renamed from: j */
    public static final String f18116j;

    /* renamed from: k */
    public static final String f18117k;

    /* renamed from: l */
    public static final String f18118l;

    /* renamed from: m */
    public static final String f18119m;

    /* renamed from: a */
    public final String f18120a;

    /* renamed from: b */
    public final C4656H f18121b;

    /* renamed from: c */
    public final C4654G f18122c;

    /* renamed from: d */
    public final C4665P f18123d;

    /* renamed from: e */
    public final C4648D f18124e;

    /* renamed from: f */
    public final C4658I f18125f;

    static {
        C4644B c4644b = new C4644B();
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        List list = Collections.EMPTY_LIST;
        C8354n0 c8354n02 = C8354n0.f35980q;
        C4652F c4652f = new C4652F();
        f18113g = new C4662M("", new C4648D(c4644b), null, new C4654G(c4652f), C4665P.f18163K, C4658I.f18085d);
        f18114h = Integer.toString(0, 36);
        f18115i = Integer.toString(1, 36);
        f18116j = Integer.toString(2, 36);
        f18117k = Integer.toString(3, 36);
        f18118l = Integer.toString(4, 36);
        f18119m = Integer.toString(5, 36);
    }

    public C4662M(String str, C4648D c4648d, C4656H c4656h, C4654G c4654g, C4665P c4665p, C4658I c4658i) {
        this.f18120a = str;
        this.f18121b = c4656h;
        this.f18122c = c4654g;
        this.f18123d = c4665p;
        this.f18124e = c4648d;
        this.f18125f = c4658i;
    }

    /* renamed from: b */
    public static C4662M m7713b(Bundle bundle) {
        C4648D c4648d;
        C4658I c4658i;
        Map m13932a;
        C4650E c4650e;
        C4642A c4642a;
        C8354n0 m9359f;
        C8354n0 m9359f2;
        C4656H c4656h;
        boolean z8 = false;
        String string = bundle.getString(f18114h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(f18115i);
        C4654G m7694b = bundle2 == null ? C4654G.f18051f : C4654G.m7694b(bundle2);
        Bundle bundle3 = bundle.getBundle(f18116j);
        C4665P m7721b = bundle3 == null ? C4665P.f18163K : C4665P.m7721b(bundle3);
        Bundle bundle4 = bundle.getBundle(f18117k);
        if (bundle4 == null) {
            c4648d = C4648D.f18028r;
        } else {
            C4644B c4644b = new C4644B();
            C4646C c4646c = C4646C.f18011i;
            long m9277V = AbstractC5617G.m9277V(bundle4.getLong(C4646C.f18012j, c4646c.f18020a));
            AbstractC3489c.m6489z(m9277V >= 0);
            c4644b.f18005a = m9277V;
            c4644b.m7691a(AbstractC5617G.m9277V(bundle4.getLong(C4646C.f18013k, c4646c.f18022c)));
            c4644b.f18007c = bundle4.getBoolean(C4646C.f18014l, c4646c.f18024e);
            c4644b.f18008d = bundle4.getBoolean(C4646C.f18015m, c4646c.f18025f);
            c4644b.f18009e = bundle4.getBoolean(C4646C.f18016n, c4646c.f18026g);
            c4644b.f18010f = bundle4.getBoolean(C4646C.f18019q, c4646c.f18027h);
            String str = C4646C.f18017o;
            long j8 = c4646c.f18021b;
            long j9 = bundle4.getLong(str, j8);
            if (j9 != j8) {
                AbstractC3489c.m6489z(j9 >= 0);
                c4644b.f18005a = j9;
            }
            String str2 = C4646C.f18018p;
            long j10 = c4646c.f18023d;
            long j11 = bundle4.getLong(str2, j10);
            if (j11 != j10) {
                c4644b.m7691a(j11);
            }
            c4648d = new C4648D(c4644b);
        }
        C4648D c4648d2 = c4648d;
        Bundle bundle5 = bundle.getBundle(f18118l);
        if (bundle5 == null) {
            c4658i = C4658I.f18085d;
        } else {
            C6062z c6062z = new C6062z(14, z8);
            c6062z.f24121n = (Uri) bundle5.getParcelable(C4658I.f18086e);
            c6062z.f24122o = bundle5.getString(C4658I.f18087f);
            c6062z.f24123p = bundle5.getBundle(C4658I.f18088g);
            c4658i = new C4658I(c6062z);
        }
        C4658I c4658i2 = c4658i;
        Bundle bundle6 = bundle.getBundle(f18119m);
        if (bundle6 == null) {
            c4656h = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(C4656H.f18064k);
            if (bundle7 == null) {
                c4650e = null;
            } else {
                String string2 = bundle7.getString(C4650E.f18030i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(C4650E.f18031j);
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(C4650E.f18032k);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    m13932a = C8364s0.f35999s;
                } else {
                    HashMap hashMap = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str3 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str3);
                            if (string3 != null) {
                                hashMap.put(str3, string3);
                            }
                        }
                    }
                    m13932a = AbstractC8321U.m13932a(hashMap);
                }
                boolean z9 = bundle7.getBoolean(C4650E.f18033l, false);
                boolean z10 = bundle7.getBoolean(C4650E.f18034m, false);
                boolean z11 = bundle7.getBoolean(C4650E.f18035n, false);
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(C4650E.f18036o);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                AbstractC8318Q m13922p = AbstractC8318Q.m13922p(arrayList);
                byte[] byteArray = bundle7.getByteArray(C4650E.f18037p);
                C1557L0 c1557l0 = new C1557L0(fromString);
                c1557l0.f5498e = uri;
                c1557l0.f5499f = AbstractC8321U.m13932a(m13932a);
                c1557l0.f5494a = z9;
                c1557l0.f5496c = z11;
                c1557l0.f5495b = z10;
                c1557l0.f5500g = AbstractC8318Q.m13922p(m13922p);
                c1557l0.f5501h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                c4650e = new C4650E(c1557l0);
            }
            Bundle bundle10 = bundle6.getBundle(C4656H.f18065l);
            if (bundle10 == null) {
                c4642a = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(C4642A.f18003b);
                uri2.getClass();
                C4674Z c4674z = new C4674Z();
                c4674z.f18262a = uri2;
                c4642a = new C4642A(c4674z);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(C4656H.f18066m);
            if (parcelableArrayList == null) {
                C8316O c8316o = AbstractC8318Q.f35904n;
                m9359f = C8354n0.f35980q;
            } else {
                m9359f = AbstractC5622e.m9359f(new C4693j(5), parcelableArrayList);
            }
            C8354n0 c8354n0 = m9359f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(C4656H.f18068o);
            if (parcelableArrayList2 == null) {
                C8316O c8316o2 = AbstractC8318Q.f35904n;
                m9359f2 = C8354n0.f35980q;
            } else {
                m9359f2 = AbstractC5622e.m9359f(new C4693j(6), parcelableArrayList2);
            }
            C8354n0 c8354n02 = m9359f2;
            long j12 = bundle6.getLong(C4656H.f18069p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(C4656H.f18062i);
            uri3.getClass();
            c4656h = new C4656H(uri3, bundle6.getString(C4656H.f18063j), c4650e, c4642a, c8354n0, bundle6.getString(C4656H.f18067n), c8354n02, j12);
        }
        return new C4662M(string, c4648d2, c4656h, m7694b, m7721b, c4658i2);
    }

    /* renamed from: a */
    public final C1300c m7714a() {
        C1300c c1300c = new C1300c();
        c1300c.f4448e = this.f18124e.m7692a();
        c1300c.f4445b = this.f18120a;
        c1300c.f4454k = this.f18123d;
        c1300c.f4455l = this.f18122c.m7695a();
        c1300c.f4456m = this.f18125f;
        C4656H c4656h = this.f18121b;
        if (c4656h != null) {
            c1300c.f4451h = c4656h.f18075f;
            c1300c.f4447d = c4656h.f18071b;
            c1300c.f4446c = c4656h.f18070a;
            c1300c.f4450g = c4656h.f18074e;
            c1300c.f4452i = c4656h.f18076g;
            C4650E c4650e = c4656h.f18072c;
            c1300c.f4449f = c4650e != null ? c4650e.m7693a() : new C1557L0();
            c1300c.f4453j = c4656h.f18073d;
            c1300c.f4444a = c4656h.f18077h;
        }
        return c1300c;
    }

    /* renamed from: c */
    public final Bundle m7715c(boolean z8) {
        C4656H c4656h;
        Bundle bundle = new Bundle();
        String str = this.f18120a;
        if (!str.equals("")) {
            bundle.putString(f18114h, str);
        }
        C4654G c4654g = C4654G.f18051f;
        C4654G c4654g2 = this.f18122c;
        if (!c4654g2.equals(c4654g)) {
            bundle.putBundle(f18115i, c4654g2.m7696c());
        }
        C4665P c4665p = C4665P.f18163K;
        C4665P c4665p2 = this.f18123d;
        if (!c4665p2.equals(c4665p)) {
            bundle.putBundle(f18116j, c4665p2.m7723c());
        }
        C4646C c4646c = C4646C.f18011i;
        C4648D c4648d = this.f18124e;
        if (!c4648d.equals(c4646c)) {
            Bundle bundle2 = new Bundle();
            long j8 = c4646c.f18020a;
            long j9 = c4648d.f18020a;
            if (j9 != j8) {
                bundle2.putLong(C4646C.f18012j, j9);
            }
            long j10 = c4646c.f18022c;
            long j11 = c4648d.f18022c;
            if (j11 != j10) {
                bundle2.putLong(C4646C.f18013k, j11);
            }
            long j12 = c4646c.f18021b;
            long j13 = c4648d.f18021b;
            if (j13 != j12) {
                bundle2.putLong(C4646C.f18017o, j13);
            }
            long j14 = c4646c.f18023d;
            long j15 = c4648d.f18023d;
            if (j15 != j14) {
                bundle2.putLong(C4646C.f18018p, j15);
            }
            boolean z9 = c4646c.f18024e;
            boolean z10 = c4648d.f18024e;
            if (z10 != z9) {
                bundle2.putBoolean(C4646C.f18014l, z10);
            }
            boolean z11 = c4646c.f18025f;
            boolean z12 = c4648d.f18025f;
            if (z12 != z11) {
                bundle2.putBoolean(C4646C.f18015m, z12);
            }
            boolean z13 = c4646c.f18026g;
            boolean z14 = c4648d.f18026g;
            if (z14 != z13) {
                bundle2.putBoolean(C4646C.f18016n, z14);
            }
            boolean z15 = c4646c.f18027h;
            boolean z16 = c4648d.f18027h;
            if (z16 != z15) {
                bundle2.putBoolean(C4646C.f18019q, z16);
            }
            bundle.putBundle(f18117k, bundle2);
        }
        C4658I c4658i = C4658I.f18085d;
        C4658I c4658i2 = this.f18125f;
        if (!c4658i2.equals(c4658i)) {
            Bundle bundle3 = new Bundle();
            Uri uri = c4658i2.f18089a;
            if (uri != null) {
                bundle3.putParcelable(C4658I.f18086e, uri);
            }
            String str2 = c4658i2.f18090b;
            if (str2 != null) {
                bundle3.putString(C4658I.f18087f, str2);
            }
            Bundle bundle4 = c4658i2.f18091c;
            if (bundle4 != null) {
                bundle3.putBundle(C4658I.f18088g, bundle4);
            }
            bundle.putBundle(f18118l, bundle3);
        }
        if (z8 && (c4656h = this.f18121b) != null) {
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(C4656H.f18062i, c4656h.f18070a);
            String str3 = c4656h.f18071b;
            if (str3 != null) {
                bundle5.putString(C4656H.f18063j, str3);
            }
            C4650E c4650e = c4656h.f18072c;
            if (c4650e != null) {
                Bundle bundle6 = new Bundle();
                bundle6.putString(C4650E.f18030i, c4650e.f18038a.toString());
                Uri uri2 = c4650e.f18039b;
                if (uri2 != null) {
                    bundle6.putParcelable(C4650E.f18031j, uri2);
                }
                AbstractC8321U abstractC8321U = c4650e.f18040c;
                if (!abstractC8321U.isEmpty()) {
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : abstractC8321U.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(C4650E.f18032k, bundle7);
                }
                boolean z17 = c4650e.f18041d;
                if (z17) {
                    bundle6.putBoolean(C4650E.f18033l, z17);
                }
                boolean z18 = c4650e.f18042e;
                if (z18) {
                    bundle6.putBoolean(C4650E.f18034m, z18);
                }
                boolean z19 = c4650e.f18043f;
                if (z19) {
                    bundle6.putBoolean(C4650E.f18035n, z19);
                }
                AbstractC8318Q abstractC8318Q = c4650e.f18044g;
                if (!abstractC8318Q.isEmpty()) {
                    bundle6.putIntegerArrayList(C4650E.f18036o, new ArrayList<>(abstractC8318Q));
                }
                byte[] bArr = c4650e.f18045h;
                if (bArr != null) {
                    bundle6.putByteArray(C4650E.f18037p, bArr);
                }
                bundle5.putBundle(C4656H.f18064k, bundle6);
            }
            C4642A c4642a = c4656h.f18073d;
            if (c4642a != null) {
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(C4642A.f18003b, c4642a.f18004a);
                bundle5.putBundle(C4656H.f18065l, bundle8);
            }
            List list = c4656h.f18074e;
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(C4656H.f18066m, AbstractC5622e.m9363j(list, new C4693j(3)));
            }
            String str4 = c4656h.f18075f;
            if (str4 != null) {
                bundle5.putString(C4656H.f18067n, str4);
            }
            AbstractC8318Q abstractC8318Q2 = c4656h.f18076g;
            if (!abstractC8318Q2.isEmpty()) {
                bundle5.putParcelableArrayList(C4656H.f18068o, AbstractC5622e.m9363j(abstractC8318Q2, new C4693j(4)));
            }
            long j16 = c4656h.f18077h;
            if (j16 != -9223372036854775807L) {
                bundle5.putLong(C4656H.f18069p, j16);
            }
            bundle.putBundle(f18119m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4662M)) {
            return false;
        }
        C4662M c4662m = (C4662M) obj;
        return Objects.equals(this.f18120a, c4662m.f18120a) && this.f18124e.equals(c4662m.f18124e) && Objects.equals(this.f18121b, c4662m.f18121b) && Objects.equals(this.f18122c, c4662m.f18122c) && Objects.equals(this.f18123d, c4662m.f18123d) && Objects.equals(this.f18125f, c4662m.f18125f);
    }

    public final int hashCode() {
        int hashCode = this.f18120a.hashCode() * 31;
        C4656H c4656h = this.f18121b;
        return this.f18125f.hashCode() + ((this.f18123d.hashCode() + ((this.f18124e.hashCode() + ((this.f18122c.hashCode() + ((hashCode + (c4656h != null ? c4656h.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
