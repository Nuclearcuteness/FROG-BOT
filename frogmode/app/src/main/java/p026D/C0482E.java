package p026D;

import android.content.ComponentName;
import android.content.Intent;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.KeyEvent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import p003A2.C0052V;
import p003A2.C0070g0;
import p003A2.C0086o0;
import p003A2.InterfaceC0088p0;
import p003A2.RunnableC0045N;
import p005A4.C0158f;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p072I2.C1740l;
import p101L5.C2959a;
import p129P.AbstractC3489c;
import p134P5.AbstractC3556s;
import p172U1.AbstractC4668T;
import p172U1.C4665P;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.C4726z0;
import p172U1.InterfaceC4647C0;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5623f;
import p199X1.C5642y;
import p199X1.InterfaceC5621d;
import p241b7.C6433e;
import p241b7.C6434f;
import p246c3.C6483m;
import p262e2.C6939f;
import p270f2.C7111X;
import p270f2.C7113Z;
import p270f2.C7140n;
import p270f2.C7146q;
import p270f2.C7147q0;
import p270f2.C7148r;
import p317k2.C8991t;
import p335m2.C10127h;
import p339m6.EnumC10198w;
import p339m6.InterfaceFutureC10167G;
import p339m6.RunnableC10191p;
import p362p3.C10581B;
import p362p3.C10582C;
import p362p3.C10588b;
import p362p3.C10591e;
import p362p3.C10592f;
import p362p3.C10593g;
import p362p3.C10596j;
import p362p3.C10599m;
import p362p3.C10602p;
import p362p3.C10604r;
import p362p3.C10605s;
import p362p3.C10606t;
import p362p3.C10607u;
import p362p3.C10609w;
import p362p3.InterfaceC10586G;
import p379r2.InterfaceC10771w;
import p391s6.AbstractC10900k;
import p391s6.C10890a;
import p396t3.AbstractServiceC11034O0;
import p396t3.C11120v0;
import p402u2.C11244p;
import p402u2.C11245q;
import p403u3.C11272S;
import p442z0.AbstractC12295c;

/* renamed from: D.E */
/* loaded from: classes3.dex */
public final class C0482E implements InterfaceC5621d, InterfaceC4647C0, InterfaceC10771w, InterfaceC0088p0 {

    /* renamed from: m */
    public final /* synthetic */ int f1709m;

    /* renamed from: n */
    public int f1710n;

    /* renamed from: o */
    public Object f1711o;

    public /* synthetic */ C0482E(int i8, int i9, List list) {
        this.f1709m = i9;
        this.f1710n = i8;
        this.f1711o = list;
    }

    /* renamed from: D */
    public static boolean m1218D(Intent intent) {
        return "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION".equals(intent.getAction());
    }

    /* renamed from: E */
    public static boolean m1219E(Intent intent) {
        return "android.intent.action.MEDIA_BUTTON".equals(intent.getAction());
    }

    /* renamed from: I */
    public static void m1220I(int i8, int i9, int[] iArr) {
        int i10 = ((i8 + i9) / 2) & (-2);
        int i11 = iArr[i10];
        int i12 = iArr[i10 + 1];
        int i13 = i8;
        int i14 = i9;
        while (i13 <= i14) {
            while (i13 < i9) {
                int i15 = iArr[i13] - i11;
                if (i15 == 0) {
                    i15 = i12 - iArr[i13 + 1];
                }
                if (i15 >= 0) {
                    break;
                } else {
                    i13 += 2;
                }
            }
            while (i14 > i8) {
                int i16 = iArr[i14] - i11;
                if (i16 == 0) {
                    i16 = i12 - iArr[i14 + 1];
                }
                if (i16 <= 0) {
                    break;
                } else {
                    i14 -= 2;
                }
            }
            if (i13 <= i14) {
                if (i13 != i14) {
                    int i17 = iArr[i13];
                    iArr[i13] = iArr[i14];
                    iArr[i14] = i17;
                    int i18 = i13 + 1;
                    int i19 = iArr[i18];
                    int i20 = i14 + 1;
                    iArr[i18] = iArr[i20];
                    iArr[i20] = i19;
                }
                i13 += 2;
                i14 -= 2;
            }
        }
        if (i8 < i14) {
            m1220I(i8, i14, iArr);
        }
        if (i13 < i9) {
            m1220I(i13, i9, iArr);
        }
    }

    /* renamed from: x */
    public static String m1221x(Intent intent) {
        Bundle extras = intent.getExtras();
        Object obj = extras != null ? extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* renamed from: y */
    public static Bundle m1222y(Intent intent) {
        Bundle extras = intent.getExtras();
        Object obj = extras != null ? extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS") : null;
        return obj instanceof Bundle ? (Bundle) obj : Bundle.EMPTY;
    }

    /* renamed from: A */
    public Intent m1223A(C11120v0 c11120v0, int i8) {
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setData(c11120v0.f47328a.f46789b);
        AbstractServiceC11034O0 abstractServiceC11034O0 = (AbstractServiceC11034O0) this.f1711o;
        intent.setComponent(new ComponentName(abstractServiceC11034O0, abstractServiceC11034O0.getClass()));
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, i8));
        return intent;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        return null;
     */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer m1224B() {
        int i8;
        long j8 = 0;
        int i9 = 0;
        while (true) {
            int i10 = this.f1710n;
            if (i10 >= ((byte[]) this.f1711o).length || r4[i10] - 48 < 0 || i8 >= 10) {
                break;
            }
            j8 = (j8 * 10) + i8;
            if (j8 > 2147483647L) {
                return null;
            }
            i9++;
            this.f1710n = i10 + 1;
        }
        return Integer.valueOf((int) j8);
    }

    @Override // p379r2.InterfaceC10771w
    /* renamed from: C */
    public boolean mo1225C(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // p379r2.InterfaceC10771w
    /* renamed from: F */
    public boolean mo1226F() {
        return true;
    }

    /* renamed from: G */
    public boolean m1227G(int i8) {
        return (i8 & this.f1710n) != 0;
    }

    /* renamed from: H */
    public RunnableC10191p m1228H(InterfaceFutureC10167G interfaceFutureC10167G) {
        C0070g0 c0070g0 = new C0070g0(2, new C0158f(13, this));
        Executor executor = EnumC10198w.f43564m;
        RunnableC10191p runnableC10191p = new RunnableC10191p();
        runnableC10191p.f43550t = interfaceFutureC10167G;
        runnableC10191p.f43551u = c0070g0;
        interfaceFutureC10167G.mo11832c(runnableC10191p, executor);
        return runnableC10191p;
    }

    /* renamed from: J */
    public long m1229J(C1740l c1740l) {
        C5642y c5642y = (C5642y) this.f1711o;
        int i8 = 0;
        c1740l.mo1735F(c5642y.f22535a, 0, 1, false);
        int i9 = c5642y.f22535a[0] & 255;
        if (i9 == 0) {
            return Long.MIN_VALUE;
        }
        int i10 = 128;
        int i11 = 0;
        while ((i9 & i10) == 0) {
            i10 >>= 1;
            i11++;
        }
        int i12 = i9 & (~i10);
        c1740l.mo1735F(c5642y.f22535a, 1, i11, false);
        while (i8 < i11) {
            i8++;
            i12 = (c5642y.f22535a[i8] & 255) + (i12 << 8);
        }
        this.f1710n = i11 + 1 + this.f1710n;
        return i12;
    }

    /* renamed from: K */
    public void m1230K(Object obj) {
        AbstractC5444k.m9028h(obj, "instance");
        int i8 = this.f1710n;
        int i9 = 0;
        while (true) {
            Object[] objArr = (Object[]) this.f1711o;
            if (i9 >= i8) {
                int i10 = this.f1710n;
                if (i10 < objArr.length) {
                    objArr[i10] = obj;
                    this.f1710n = i10 + 1;
                    return;
                }
                return;
            }
            if (objArr[i9] == obj) {
                throw new IllegalStateException("Already in the pool!");
            }
            i9++;
        }
    }

    /* renamed from: L */
    public boolean m1231L(char c6) {
        int i8 = this.f1710n;
        byte[] bArr = (byte[]) this.f1711o;
        if (i8 >= bArr.length || bArr[i8] != ((byte) c6)) {
            return false;
        }
        this.f1710n = i8 + 1;
        return true;
    }

    /* renamed from: M */
    public void m1232M() {
        int i8;
        byte[] bArr;
        while (true) {
            i8 = this.f1710n;
            bArr = (byte[]) this.f1711o;
            if (i8 >= bArr.length || bArr[i8] == 10) {
                break;
            } else {
                this.f1710n = i8 + 1;
            }
        }
        if (i8 < bArr.length) {
            this.f1710n = i8 + 1;
        }
    }

    /* renamed from: N */
    public int[] m1233N() {
        int i8 = this.f1710n;
        int[] iArr = (int[]) this.f1711o;
        if (i8 == iArr.length) {
            return iArr;
        }
        int[] iArr2 = new int[i8];
        System.arraycopy(iArr, 0, iArr2, 0, i8);
        return iArr2;
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: a */
    public void mo1234a(C4726z0 c4726z0) {
        C7113Z c7113z = (C7113Z) this.f1711o;
        c7113z.getClass();
        c7113z.f28601f.execute(new RunnableC0045N(c7113z, 29, c4726z0));
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: b */
    public /* synthetic */ void mo1235b(int i8, int i9) {
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: c */
    public void mo177c() {
        C0052V c0052v = ((C11245q) this.f1711o).f47834x;
        if (c0052v != null) {
            throw c0052v;
        }
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: d */
    public /* synthetic */ void mo1236d(long j8, boolean z8) {
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: e */
    public boolean mo178e() {
        C11245q c11245q = (C11245q) this.f1711o;
        if (c11245q.f47817C) {
            return false;
        }
        C11244p c11244p = (C11244p) c11245q.f47827q.get(this.f1710n);
        return c11244p.f47811c.m316x(c11244p.f47812d);
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: f */
    public /* synthetic */ void mo1237f(float f8) {
    }

    /* renamed from: g */
    public Object m1238g() {
        int i8 = this.f1710n;
        if (i8 <= 0) {
            return null;
        }
        int i9 = i8 - 1;
        Object[] objArr = (Object[]) this.f1711o;
        Object obj = objArr[i9];
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i9] = null;
        this.f1710n--;
        return obj;
    }

    /* renamed from: h */
    public void m1239h(int[] iArr, int i8) {
        int i9 = 0;
        if (i8 >= 0) {
            while (i9 < iArr.length) {
                m1244n(iArr[i9], iArr[i9 + 1]);
                i9 += 2;
            }
            return;
        }
        int i10 = 0;
        while (i9 < iArr.length) {
            int i11 = iArr[i9];
            int i12 = iArr[i9 + 1];
            int i13 = i11 - 1;
            if (i10 <= i13) {
                m1244n(i10, i13);
            }
            i10 = i12 + 1;
            i9 += 2;
        }
        if (i10 <= 1114111) {
            m1244n(i10, 1114111);
        }
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: i */
    public int mo179i(C11272S c11272s, C6939f c6939f, int i8) {
        C11245q c11245q = (C11245q) this.f1711o;
        if (c11245q.f47817C) {
            return -3;
        }
        C11244p c11244p = (C11244p) c11245q.f47827q.get(this.f1710n);
        return c11244p.f47811c.m286C(c11272s, c6939f, i8, c11244p.f47812d);
    }

    /* renamed from: j */
    public void m1240j(int i8, int i9) {
        if (i8 <= 65 && i9 >= 66639) {
            m1244n(i8, i9);
            return;
        }
        if (i9 < 65 || i8 > 66639) {
            m1244n(i8, i9);
            return;
        }
        if (i8 < 65) {
            m1244n(i8, 64);
            i8 = 65;
        }
        if (i9 > 66639) {
            m1244n(66640, i9);
            i9 = 66639;
        }
        while (i8 <= i9) {
            m1244n(i8, i8);
            for (int m17730f = AbstractC10900k.m17730f(i8); m17730f != i8; m17730f = AbstractC10900k.m17730f(m17730f)) {
                m1244n(m17730f, m17730f);
            }
            i8++;
        }
    }

    @Override // p379r2.InterfaceC10771w
    /* renamed from: k */
    public MediaCodecInfo mo1241k(int i8) {
        if (((MediaCodecInfo[]) this.f1711o) == null) {
            this.f1711o = new MediaCodecList(this.f1710n).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f1711o)[i8];
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: l */
    public /* synthetic */ void mo1242l() {
    }

    /* renamed from: m */
    public void m1243m(C10890a c10890a, boolean z8) {
        int[] iArr = c10890a.f46298b;
        if (z8) {
            C0482E c0482e = new C0482E(10, (byte) 0);
            for (int i8 = 0; i8 < iArr.length; i8 += 2) {
                c0482e.m1240j(iArr[i8], iArr[i8 + 1]);
            }
            c0482e.m1246p();
            iArr = c0482e.m1233N();
        }
        m1239h(iArr, c10890a.f46297a);
    }

    /* renamed from: n */
    public void m1244n(int i8, int i9) {
        if (this.f1710n > 0) {
            for (int i10 = 2; i10 <= 4; i10 += 2) {
                int i11 = this.f1710n;
                if (i11 >= i10) {
                    int[] iArr = (int[]) this.f1711o;
                    int i12 = i11 - i10;
                    int i13 = iArr[i12];
                    int i14 = i12 + 1;
                    int i15 = iArr[i14];
                    if (i8 <= i15 + 1 && i13 <= i9 + 1) {
                        if (i8 < i13) {
                            iArr[i12] = i8;
                        }
                        if (i9 > i15) {
                            iArr[i14] = i9;
                            return;
                        }
                        return;
                    }
                }
            }
        }
        int i16 = this.f1710n;
        int i17 = i16 + 2;
        int[] iArr2 = (int[]) this.f1711o;
        if (iArr2.length < i17) {
            int i18 = i16 * 2;
            if (i17 < i18) {
                i17 = i18;
            }
            int[] iArr3 = new int[i17];
            System.arraycopy(iArr2, 0, iArr3, 0, i16);
            this.f1711o = iArr3;
        }
        int[] iArr4 = (int[]) this.f1711o;
        int i19 = this.f1710n;
        int i20 = i19 + 1;
        this.f1710n = i20;
        iArr4[i19] = i8;
        this.f1710n = i19 + 2;
        iArr4[i20] = i9;
    }

    /* renamed from: o */
    public void m1245o(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            int i10 = iArr2[2];
            if (i10 == 1) {
                m1244n(i8, i9);
            } else {
                while (i8 <= i9) {
                    m1244n(i8, i8);
                    i8 += i10;
                }
            }
        }
    }

    /* renamed from: p */
    public void m1246p() {
        int i8 = this.f1710n;
        if (i8 < 4) {
            return;
        }
        m1220I(0, i8 - 2, (int[]) this.f1711o);
        int i9 = 2;
        for (int i10 = 2; i10 < this.f1710n; i10 += 2) {
            int[] iArr = (int[]) this.f1711o;
            int i11 = iArr[i10];
            int i12 = iArr[i10 + 1];
            int i13 = i9 - 1;
            int i14 = iArr[i13];
            if (i11 > i14 + 1) {
                iArr[i9] = i11;
                iArr[i9 + 1] = i12;
                i9 += 2;
            } else if (i12 > i14) {
                iArr[i13] = i12;
            }
        }
        this.f1710n = i9;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC10586G m1247q(int i8, C6483m c6483m) {
        if (i8 != 2) {
            String str = (String) c6483m.f26160o;
            if (i8 == 3 || i8 == 4) {
                return new C10609w(new C10606t(str, c6483m.m11239b(), "video/mp2t"));
            }
            if (i8 == 21) {
                return new C10609w(new C10593g());
            }
            if (i8 == 27) {
                if (m1227G(4)) {
                    return null;
                }
                return new C10609w(new C10602p(new C10582C(0, m1250t(c6483m)), m1227G(1), m1227G(8)));
            }
            if (i8 == 36) {
                return new C10609w(new C10604r(new C10582C(0, m1250t(c6483m))));
            }
            if (i8 == 45) {
                return new C10609w(new C10607u());
            }
            if (i8 == 89) {
                return new C10609w(new C10593g((List) c6483m.f26162q));
            }
            if (i8 == 172) {
                return new C10609w(new C10588b(c6483m.m11239b(), 1, str, "video/mp2t"));
            }
            if (i8 == 257) {
                return new C10581B(new C10127h("application/vnd.dvb.ait"));
            }
            if (i8 != 138) {
                if (i8 == 139) {
                    return new C10609w(new C10592f(c6483m.m11239b(), 5408, str));
                }
                switch (i8) {
                    case AbstractC12295c.f51960e /* 15 */:
                        if (m1227G(2)) {
                            return null;
                        }
                        return new C10609w(new C10591e(c6483m.m11239b(), str, "video/mp2t", false));
                    case 16:
                        return new C10609w(new C10599m(new C10582C(1, m1250t(c6483m))));
                    case 17:
                        if (m1227G(2)) {
                            return null;
                        }
                        return new C10609w(new C10605s(str, c6483m.m11239b()));
                    default:
                        switch (i8) {
                            case 128:
                                break;
                            case 129:
                                return new C10609w(new C10588b(c6483m.m11239b(), 0, str, "video/mp2t"));
                            case 130:
                                if (!m1227G(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i8) {
                                    case 134:
                                        if (m1227G(16)) {
                                            return null;
                                        }
                                        return new C10581B(new C10127h("application/x-scte35"));
                                    case 135:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new C10609w(new C10592f(c6483m.m11239b(), 4096, str));
        }
        return new C10609w(new C10596j(new C10582C(1, m1250t(c6483m)), "video/mp2t"));
    }

    @Override // p199X1.InterfaceC5621d
    /* renamed from: r */
    public InterfaceFutureC10167G mo1248r(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "data");
        InterfaceFutureC10167G mo1248r = ((C8991t) this.f1711o).mo1248r(bArr);
        AbstractC5444k.m9027g(mo1248r, "decodeBitmap(...)");
        return m1228H(mo1248r);
    }

    @Override // p379r2.InterfaceC10771w
    /* renamed from: s */
    public boolean mo1249s(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    /* renamed from: t */
    public List m1250t(C6483m c6483m) {
        String str;
        int i8;
        List list;
        boolean m1227G = m1227G(32);
        List list2 = (List) this.f1711o;
        if (m1227G) {
            return list2;
        }
        C5642y c5642y = new C5642y((byte[]) c6483m.f26161p);
        while (c5642y.m9410a() > 0) {
            int m9396B = c5642y.m9396B();
            int m9396B2 = c5642y.f22536b + c5642y.m9396B();
            if (m9396B == 134) {
                ArrayList arrayList = new ArrayList();
                int m9396B3 = c5642y.m9396B() & 31;
                for (int i9 = 0; i9 < m9396B3; i9++) {
                    String m9432z = c5642y.m9432z(3, StandardCharsets.UTF_8);
                    int m9396B4 = c5642y.m9396B();
                    boolean z8 = (m9396B4 & 128) != 0;
                    if (z8) {
                        i8 = m9396B4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i8 = 1;
                    }
                    byte m9396B5 = (byte) c5642y.m9396B();
                    c5642y.m9409O(1);
                    if (z8) {
                        boolean z9 = (m9396B5 & 64) != 0;
                        byte[] bArr = AbstractC5623f.f22470a;
                        list = Collections.singletonList(z9 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    C4709r c4709r = new C4709r();
                    c4709r.f18480m = AbstractC4668T.m7742q(str);
                    c4709r.f18471d = m9432z;
                    c4709r.f18463J = i8;
                    c4709r.f18483p = list;
                    arrayList.add(new C4711s(c4709r));
                }
                list2 = arrayList;
            }
            c5642y.m9408N(m9396B2);
        }
        return list2;
    }

    public String toString() {
        switch (this.f1709m) {
            case 10:
                int[] iArr = (int[]) this.f1711o;
                int i8 = this.f1710n;
                StringBuilder sb = new StringBuilder("[");
                for (int i9 = 0; i9 < i8; i9 += 2) {
                    if (i9 > 0) {
                        sb.append(' ');
                    }
                    int i10 = iArr[i9];
                    int i11 = iArr[i9 + 1];
                    if (i10 == i11) {
                        sb.append("0x");
                        sb.append(Integer.toHexString(i10));
                    } else {
                        sb.append("0x");
                        sb.append(Integer.toHexString(i10));
                        sb.append("-0x");
                        sb.append(Integer.toHexString(i11));
                    }
                }
                sb.append(']');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // p379r2.InterfaceC10771w
    /* renamed from: u */
    public int mo1251u() {
        if (((MediaCodecInfo[]) this.f1711o) == null) {
            this.f1711o = new MediaCodecList(this.f1710n).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f1711o).length;
    }

    @Override // p172U1.InterfaceC4647C0
    /* renamed from: v */
    public void mo1252v() {
        C7113Z c7113z = (C7113Z) this.f1711o;
        int i8 = this.f1710n;
        C7148r c7148r = c7113z.f28611p;
        c7148r.getClass();
        synchronized (c7148r) {
            try {
                AbstractC3489c.m6426F(AbstractC5617G.m9302k((SparseArray) c7148r.f28757h, i8));
                boolean z8 = false;
                AbstractC3489c.m6426F(c7148r.f28751b != -1);
                ((C7146q) ((SparseArray) c7148r.f28757h).get(i8)).f28742b = true;
                int i9 = 0;
                while (true) {
                    if (i9 >= ((SparseArray) c7148r.f28757h).size()) {
                        z8 = true;
                        break;
                    } else if (!((C7146q) ((SparseArray) c7148r.f28757h).valueAt(i9)).f28742b) {
                        break;
                    } else {
                        i9++;
                    }
                }
                c7148r.f28750a = z8;
                if (((C7146q) ((SparseArray) c7148r.f28757h).get(c7148r.f28751b)).f28741a.isEmpty()) {
                    if (i8 == c7148r.f28751b) {
                        c7148r.m12485d();
                    }
                    if (z8) {
                        ((C7111X) c7148r.f28752c).mo1252v();
                        return;
                    }
                }
                if (i8 != c7148r.f28751b && ((C7146q) ((SparseArray) c7148r.f28757h).get(i8)).f28741a.size() == 1) {
                    ((C7147q0) c7148r.f28756g).m12480f(new C7140n(c7148r, 1), true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: w */
    public int mo180w(long j8) {
        C11245q c11245q = (C11245q) this.f1711o;
        if (c11245q.f47817C) {
            return -3;
        }
        C11244p c11244p = (C11244p) c11245q.f47827q.get(this.f1710n);
        C0086o0 c0086o0 = c11244p.f47811c;
        int m314v = c0086o0.m314v(j8, c11244p.f47812d);
        c0086o0.m292I(m314v);
        return m314v;
    }

    @Override // p199X1.InterfaceC5621d
    /* renamed from: z */
    public InterfaceFutureC10167G mo1253z(C4665P c4665p) {
        AbstractC5444k.m9028h(c4665p, "metadata");
        InterfaceFutureC10167G mo1253z = ((C8991t) this.f1711o).mo1253z(c4665p);
        if (mo1253z != null) {
            return m1228H(mo1253z);
        }
        return null;
    }

    public /* synthetic */ C0482E(Object obj, int i8, int i9) {
        this.f1709m = i9;
        this.f1711o = obj;
        this.f1710n = i8;
    }

    public C0482E(C2959a c2959a, int i8) {
        this.f1709m = 3;
        AbstractC3556s.m6544e(c2959a);
        this.f1711o = c2959a;
        this.f1710n = i8;
    }

    public C0482E(int[] iArr) {
        this.f1709m = 10;
        this.f1711o = iArr;
        this.f1710n = iArr.length;
    }

    public C0482E(int i8, byte b8) {
        this.f1709m = i8;
        switch (i8) {
            case 10:
                this.f1711o = AbstractC10900k.f46489a;
                this.f1710n = 0;
                break;
            default:
                this.f1711o = new C5642y(8);
                break;
        }
    }

    public C0482E(int i8, int i9) {
        String str;
        this.f1709m = i9;
        switch (i9) {
            case 9:
                if (i8 > 0) {
                    this.f1711o = new Object[i8];
                    return;
                }
                throw new IllegalArgumentException("The max pool size must be > 0");
            default:
                this.f1710n = i8;
                if (i8 > 62) {
                    str = " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~";
                } else if (i8 > 54) {
                    str = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
                } else if (i8 > 52) {
                    str = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQR";
                } else {
                    str = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOP";
                }
                C6434f c6434f = new C6434f(0, str.length() - 1, 1);
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(c6434f, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0 < 16 ? 16 : m2224c0);
                C6433e it = c6434f.iterator();
                while (it.f25940o) {
                    Object next = it.next();
                    linkedHashMap.put(Character.valueOf(str.charAt(((Number) next).intValue())), next);
                }
                this.f1711o = linkedHashMap;
                return;
        }
    }

    public C0482E(AbstractServiceC11034O0 abstractServiceC11034O0) {
        this.f1709m = 11;
        this.f1710n = 0;
        this.f1711o = abstractServiceC11034O0;
    }

    public C0482E(byte[] bArr) {
        this.f1709m = 1;
        this.f1711o = bArr;
    }

    public C0482E(boolean z8, boolean z9, boolean z10) {
        this.f1709m = 8;
        this.f1710n = (z8 || z9 || z10) ? 1 : 0;
    }
}
