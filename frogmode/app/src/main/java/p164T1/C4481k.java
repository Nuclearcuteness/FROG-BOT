package p164T1;

import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.media.session.C6062z;
import android.util.Range;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import p003A2.C0070g0;
import p011B2.C0320d;
import p040E5.C0872H;
import p040E5.C0884l;
import p040E5.C0887o;
import p040E5.C0888p;
import p040E5.C0889q;
import p040E5.C0890r;
import p049F5.C1092H;
import p049F5.C1094b;
import p049F5.C1096d;
import p049F5.C1100h;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1157z;
import p058G5.C1300c;
import p058G5.C1305h;
import p058G5.C1306i;
import p058G5.C1307j;
import p058G5.C1308k;
import p058G5.C1309l;
import p058G5.C1310m;
import p058G5.C1311n;
import p058G5.C1312o;
import p058G5.C1314q;
import p058G5.C1318u;
import p058G5.C1319v;
import p083J5.AbstractC1929a;
import p095L.C2770w;
import p101L5.C2967i;
import p110M5.InterfaceC3093l;
import p112N.C3139m;
import p118N5.C3192l;
import p123O2.AbstractC3243d;
import p125O4.C3343X1;
import p125O4.C3386g2;
import p126O5.C3474a;
import p129P.AbstractC3489c;
import p134P5.AbstractC3556s;
import p172U1.AbstractC4663N;
import p172U1.AbstractC4668T;
import p172U1.AbstractC4706p0;
import p172U1.C4656H;
import p172U1.C4657H0;
import p172U1.C4660K;
import p172U1.C4661L;
import p172U1.C4662M;
import p172U1.C4664O;
import p172U1.C4665P;
import p172U1.C4672X;
import p172U1.C4673Y;
import p172U1.C4676a0;
import p172U1.C4681d;
import p172U1.C4682d0;
import p172U1.C4695k;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p172U1.C4707q;
import p172U1.C4708q0;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.C4718v0;
import p172U1.C4720w0;
import p172U1.C4722x0;
import p172U1.InterfaceC4680c0;
import p190W1.C5215c;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5612B;
import p199X1.C5637t;
import p220Z5.HandlerC5847e;
import p301i6.AbstractC8318Q;
import p304j$.util.Objects;
import p304j$.util.concurrent.ConcurrentHashMap;
import p403u3.C11272S;
import p442z0.AbstractC12295c;

/* renamed from: T1.k */
/* loaded from: classes3.dex */
public final class C4481k extends AbstractC3243d {

    /* renamed from: V */
    public static final C4695k f17313V;

    /* renamed from: W */
    public static final Range f17314W;

    /* renamed from: X */
    public static final Range f17315X;

    /* renamed from: Y */
    public static final C4676a0 f17316Y;

    /* renamed from: Z */
    public static final long[] f17317Z;

    /* renamed from: A */
    public final C2770w f17318A;

    /* renamed from: B */
    public final C2770w f17319B;

    /* renamed from: C */
    public boolean f17320C;

    /* renamed from: D */
    public int f17321D;

    /* renamed from: E */
    public final C2770w f17322E;

    /* renamed from: F */
    public final C2770w f17323F;

    /* renamed from: G */
    public C1096d f17324G;

    /* renamed from: H */
    public C1305h f17325H;

    /* renamed from: I */
    public C4483m f17326I;

    /* renamed from: J */
    public C4722x0 f17327J;

    /* renamed from: K */
    public C4676a0 f17328K;

    /* renamed from: L */
    public int f17329L;

    /* renamed from: M */
    public int f17330M;

    /* renamed from: N */
    public long f17331N;

    /* renamed from: O */
    public int f17332O;

    /* renamed from: P */
    public int f17333P;

    /* renamed from: Q */
    public long f17334Q;

    /* renamed from: R */
    public C4682d0 f17335R;

    /* renamed from: S */
    public C4665P f17336S;

    /* renamed from: T */
    public C4665P f17337T;

    /* renamed from: U */
    public final C4695k f17338U;

    /* renamed from: o */
    public final C1094b f17339o;

    /* renamed from: p */
    public final C3343X1 f17340p;

    /* renamed from: q */
    public final long f17341q;

    /* renamed from: r */
    public final long f17342r;

    /* renamed from: s */
    public final long f17343s;

    /* renamed from: t */
    public final C6062z f17344t;

    /* renamed from: u */
    public final C4700m0 f17345u;

    /* renamed from: v */
    public final C1092H f17346v;

    /* renamed from: w */
    public final C4480j f17347w;

    /* renamed from: x */
    public final C4479i f17348x;

    /* renamed from: y */
    public final C5637t f17349y;

    /* renamed from: z */
    public C11272S f17350z;

    static {
        C3139m c3139m = new C3139m(1);
        c3139m.f11243d = 20;
        f17313V = c3139m.m5531c();
        f17314W = new Range(0, 20);
        f17315X = new Range(Float.valueOf(0.0f), Float.valueOf(1.0f));
        AbstractC4663N.m7716a("media3.cast");
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i8 : new int[]{1, 2, 3, 4, 10, 23, 26, 34, 25, 33, 15, 13, 16, 17, 18, 19, 31, 20, 30, 32}) {
            AbstractC3489c.m6426F(!false);
            sparseBooleanArray.append(i8, true);
        }
        AbstractC3489c.m6426F(true);
        f17316Y = new C4676a0(new C4707q(sparseBooleanArray));
        f17317Z = new long[0];
    }

    public C4481k(C1094b c1094b, C3343X1 c3343x1) {
        super(1);
        this.f17339o = c1094b;
        this.f17340p = c3343x1;
        this.f17341q = 5000L;
        this.f17342r = 15000L;
        this.f17343s = 3000L;
        this.f17344t = new C6062z(c3343x1);
        this.f17345u = new C4700m0();
        this.f17346v = new C1092H(1, this);
        C4480j c4480j = new C4480j(this);
        this.f17347w = c4480j;
        this.f17348x = new C4479i(this, 4);
        this.f17349y = new C5637t(Looper.getMainLooper(), C5612B.f22435a, new C4471a(this, 0));
        this.f17318A = new C2770w(22, Boolean.FALSE);
        int i8 = 22;
        this.f17319B = new C2770w(i8, (Object) 0);
        this.f17321D = 20;
        this.f17322E = new C2770w(i8, Float.valueOf(1.0f));
        this.f17323F = new C2770w(i8, C4673Y.f18255d);
        this.f17329L = 1;
        this.f17326I = C4483m.f17357k;
        C4665P c4665p = C4665P.f18163K;
        this.f17336S = c4665p;
        this.f17337T = c4665p;
        this.f17327J = C4722x0.f18706b;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        C4707q c4707q = f17316Y.f18287a;
        for (int i9 = 0; i9 < c4707q.f18446a.size(); i9++) {
            int m7799b = c4707q.m7799b(i9);
            AbstractC3489c.m6426F(!false);
            sparseBooleanArray.append(m7799b, true);
        }
        AbstractC3489c.m6426F(true);
        this.f17328K = new C4676a0(new C4707q(sparseBooleanArray));
        this.f17333P = -1;
        this.f17334Q = -9223372036854775807L;
        AbstractC3556s.m6541b();
        C1100h c1100h = c1094b.f3861c;
        c1100h.m2215a(c4480j);
        m7527c1(c1100h.m2217c());
        m7536l1();
        this.f17338U = f17313V;
    }

    /* renamed from: Z0 */
    public static int m7524Z0(C1305h c1305h, AbstractC4706p0 abstractC4706p0) {
        if (c1305h != null) {
            AbstractC3556s.m6541b();
            C0890r m2757d = c1305h.m2757d();
            C0888p m1975b = m2757d == null ? null : m2757d.m1975b(m2757d.f3210o);
            int mo37b = m1975b != null ? abstractC4706p0.mo37b(Integer.valueOf(m1975b.f3188n)) : -1;
            if (mo37b != -1) {
                return mo37b;
            }
        }
        return 0;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: A */
    public final void mo5648A(int i8, List list) {
        int i9 = 0;
        AbstractC3489c.m6489z(i8 >= 0);
        C4483m c4483m = this.f17326I;
        if (i8 < c4483m.f17360g.length) {
            C4704o0 c4704o0 = (C4704o0) this.f11719n;
            c4483m.mo40m(i8, c4704o0, 0L);
            i9 = ((Integer) c4704o0.f18426a).intValue();
        }
        if (this.f17325H == null || m7526b1() == null) {
            return;
        }
        C0888p[] m7533i1 = m7533i1(list);
        this.f17344t.m10083Q(list, m7533i1);
        C1305h c1305h = this.f17325H;
        c1305h.getClass();
        AbstractC3556s.m6541b();
        if (c1305h.m2776x()) {
            C1305h.m2753y(new C1309l(c1305h, m7533i1, i9, 0));
        } else {
            C1305h.m2752s();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: A0 */
    public final void mo5649A0(int i8, int i9) {
        AbstractC3489c.m6489z(i8 >= 0 && i9 >= i8);
        int length = this.f17326I.f17360g.length;
        int min = Math.min(i9, length);
        if (i8 >= length || i8 == min) {
            return;
        }
        int i10 = min - i8;
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            C4704o0 c4704o0 = (C4704o0) this.f11719n;
            this.f17326I.mo40m(i11 + i8, c4704o0, 0L);
            iArr[i11] = ((Integer) c4704o0.f18426a).intValue();
        }
        if (this.f17325H == null || m7526b1() == null) {
            return;
        }
        C4483m c4483m = this.f17326I;
        if (!c4483m.m7797p()) {
            int mo5699a0 = mo5699a0();
            C4700m0 c4700m0 = this.f17345u;
            c4483m.mo38f(mo5699a0, c4700m0, true);
            Object obj = c4700m0.f18396b;
            String str = AbstractC5617G.f22445a;
            int i12 = 0;
            while (true) {
                if (i12 >= i10) {
                    break;
                }
                if (obj.equals(Integer.valueOf(iArr[i12]))) {
                    this.f17335R = m7525a1();
                    break;
                }
                i12++;
            }
        }
        C1305h c1305h = this.f17325H;
        c1305h.getClass();
        AbstractC3556s.m6541b();
        if (c1305h.m2776x()) {
            C1305h.m2753y(new C1310m(c1305h, iArr, 0));
        } else {
            C1305h.m2752s();
        }
    }

    @Override // p172U1.InterfaceC4684e0
    /* renamed from: B */
    public final C4676a0 mo6092B() {
        return this.f17328K;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: B0 */
    public final void mo5650B0(int i8) {
        mo5707e0(i8, 0);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: D */
    public final boolean mo5653D() {
        return ((Boolean) this.f17318A.f9799o).booleanValue();
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: E0 */
    public final void mo5656E0(InterfaceC4680c0 interfaceC4680c0) {
        this.f17349y.m9382a(interfaceC4680c0);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: H */
    public final void mo5661H(int i8) {
        mo5707e0(this.f17321D - 1, i8);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: H0 */
    public final void mo5662H0(float f8) {
        BasePendingResult basePendingResult;
        if (this.f17325H == null) {
            return;
        }
        float floatValue = ((Float) f17315X.clamp(Float.valueOf(f8))).floatValue();
        m7532h1(floatValue);
        this.f17349y.m9383b();
        C1305h c1305h = this.f17325H;
        double d8 = floatValue;
        c1305h.getClass();
        AbstractC3556s.m6541b();
        if (c1305h.m2776x()) {
            C1314q c1314q = new C1314q(c1305h, d8, 0);
            C1305h.m2753y(c1314q);
            basePendingResult = c1314q;
        } else {
            basePendingResult = C1305h.m2752s();
        }
        InterfaceC3093l c4479i = new C4479i(this, 3);
        this.f17322E.f9798n = c4479i;
        basePendingResult.m11615Y(c4479i);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: I */
    public final C4722x0 mo5663I() {
        return this.f17327J;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: I0 */
    public final C4665P mo5664I0() {
        return this.f17336S;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: J0 */
    public final void mo5666J0(List list) {
        mo5722m(list, 0, -9223372036854775807L);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: L */
    public final long mo5669L() {
        return this.f17343s;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: L0 */
    public final long mo5670L0() {
        long j8 = this.f17334Q;
        if (j8 != -9223372036854775807L) {
            return j8;
        }
        C1305h c1305h = this.f17325H;
        return c1305h != null ? c1305h.m2754a() : this.f17331N;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: M */
    public final C4665P mo5671M() {
        return this.f17337T;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: M0 */
    public final long mo5672M0() {
        return this.f17341q;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: R */
    public final C5215c mo5681R() {
        return C5215c.f21020d;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: S0 */
    public final Looper mo5684S0() {
        return Looper.getMainLooper();
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: T */
    public final C4657H0 mo5685T() {
        return C4657H0.f18078d;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: V */
    public final float mo5689V() {
        return ((Float) this.f17322E.f9799o).floatValue();
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: X */
    public final C4681d mo5693X() {
        return C4681d.f18301h;
    }

    @Override // p123O2.AbstractC3243d
    /* renamed from: X0 */
    public final void mo5694X0(int i8, long j8, boolean z8) {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        if (i8 == -1) {
            return;
        }
        AbstractC3489c.m6489z(i8 >= 0);
        if (this.f17326I.m7797p() || i8 < this.f17326I.f17360g.length) {
            C0890r m7526b1 = m7526b1();
            if (j8 == -9223372036854775807L) {
                j8 = 0;
            }
            C5637t c5637t = this.f17349y;
            if (m7526b1 != null) {
                int mo5699a0 = mo5699a0();
                C4479i c4479i = this.f17348x;
                if (mo5699a0 != i8) {
                    C1305h c1305h = this.f17325H;
                    C4483m c4483m = this.f17326I;
                    C4700m0 c4700m0 = this.f17345u;
                    c4483m.mo38f(i8, c4700m0, false);
                    int intValue = ((Integer) c4700m0.f18396b).intValue();
                    c1305h.getClass();
                    AbstractC3556s.m6541b();
                    if (c1305h.m2776x()) {
                        C1312o c1312o = new C1312o(c1305h, intValue, j8);
                        C1305h.m2753y(c1312o);
                        basePendingResult2 = c1312o;
                    } else {
                        basePendingResult2 = C1305h.m2752s();
                    }
                    basePendingResult2.m11615Y(c4479i);
                } else {
                    C1305h c1305h2 = this.f17325H;
                    c1305h2.getClass();
                    C0889q c0889q = new C0889q(j8);
                    AbstractC3556s.m6541b();
                    if (c1305h2.m2776x()) {
                        C1307j c1307j = new C1307j(c1305h2, c0889q, 2);
                        C1305h.m2753y(c1307j);
                        basePendingResult = c1307j;
                    } else {
                        basePendingResult = C1305h.m2752s();
                    }
                    basePendingResult.m11615Y(c4479i);
                }
                C4682d0 m7525a1 = m7525a1();
                this.f17332O++;
                this.f17333P = i8;
                this.f17334Q = j8;
                C4682d0 m7525a12 = m7525a1();
                c5637t.m9384c(11, new C4473c(2, m7525a1, m7525a12));
                if (m7525a1.f18323b != m7525a12.f18323b) {
                    C4483m c4483m2 = this.f17326I;
                    C4704o0 c4704o0 = (C4704o0) this.f11719n;
                    c4483m2.mo40m(i8, c4704o0, 0L);
                    c5637t.m9384c(1, new C4472b(0, c4704o0.f18428c));
                    C4665P c4665p = this.f17336S;
                    C4662M mo5676O0 = mo5676O0();
                    C4665P c4665p2 = mo5676O0 != null ? mo5676O0.f18123d : C4665P.f18163K;
                    this.f17336S = c4665p2;
                    if (!c4665p.equals(c4665p2)) {
                        c5637t.m9384c(14, new C4471a(this, 1));
                    }
                }
                m7534j1();
            }
            c5637t.m9383b();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: Z */
    public final int mo5697Z() {
        return -1;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: a0 */
    public final int mo5699a0() {
        int i8 = this.f17333P;
        return i8 != -1 ? i8 : this.f17330M;
    }

    /* renamed from: a1 */
    public final C4682d0 m7525a1() {
        Object obj;
        C4662M c4662m;
        Object obj2;
        C4483m c4483m = this.f17326I;
        if (c4483m.m7797p()) {
            obj = null;
            c4662m = null;
            obj2 = null;
        } else {
            int mo5699a0 = mo5699a0();
            C4700m0 c4700m0 = this.f17345u;
            c4483m.mo38f(mo5699a0, c4700m0, true);
            Object obj3 = c4700m0.f18396b;
            int i8 = c4700m0.f18397c;
            C4704o0 c4704o0 = (C4704o0) this.f11719n;
            c4483m.mo40m(i8, c4704o0, 0L);
            obj = c4704o0.f18426a;
            obj2 = obj3;
            c4662m = c4704o0.f18428c;
        }
        return new C4682d0(obj, mo5699a0(), c4662m, obj2, mo5699a0(), mo5670L0(), mo5670L0(), -1, -1);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: b */
    public final int mo5700b() {
        if (this.f17326I.m7797p()) {
            return 1;
        }
        return this.f17329L;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: b0 */
    public final void mo5701b0(int i8, boolean z8) {
        C1096d c1096d = this.f17324G;
        if (c1096d == null) {
            return;
        }
        try {
            AbstractC3556s.m6541b();
            C0872H c0872h = c1096d.f3895i;
            if (c0872h != null && c0872h.m1960j()) {
                C3192l m5577b = C3192l.m5577b();
                m5577b.f11531d = new C0320d(c0872h, z8, 2);
                m5577b.f11530c = 8412;
                c0872h.m5472c(1, m5577b.m5578a());
            }
            m7528d1(this.f17321D, z8);
            this.f17349y.m9383b();
        } catch (IOException e3) {
            AbstractC5622e.m9365l("CastPlayer", "Ignoring setDeviceMuted due to exception", e3);
        }
    }

    /* renamed from: b1 */
    public final C0890r m7526b1() {
        C1305h c1305h = this.f17325H;
        if (c1305h != null) {
            return c1305h.m2757d();
        }
        return null;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: c0 */
    public final C4695k mo5703c0() {
        return this.f17338U;
    }

    /* renamed from: c1 */
    public final void m7527c1(C1096d c1096d) {
        C1305h c1305h;
        C1096d c1096d2 = this.f17324G;
        C1092H c1092h = this.f17346v;
        if (c1096d2 != null) {
            AbstractC3556s.m6541b();
            if (c1092h != null) {
                c1096d2.f3890d.remove(c1092h);
            }
        }
        if (c1096d != null) {
            AbstractC3556s.m6541b();
            if (c1092h != null) {
                c1096d.f3890d.add(c1092h);
            }
        }
        this.f17324G = c1096d;
        if (c1096d != null) {
            AbstractC3556s.m6541b();
            c1305h = c1096d.f3896j;
        } else {
            c1305h = null;
        }
        C1305h c1305h2 = this.f17325H;
        if (c1305h2 == c1305h) {
            return;
        }
        C4480j c4480j = this.f17347w;
        if (c1305h2 != null) {
            c1305h2.m2770q(c4480j);
            C1305h c1305h3 = this.f17325H;
            c1305h3.getClass();
            AbstractC3556s.m6541b();
            C1319v c1319v = (C1319v) c1305h3.f4516j.remove(c4480j);
            if (c1319v != null) {
                HashSet hashSet = c1319v.f4550a;
                hashSet.remove(c4480j);
                if (hashSet.isEmpty()) {
                    c1305h3.f4517k.remove(Long.valueOf(c1319v.f4551b));
                    C1305h c1305h4 = c1319v.f4554e;
                    c1305h4.f4508b.removeCallbacks(c1319v.f4552c);
                    c1319v.f4553d = false;
                }
            }
        }
        this.f17325H = c1305h;
        if (c1305h == null) {
            C11272S c11272s = this.f17350z;
            if (c11272s != null) {
                ((C3386g2) c11272s.f47927o).mo15a();
                return;
            }
            return;
        }
        C11272S c11272s2 = this.f17350z;
        if (c11272s2 != null) {
            ((C3386g2) c11272s2.f47926n).mo15a();
        }
        c1305h.m2768o(c4480j);
        AbstractC3556s.m6541b();
        if (c4480j != null) {
            ConcurrentHashMap concurrentHashMap = c1305h.f4516j;
            if (!concurrentHashMap.containsKey(c4480j)) {
                ConcurrentHashMap concurrentHashMap2 = c1305h.f4517k;
                C1319v c1319v2 = (C1319v) concurrentHashMap2.get(1000L);
                if (c1319v2 == null) {
                    c1319v2 = new C1319v(c1305h);
                    concurrentHashMap2.put(1000L, c1319v2);
                }
                c1319v2.f4550a.add(c4480j);
                concurrentHashMap.put(c4480j, c1319v2);
                if (c1305h.m2760g()) {
                    HandlerC5847e handlerC5847e = c1319v2.f4554e.f4508b;
                    C1318u c1318u = c1319v2.f4552c;
                    handlerC5847e.removeCallbacks(c1318u);
                    c1319v2.f4553d = true;
                    handlerC5847e.postDelayed(c1318u, c1319v2.f4551b);
                }
            }
        }
        m7536l1();
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: d */
    public final int mo5704d() {
        return ((Integer) this.f17319B.f9799o).intValue();
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: d0 */
    public final void mo5705d0() {
        mo5661H(0);
    }

    /* renamed from: d1 */
    public final void m7528d1(int i8, boolean z8) {
        if (this.f17321D == i8 && this.f17320C == z8) {
            return;
        }
        this.f17321D = i8;
        this.f17320C = z8;
        this.f17349y.m9384c(30, new C4477g(i8, z8));
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: e0 */
    public final void mo5707e0(int i8, int i9) {
        if (this.f17324G == null) {
            return;
        }
        int intValue = ((Integer) f17314W.clamp(Integer.valueOf(i8))).intValue();
        try {
            this.f17324G.m2210d(intValue / 20.0f);
            m7528d1(intValue, this.f17320C);
            this.f17349y.m9383b();
        } catch (IOException e3) {
            AbstractC5622e.m9365l("CastPlayer", "Ignoring setDeviceVolume due to exception", e3);
        }
    }

    /* renamed from: e1 */
    public final void m7529e1(C4673Y c4673y) {
        C2770w c2770w = this.f17323F;
        if (((C4673Y) c2770w.f9799o).equals(c4673y)) {
            return;
        }
        c2770w.f9799o = c4673y;
        this.f17349y.m9384c(12, new C4474d(c4673y, 0));
        m7534j1();
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: f */
    public final boolean mo5708f() {
        return false;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: f0 */
    public final void mo5709f0(boolean z8) {
        mo5701b0(0, z8);
    }

    /* renamed from: f1 */
    public final void m7530f1(int i8, int i9, boolean z8) {
        int i10 = this.f17329L;
        C2770w c2770w = this.f17318A;
        boolean z9 = false;
        boolean z10 = i10 == 3 && ((Boolean) c2770w.f9799o).booleanValue();
        boolean z11 = ((Boolean) c2770w.f9799o).booleanValue() != z8;
        boolean z12 = this.f17329L != i9;
        if (z11 || z12) {
            this.f17329L = i9;
            c2770w.f9799o = Boolean.valueOf(z8);
            C4477g c4477g = new C4477g(i9, 0, z8);
            C5637t c5637t = this.f17349y;
            c5637t.m9384c(-1, c4477g);
            if (z12) {
                c5637t.m9384c(4, new C4476f(i9, 1));
            }
            if (z11) {
                c5637t.m9384c(5, new C4477g(i8, 1, z8));
            }
            if (i9 == 3 && z8) {
                z9 = true;
            }
            if (z10 != z9) {
                c5637t.m9384c(7, new C4478h(0, z9));
            }
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: g */
    public final void mo5710g(C4673Y c4673y) {
        BasePendingResult basePendingResult;
        if (this.f17325H == null) {
            return;
        }
        C4673Y c4673y2 = new C4673Y(AbstractC5617G.m9296h(c4673y.f18258a, 0.5f, 2.0f));
        m7529e1(c4673y2);
        this.f17349y.m9383b();
        C1305h c1305h = this.f17325H;
        double d8 = c4673y2.f18258a;
        c1305h.getClass();
        AbstractC3556s.m6541b();
        if (c1305h.m2776x()) {
            C1314q c1314q = new C1314q(c1305h, d8, 1);
            C1305h.m2753y(c1314q);
            basePendingResult = c1314q;
        } else {
            basePendingResult = C1305h.m2752s();
        }
        C4479i c4479i = new C4479i(this, 1);
        this.f17323F.f9798n = c4479i;
        basePendingResult.m11615Y(c4479i);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: g0 */
    public final void mo5711g0(int i8) {
        mo5707e0(this.f17321D + 1, i8);
    }

    /* renamed from: g1 */
    public final void m7531g1(int i8) {
        C2770w c2770w = this.f17319B;
        if (((Integer) c2770w.f9799o).intValue() != i8) {
            c2770w.f9799o = Integer.valueOf(i8);
            this.f17349y.m9384c(8, new C4476f(i8, 0));
            m7534j1();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: h0 */
    public final int mo5713h0() {
        return -1;
    }

    /* renamed from: h1 */
    public final void m7532h1(float f8) {
        C2770w c2770w = this.f17322E;
        if (((Float) c2770w.f9799o).floatValue() != f8) {
            c2770w.f9799o = Float.valueOf(f8);
            this.f17349y.m9384c(22, new C4475e(0, f8));
            m7534j1();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: i */
    public final void mo5714i(int i8) {
        int i9;
        BasePendingResult basePendingResult;
        if (this.f17325H == null) {
            return;
        }
        m7531g1(i8);
        this.f17349y.m9383b();
        C1305h c1305h = this.f17325H;
        if (i8 != 0) {
            i9 = 2;
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalArgumentException();
                }
                i9 = 1;
            }
        } else {
            i9 = 0;
        }
        c1305h.getClass();
        AbstractC3556s.m6541b();
        if (c1305h.m2776x()) {
            C1311n c1311n = new C1311n(c1305h, i9);
            C1305h.m2753y(c1311n);
            basePendingResult = c1311n;
        } else {
            basePendingResult = C1305h.m2752s();
        }
        InterfaceC3093l c4479i = new C4479i(this, 2);
        this.f17319B.f9798n = c4479i;
        basePendingResult.m11615Y(c4479i);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e6 A[SYNTHETIC] */
    /* renamed from: i1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0888p[] m7533i1(List list) {
        String str;
        String str2;
        int i8 = 1;
        C0888p[] c0888pArr = new C0888p[list.size()];
        int i9 = 0;
        int i10 = 0;
        while (i10 < list.size()) {
            C4662M c4662m = (C4662M) list.get(i10);
            C3343X1 c3343x1 = this.f17340p;
            c3343x1.getClass();
            AbstractC5444k.m9028h(c4662m, "mediaItem");
            c3343x1.f12035a.getClass();
            c4662m.f18121b.getClass();
            C4656H c4656h = c4662m.f18121b;
            if (c4656h.f18071b == null) {
                throw new IllegalArgumentException("The item must specify its mimeType");
            }
            C0884l c0884l = new C0884l(AbstractC4668T.m7737l(c4656h.f18071b) ? 3 : 1);
            C4665P c4665p = c4662m.f18123d;
            CharSequence charSequence = c4665p.f18209a;
            if (charSequence != null) {
                c0884l.m1967c("com.google.android.gms.cast.metadata.TITLE", charSequence.toString());
            }
            CharSequence charSequence2 = c4665p.f18214f;
            if (charSequence2 != null) {
                c0884l.m1967c("com.google.android.gms.cast.metadata.SUBTITLE", charSequence2.toString());
            }
            CharSequence charSequence3 = c4665p.f18210b;
            if (charSequence3 != null) {
                c0884l.m1967c("com.google.android.gms.cast.metadata.ARTIST", charSequence3.toString());
            }
            CharSequence charSequence4 = c4665p.f18212d;
            if (charSequence4 != null) {
                c0884l.m1967c("com.google.android.gms.cast.metadata.ALBUM_ARTIST", charSequence4.toString());
            }
            CharSequence charSequence5 = c4665p.f18211c;
            if (charSequence5 != null) {
                c0884l.m1967c("com.google.android.gms.cast.metadata.ALBUM_TITLE", charSequence5.toString());
            }
            Uri uri = c4665p.f18221m;
            if (uri != null) {
                c0884l.f3168m.add(new C3474a(uri, i9, i9));
            }
            CharSequence charSequence6 = c4665p.f18199A;
            if (charSequence6 != null) {
                c0884l.m1967c("com.google.android.gms.cast.metadata.COMPOSER", charSequence6.toString());
            }
            Bundle bundle = c0884l.f3169n;
            Integer num = c4665p.f18201C;
            if (num != null) {
                int intValue = num.intValue();
                C0884l.m1964d(2, "com.google.android.gms.cast.metadata.DISC_NUMBER");
                bundle.putInt("com.google.android.gms.cast.metadata.DISC_NUMBER", intValue);
            }
            Integer num2 = c4665p.f18222n;
            if (num2 != null) {
                int intValue2 = num2.intValue();
                C0884l.m1964d(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER");
                bundle.putInt("com.google.android.gms.cast.metadata.TRACK_NUMBER", intValue2);
            }
            String uri2 = c4656h.f18070a.toString();
            String str3 = c4662m.f18120a;
            String str4 = str3.equals("") ? uri2 : str3;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("mediaItem", C2967i.m5257y(c4662m));
                JSONObject m5243A = C2967i.m5243A(c4662m);
                if (m5243A != null) {
                    jSONObject.put("exoPlayerConfig", m5243A);
                }
                C0888p m1972a = new C0887o(new MediaInfo(str4, 1, c4656h.f18071b, c0884l, -1L, null, null, jSONObject.toString(), null, null, null, null, -1L, null, uri2, null, null)).m1972a();
                AbstractC5444k.m9027g(m1972a, "toMediaQueueItem(...)");
                MediaInfo mediaInfo = m1972a.f3187m;
                if (mediaInfo == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                C4656H c4656h2 = c4662m.f18121b;
                Iterable iterable = c4656h2 != null ? c4656h2.f18076g : null;
                if (iterable == null) {
                    iterable = C1157z.f3959m;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    C4661L c4661l = (C4661L) obj;
                    AbstractC5444k.m9025e(c4661l);
                    if (AbstractC1147p.m2294F0(AbstractC1130L.m2244W("http", "https"), c4661l.f18106a.getScheme()) && AbstractC1147p.m2294F0(C3343X1.f12034b, c4661l.f18107b)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
                int size = arrayList.size();
                int i11 = 0;
                int i12 = 0;
                while (i12 < size) {
                    Object obj2 = arrayList.get(i12);
                    i12 += i8;
                    int i13 = i11 + 1;
                    if (i11 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C4661L c4661l2 = (C4661L) obj2;
                    AbstractC5444k.m9025e(c4661l2);
                    C0888p[] c0888pArr2 = c0888pArr;
                    long j8 = i11 + 1;
                    String str5 = c4661l2.f18111f;
                    String str6 = c4661l2.f18108c;
                    if (str5 == null) {
                        if (str6 == null) {
                            str5 = "Subtitles";
                        } else {
                            str = str6;
                            String uri3 = c4661l2.f18106a.toString();
                            str2 = c4661l2.f18107b;
                            if (str2 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            if (str6 == null) {
                                str6 = "und";
                            }
                            arrayList2.add(new MediaTrack(j8, 1, uri3, str2, str, str6, 1, null, null));
                            i11 = i13;
                            c0888pArr = c0888pArr2;
                            i8 = 1;
                        }
                    }
                    str = str5;
                    String uri32 = c4661l2.f18106a.toString();
                    str2 = c4661l2.f18107b;
                    if (str2 != null) {
                    }
                }
                C0888p[] c0888pArr3 = c0888pArr;
                if (!arrayList2.isEmpty()) {
                    String m11605b = mediaInfo.m11605b();
                    int i14 = mediaInfo.f26649n;
                    int i15 = -1;
                    if (i14 < -1 || i14 > 2) {
                        throw new IllegalArgumentException("invalid stream type");
                    }
                    String str7 = mediaInfo.f26650o;
                    if (str7 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    String str8 = mediaInfo.f26644A;
                    if (str8 == null) {
                        str8 = mediaInfo.m11605b();
                    }
                    String str9 = str8;
                    JSONObject jSONObject2 = mediaInfo.f26647D;
                    C0887o c0887o = new C0887o(new MediaInfo(m11605b, i14, str7, mediaInfo.f26651p, -1L, arrayList2, null, jSONObject2 == null ? null : jSONObject2.toString(), null, null, null, null, -1L, null, str9, null, null));
                    int size2 = arrayList.size();
                    int i16 = 0;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= size2) {
                            break;
                        }
                        Object obj3 = arrayList.get(i17);
                        i17++;
                        if ((((C4661L) obj3).f18109d & 1) != 0) {
                            i15 = i16;
                            break;
                        }
                        i16++;
                    }
                    Integer valueOf = i15 >= 0 ? Integer.valueOf(i15) : null;
                    if (valueOf != null) {
                        c0887o.f3186a.f3196v.f3186a.f3193s = new long[]{((MediaTrack) arrayList2.get(valueOf.intValue())).f26662m};
                    }
                    m1972a = c0887o.m1972a();
                    AbstractC5444k.m9027g(m1972a, "build(...)");
                }
                c0888pArr3[i10] = m1972a;
                i10++;
                c0888pArr = c0888pArr3;
                i8 = 1;
                i9 = 0;
            } catch (JSONException e3) {
                throw new RuntimeException(e3);
            }
        }
        return c0888pArr;
    }

    /* renamed from: j1 */
    public final void m7534j1() {
        C0890r m2757d;
        C0890r m2757d2;
        C4676a0 c4676a0 = this.f17328K;
        C4676a0 m9315u = AbstractC5617G.m9315u(this, f17316Y);
        C0320d c0320d = new C0320d(5);
        c0320d.m813b(m9315u.f18287a);
        C1305h c1305h = this.f17325H;
        if ((c1305h == null || (m2757d2 = c1305h.m2757d()) == null || (m2757d2.f3215t & 4) == 0) ? false : true) {
            c0320d.m812a(22);
        }
        C1305h c1305h2 = this.f17325H;
        if ((c1305h2 == null || (m2757d = c1305h2.m2757d()) == null || (4 & m2757d.f3215t) == 0) ? false : true) {
            c0320d.m812a(24);
        }
        C4676a0 c4676a02 = new C4676a0(c0320d.m815d());
        this.f17328K = c4676a02;
        if (c4676a02.equals(c4676a0)) {
            return;
        }
        this.f17349y.m9384c(13, new C4471a(this, 5));
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: k */
    public final C4673Y mo5718k() {
        return (C4673Y) this.f17323F.f9799o;
    }

    /* renamed from: k1 */
    public final void m7535k1() {
        double d8;
        boolean z8;
        C1096d c1096d = this.f17324G;
        if (c1096d != null) {
            AbstractC3556s.m6541b();
            C0872H c0872h = c1096d.f3895i;
            if (c0872h == null || !c0872h.m1960j()) {
                d8 = 0.0d;
            } else {
                c0872h.m1957g();
                d8 = c0872h.f3095u;
            }
            int intValue = ((Integer) f17314W.clamp(Integer.valueOf((int) Math.round(d8 * 20.0d)))).intValue();
            C1096d c1096d2 = this.f17324G;
            c1096d2.getClass();
            AbstractC3556s.m6541b();
            C0872H c0872h2 = c1096d2.f3895i;
            if (c0872h2 != null && c0872h2.m1960j()) {
                c0872h2.m1957g();
                if (c0872h2.f3096v) {
                    z8 = true;
                    m7528d1(intValue, z8);
                }
            }
            z8 = false;
            m7528d1(intValue, z8);
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: l0 */
    public final void mo5721l0(int i8, int i9, int i10) {
        C4704o0 c4704o0;
        int i11 = 0;
        AbstractC3489c.m6489z(i8 >= 0 && i8 <= i9 && i10 >= 0);
        int length = this.f17326I.f17360g.length;
        int min = Math.min(i9, length);
        int i12 = min - i8;
        int min2 = Math.min(i10, length - i12);
        if (i8 >= length || i8 == min || i8 == min2) {
            return;
        }
        int[] iArr = new int[i12];
        int i13 = 0;
        while (true) {
            c4704o0 = (C4704o0) this.f11719n;
            if (i13 >= i12) {
                break;
            }
            this.f17326I.mo40m(i13 + i8, c4704o0, 0L);
            iArr[i13] = ((Integer) c4704o0.f18426a).intValue();
            i13++;
        }
        if (this.f17325H == null || m7526b1() == null) {
            return;
        }
        if (i8 < min2) {
            min2 += i12;
        }
        C4483m c4483m = this.f17326I;
        if (min2 < c4483m.f17360g.length) {
            c4483m.mo40m(min2, c4704o0, 0L);
            i11 = ((Integer) c4704o0.f18426a).intValue();
        }
        C1305h c1305h = this.f17325H;
        c1305h.getClass();
        AbstractC3556s.m6541b();
        if (c1305h.m2776x()) {
            C1305h.m2753y(new C1309l(c1305h, iArr, i11, 1));
        } else {
            C1305h.m2752s();
        }
    }

    /* renamed from: l1 */
    public final void m7536l1() {
        Object obj;
        Object obj2;
        boolean z8;
        int i8 = 4;
        int i9 = 2;
        boolean z9 = false;
        if (this.f17325H == null) {
            return;
        }
        int i10 = this.f17330M;
        C4665P c4665p = this.f17336S;
        boolean m7797p = this.f17326I.m7797p();
        C4700m0 c4700m0 = this.f17345u;
        if (m7797p) {
            obj = null;
        } else {
            this.f17326I.mo38f(i10, c4700m0, true);
            obj = c4700m0.f18396b;
        }
        m7538n1(null);
        m7535k1();
        m7539o1(null);
        m7541q1(null);
        m7537m1(null);
        boolean m7540p1 = m7540p1();
        C4483m c4483m = this.f17326I;
        this.f17330M = m7524Z0(this.f17325H, c4483m);
        C4662M mo5676O0 = mo5676O0();
        this.f17336S = mo5676O0 != null ? mo5676O0.f18123d : C4665P.f18163K;
        if (c4483m.m7797p()) {
            obj2 = null;
        } else {
            c4483m.mo38f(this.f17330M, c4700m0, true);
            obj2 = c4700m0.f18396b;
        }
        C5637t c5637t = this.f17349y;
        if (!m7540p1 && !Objects.equals(obj, obj2) && this.f17332O == 0) {
            c4483m.mo38f(i10, c4700m0, true);
            C4704o0 c4704o0 = (C4704o0) this.f11719n;
            c4483m.m7796n(i10, c4704o0);
            long m9307m0 = AbstractC5617G.m9307m0(c4704o0.f18438m);
            Object obj3 = c4704o0.f18426a;
            int i11 = c4700m0.f18397c;
            C4682d0 c4682d0 = new C4682d0(obj3, i11, c4704o0.f18428c, c4700m0.f18396b, i11, m9307m0, m9307m0, -1, -1);
            c4483m.mo38f(this.f17330M, c4700m0, true);
            c4483m.m7796n(this.f17330M, c4704o0);
            Object obj4 = c4704o0.f18426a;
            int i12 = c4700m0.f18397c;
            c5637t.m9384c(11, new C4473c(0, c4682d0, new C4682d0(obj4, i12, c4704o0.f18428c, c4700m0.f18396b, i12, AbstractC5617G.m9307m0(c4704o0.f18437l), AbstractC5617G.m9307m0(c4704o0.f18437l), -1, -1)));
            c5637t.m9384c(1, new C4471a(this, i9));
        }
        if (this.f17325H != null) {
            C0890r m7526b1 = m7526b1();
            MediaInfo mediaInfo = m7526b1 != null ? m7526b1.f3208m : null;
            ArrayList arrayList = mediaInfo != null ? mediaInfo.f26653r : null;
            if (arrayList == null || arrayList.isEmpty()) {
                C4722x0 c4722x0 = C4722x0.f18706b;
                z9 = !c4722x0.equals(this.f17327J);
                this.f17327J = c4722x0;
            } else {
                long[] jArr = m7526b1.f3218w;
                if (jArr == null) {
                    jArr = f17317Z;
                }
                C4720w0[] c4720w0Arr = new C4720w0[arrayList.size()];
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    MediaTrack mediaTrack = (MediaTrack) arrayList.get(i13);
                    String num = Integer.toString(i13);
                    C4709r c4709r = new C4709r();
                    c4709r.f18468a = mediaTrack.f26664o;
                    c4709r.f18479l = AbstractC4668T.m7742q(mediaTrack.f26665p);
                    c4709r.f18471d = mediaTrack.f26667r;
                    C4708q0 c4708q0 = new C4708q0(num, new C4711s(c4709r));
                    int[] iArr = {i8};
                    int length = jArr.length;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= length) {
                            z8 = false;
                            break;
                        } else {
                            if (jArr[i14] == mediaTrack.f26662m) {
                                z8 = true;
                                break;
                            }
                            i14++;
                        }
                    }
                    c4720w0Arr[i13] = new C4720w0(c4708q0, false, iArr, new boolean[]{z8});
                    i13++;
                    i8 = 4;
                }
                C4722x0 c4722x02 = new C4722x0(AbstractC8318Q.m13923q(c4720w0Arr));
                if (!c4722x02.equals(this.f17327J)) {
                    this.f17327J = c4722x02;
                    z9 = true;
                }
            }
        }
        if (z9) {
            c5637t.m9384c(2, new C4471a(this, 3));
        }
        if (!c4665p.equals(this.f17336S)) {
            c5637t.m9384c(14, new C4471a(this, 4));
        }
        m7534j1();
        c5637t.m9383b();
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: m */
    public final void mo5722m(List list, int i8, long j8) {
        int i9;
        int intValue = ((Integer) this.f17319B.f9799o).intValue();
        if (this.f17325H == null || list.isEmpty()) {
            return;
        }
        if (j8 == -9223372036854775807L) {
            j8 = 0;
        }
        if (i8 == -1) {
            i8 = mo5699a0();
            j8 = mo5670L0();
        }
        long j9 = j8;
        if (!this.f17326I.m7797p()) {
            this.f17335R = m7525a1();
        }
        C0888p[] m7533i1 = m7533i1(list);
        C6062z c6062z = this.f17344t;
        ((HashMap) c6062z.f24123p).clear();
        c6062z.m10083Q(list, m7533i1);
        C1305h c1305h = this.f17325H;
        int min = Math.min(i8, list.size() - 1);
        if (intValue == 0) {
            i9 = 0;
        } else if (intValue == 1) {
            i9 = 2;
        } else {
            if (intValue != 2) {
                throw new IllegalArgumentException();
            }
            i9 = 1;
        }
        c1305h.getClass();
        AbstractC3556s.m6541b();
        if (c1305h.m2776x()) {
            C1305h.m2753y(new C1308k(c1305h, m7533i1, min, i9, j9));
        } else {
            C1305h.m2752s();
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: m0 */
    public final int mo5723m0() {
        return 0;
    }

    /* renamed from: m1 */
    public final void m7537m1(C4479i c4479i) {
        C2770w c2770w = this.f17323F;
        if (((InterfaceC3093l) c2770w.f9798n) == c4479i) {
            C0890r m2757d = this.f17325H.m2757d();
            float f8 = m2757d != null ? (float) m2757d.f3211p : C4673Y.f18255d.f18258a;
            if (f8 > 0.0f) {
                m7529e1(new C4673Y(f8));
            }
            c2770w.f9798n = null;
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: n */
    public final C4672X mo5724n() {
        return null;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: n0 */
    public final void mo5725n0(int i8, int i9, List list) {
        AbstractC3489c.m6489z(i8 >= 0 && i8 <= i9);
        int length = this.f17326I.f17360g.length;
        if (i8 > length) {
            return;
        }
        int min = Math.min(i9, length);
        mo5648A(min, list);
        mo5649A0(i8, min);
    }

    /* renamed from: n1 */
    public final void m7538n1(C4479i c4479i) {
        C2770w c2770w = this.f17318A;
        boolean booleanValue = ((Boolean) c2770w.f9799o).booleanValue();
        int i8 = 1;
        if (((InterfaceC3093l) c2770w.f9798n) == c4479i) {
            booleanValue = !this.f17325H.m2764k();
            c2770w.f9798n = null;
        }
        int i9 = booleanValue != ((Boolean) c2770w.f9799o).booleanValue() ? 4 : 1;
        int m2758e = this.f17325H.m2758e();
        if (m2758e == 2 || m2758e == 3) {
            i8 = 3;
        } else if (m2758e == 4 || m2758e == 5) {
            i8 = 2;
        }
        m7530f1(i9, i8, booleanValue);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: o */
    public final int mo5726o() {
        return this.f17321D;
    }

    /* renamed from: o1 */
    public final void m7539o1(C4479i c4479i) {
        int i8;
        C2770w c2770w = this.f17319B;
        if (((InterfaceC3093l) c2770w.f9798n) == c4479i) {
            C0890r m2757d = this.f17325H.m2757d();
            int i9 = 0;
            if (m2757d != null && (i8 = m2757d.f3199B) != 0) {
                i9 = 2;
                if (i8 != 1) {
                    if (i8 == 2) {
                        i9 = 1;
                    } else if (i8 != 3) {
                        throw new IllegalStateException();
                    }
                }
            }
            m7531g1(i9);
            c2770w.f9798n = null;
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: p */
    public final void mo5728p(boolean z8) {
        C1306i c1306i;
        BasePendingResult m2752s;
        if (this.f17325H == null) {
            return;
        }
        m7530f1(1, this.f17329L, z8);
        this.f17349y.m9383b();
        if (z8) {
            C1305h c1305h = this.f17325H;
            c1305h.getClass();
            AbstractC3556s.m6541b();
            if (c1305h.m2776x()) {
                c1306i = new C1306i(c1305h, 6);
                C1305h.m2753y(c1306i);
                m2752s = c1306i;
            } else {
                m2752s = C1305h.m2752s();
            }
        } else {
            C1305h c1305h2 = this.f17325H;
            c1305h2.getClass();
            AbstractC3556s.m6541b();
            if (c1305h2.m2776x()) {
                c1306i = new C1306i(c1305h2, 4);
                C1305h.m2753y(c1306i);
                m2752s = c1306i;
            } else {
                m2752s = C1305h.m2752s();
            }
        }
        C4479i c4479i = new C4479i(this, 0);
        this.f17318A.f9798n = c4479i;
        m2752s.m11615Y(c4479i);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01cf A[Catch: JSONException -> 0x01d6, TryCatch #1 {JSONException -> 0x01d6, blocks: (B:75:0x01a5, B:77:0x01cf, B:78:0x01d9, B:80:0x01df, B:81:0x01e6), top: B:74:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01df A[Catch: JSONException -> 0x01d6, TryCatch #1 {JSONException -> 0x01d6, blocks: (B:75:0x01a5, B:77:0x01cf, B:78:0x01d9, B:80:0x01df, B:81:0x01e6), top: B:74:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f2  */
    /* renamed from: p1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m7540p1() {
        C4483m c4483m;
        boolean z8;
        C1300c c1300c;
        MediaInfo mediaInfo;
        ArrayList arrayList;
        C6062z c6062z;
        JSONObject jSONObject;
        MediaInfo mediaInfo2;
        C4662M c4662m;
        Set set;
        C4483m c4483m2 = this.f17326I;
        int i8 = this.f17330M;
        if (m7526b1() != null) {
            C6062z c6062z2 = this.f17344t;
            C1305h c1305h = this.f17325H;
            c6062z2.getClass();
            synchronized (c1305h.f4507a) {
                AbstractC3556s.m6541b();
                c1300c = c1305h.f4511e;
            }
            c1300c.getClass();
            AbstractC3556s.m6541b();
            int[] m3975f = AbstractC1929a.m3975f((ArrayList) c1300c.f4447d);
            if (m3975f.length > 0) {
                HashSet hashSet = new HashSet(m3975f.length * 2);
                for (int i9 : m3975f) {
                    hashSet.add(Integer.valueOf(i9));
                }
                int i10 = 0;
                while (true) {
                    SparseArray sparseArray = (SparseArray) c6062z2.f24121n;
                    if (i10 >= sparseArray.size()) {
                        break;
                    }
                    if (hashSet.contains(Integer.valueOf(sparseArray.keyAt(i10)))) {
                        i10++;
                    } else {
                        ((HashMap) c6062z2.f24123p).remove(((C4482l) sparseArray.valueAt(i10)).f17356e);
                        sparseArray.removeAt(i10);
                    }
                }
            }
            C0890r m2757d = c1305h.m2757d();
            if (m2757d == null || (mediaInfo = m2757d.f3208m) == null) {
                c4483m = C4483m.f17357k;
            } else {
                int i11 = m2757d.f3210o;
                String m11605b = mediaInfo.m11605b();
                C4662M c4662m2 = (C4662M) ((HashMap) c6062z2.f24123p).get(m11605b);
                if (c4662m2 == null) {
                    c4662m2 = C4662M.f18113g;
                }
                c6062z2.m10095f0(i11, c4662m2, m2757d.f3208m, m11605b, -9223372036854775807L);
                ArrayList arrayList2 = m2757d.f3200C;
                int size = arrayList2.size();
                int i12 = 0;
                while (i12 < size) {
                    int i13 = i12 + 1;
                    C0888p c0888p = (C0888p) arrayList2.get(i12);
                    long j8 = (long) (c0888p.f3190p * 1000000.0d);
                    MediaInfo mediaInfo3 = c0888p.f3187m;
                    String m11605b2 = mediaInfo3 != null ? mediaInfo3.m11605b() : "UNKNOWN_CONTENT_ID";
                    C4662M c4662m3 = (C4662M) ((HashMap) c6062z2.f24123p).get(m11605b2);
                    int i14 = size;
                    int i15 = c0888p.f3188n;
                    if (c4662m3 != null) {
                        arrayList = arrayList2;
                    } else {
                        ((C3343X1) c6062z2.f24122o).f12035a.getClass();
                        MediaInfo mediaInfo4 = c0888p.f3187m;
                        mediaInfo4.getClass();
                        C4664O c4664o = new C4664O();
                        C0884l c0884l = mediaInfo4.f26651p;
                        try {
                            if (c0884l != null) {
                                Bundle bundle = c0884l.f3169n;
                                arrayList = arrayList2;
                                if (bundle.containsKey("com.google.android.gms.cast.metadata.TITLE")) {
                                    c4664o.f18137a = c0884l.m1966b("com.google.android.gms.cast.metadata.TITLE");
                                }
                                if (bundle.containsKey("com.google.android.gms.cast.metadata.SUBTITLE")) {
                                    c4664o.f18142f = c0884l.m1966b("com.google.android.gms.cast.metadata.SUBTITLE");
                                }
                                if (bundle.containsKey("com.google.android.gms.cast.metadata.ARTIST")) {
                                    c4664o.f18138b = c0884l.m1966b("com.google.android.gms.cast.metadata.ARTIST");
                                }
                                if (bundle.containsKey("com.google.android.gms.cast.metadata.ALBUM_ARTIST")) {
                                    c4664o.f18140d = c0884l.m1966b("com.google.android.gms.cast.metadata.ALBUM_ARTIST");
                                }
                                if (bundle.containsKey("com.google.android.gms.cast.metadata.ALBUM_TITLE")) {
                                    c4664o.f18139c = c0884l.m1966b("com.google.android.gms.cast.metadata.ALBUM_TITLE");
                                }
                                ArrayList arrayList3 = c0884l.f3168m;
                                if (arrayList3.isEmpty()) {
                                    c6062z = c6062z2;
                                } else {
                                    c6062z = c6062z2;
                                    c4664o.f18149m = ((C3474a) arrayList3.get(0)).f12586n;
                                }
                                if (bundle.containsKey("com.google.android.gms.cast.metadata.COMPOSER")) {
                                    c4664o.f18162z = c0884l.m1966b("com.google.android.gms.cast.metadata.COMPOSER");
                                }
                                if (bundle.containsKey("com.google.android.gms.cast.metadata.DISC_NUMBER")) {
                                    C0884l.m1964d(2, "com.google.android.gms.cast.metadata.DISC_NUMBER");
                                    c4664o.f18129B = Integer.valueOf(bundle.getInt("com.google.android.gms.cast.metadata.DISC_NUMBER"));
                                }
                                if (bundle.containsKey("com.google.android.gms.cast.metadata.TRACK_NUMBER")) {
                                    C0884l.m1964d(2, "com.google.android.gms.cast.metadata.TRACK_NUMBER");
                                    c4664o.f18150n = Integer.valueOf(bundle.getInt("com.google.android.gms.cast.metadata.TRACK_NUMBER"));
                                    JSONObject jSONObject2 = mediaInfo4.f26647D;
                                    jSONObject2.getClass();
                                    C4665P c4665p = new C4665P(c4664o);
                                    jSONObject = jSONObject2.getJSONObject("mediaItem");
                                    C1300c c1300c2 = new C1300c();
                                    c1300c2.f4446c = Uri.parse(jSONObject.getString("uri"));
                                    String string = jSONObject.getString("mediaId");
                                    string.getClass();
                                    c1300c2.f4445b = string;
                                    c1300c2.f4454k = c4665p;
                                    if (jSONObject.has("mimeType")) {
                                        c1300c2.f4447d = jSONObject.getString("mimeType");
                                    }
                                    if (jSONObject.has("drmConfiguration")) {
                                        C2967i.m5245G(jSONObject.getJSONObject("drmConfiguration"), c1300c2);
                                    }
                                    C4662M m2680a = c1300c2.m2680a();
                                    mediaInfo2 = c0888p.f3187m;
                                    if (mediaInfo2 != null) {
                                        c4662m = m2680a;
                                    } else {
                                        long[] jArr = c0888p.f3193s;
                                        Set set2 = C1120B.f3914m;
                                        if (jArr != null) {
                                            int length = jArr.length;
                                            if (length == 0) {
                                                c4662m = m2680a;
                                                set = set2;
                                            } else if (length != 1) {
                                                set = new LinkedHashSet(AbstractC1125G.m2224c0(jArr.length));
                                                int length2 = jArr.length;
                                                int i16 = 0;
                                                while (i16 < length2) {
                                                    set.add(Long.valueOf(jArr[i16]));
                                                    i16++;
                                                    m2680a = m2680a;
                                                }
                                                c4662m = m2680a;
                                            } else {
                                                c4662m = m2680a;
                                                set = AbstractC12295c.m19518M(Long.valueOf(jArr[0]));
                                            }
                                        } else {
                                            c4662m = m2680a;
                                            set = null;
                                        }
                                        if (set != null) {
                                            set2 = set;
                                        }
                                        Iterable iterable = mediaInfo2.f26653r;
                                        if (iterable == null) {
                                            iterable = C1157z.f3959m;
                                        }
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj : iterable) {
                                            MediaTrack mediaTrack = (MediaTrack) obj;
                                            if (mediaTrack.f26663n == 1 && mediaTrack.f26664o != null) {
                                                arrayList4.add(obj);
                                            }
                                        }
                                        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(arrayList4, 10));
                                        int size2 = arrayList4.size();
                                        int i17 = 0;
                                        while (i17 < size2) {
                                            Object obj2 = arrayList4.get(i17);
                                            i17++;
                                            MediaTrack mediaTrack2 = (MediaTrack) obj2;
                                            ArrayList arrayList6 = arrayList4;
                                            String str = mediaTrack2.f26664o;
                                            AbstractC5444k.m9025e(str);
                                            C4660K c4660k = new C4660K(Uri.parse(str));
                                            String str2 = mediaTrack2.f26665p;
                                            if (str2 == null) {
                                                str2 = "text/vtt";
                                            }
                                            c4660k.f18093b = AbstractC4668T.m7742q(str2);
                                            c4660k.f18094c = mediaTrack2.f26667r;
                                            c4660k.f18097f = mediaTrack2.f26666q;
                                            int i18 = size2;
                                            if (set2.contains(Long.valueOf(mediaTrack2.f26662m))) {
                                                c4660k.f18095d = 1;
                                            }
                                            arrayList5.add(new C4661L(c4660k));
                                            arrayList4 = arrayList6;
                                            size2 = i18;
                                        }
                                        if (!arrayList5.isEmpty()) {
                                            C1300c m7714a = c4662m.m7714a();
                                            m7714a.f4452i = AbstractC8318Q.m13922p(arrayList5);
                                            c4662m3 = m7714a.m2680a();
                                            c6062z2 = c6062z;
                                        }
                                    }
                                    c4662m3 = c4662m;
                                    c6062z2 = c6062z;
                                }
                            } else {
                                arrayList = arrayList2;
                                c6062z = c6062z2;
                            }
                            jSONObject = jSONObject2.getJSONObject("mediaItem");
                            C1300c c1300c22 = new C1300c();
                            c1300c22.f4446c = Uri.parse(jSONObject.getString("uri"));
                            String string2 = jSONObject.getString("mediaId");
                            string2.getClass();
                            c1300c22.f4445b = string2;
                            c1300c22.f4454k = c4665p;
                            if (jSONObject.has("mimeType")) {
                            }
                            if (jSONObject.has("drmConfiguration")) {
                            }
                            C4662M m2680a2 = c1300c22.m2680a();
                            mediaInfo2 = c0888p.f3187m;
                            if (mediaInfo2 != null) {
                            }
                            c4662m3 = c4662m;
                            c6062z2 = c6062z;
                        } catch (JSONException e3) {
                            throw new RuntimeException(e3);
                        }
                        JSONObject jSONObject22 = mediaInfo4.f26647D;
                        jSONObject22.getClass();
                        C4665P c4665p2 = new C4665P(c4664o);
                    }
                    c6062z2.m10095f0(i15, c4662m3, mediaInfo3, m11605b2, j8);
                    i12 = i13;
                    size = i14;
                    arrayList2 = arrayList;
                }
                c4483m = new C4483m(m3975f, (SparseArray) c6062z2.f24121n);
            }
        } else {
            c4483m = C4483m.f17357k;
        }
        this.f17326I = c4483m;
        boolean equals = c4483m2.equals(c4483m);
        if (!equals) {
            this.f17330M = m7524Z0(this.f17325H, this.f17326I);
        }
        if (equals) {
            return false;
        }
        this.f17349y.m9384c(0, new C0070g0(4, this.f17326I));
        C4483m c4483m3 = this.f17326I;
        if (c4483m2.m7797p()) {
            z8 = false;
        } else {
            C4700m0 c4700m0 = this.f17345u;
            c4483m2.mo38f(i8, c4700m0, true);
            Object obj3 = c4700m0.f18396b;
            String str3 = AbstractC5617G.f22445a;
            z8 = c4483m3.mo37b(obj3) == -1;
        }
        if (z8) {
            C4682d0 c4682d0 = this.f17335R;
            if (c4682d0 != null) {
                this.f17335R = null;
            } else {
                c4483m2.mo38f(i8, this.f17345u, true);
                c4483m2.m7796n(this.f17345u.f18397c, (C4704o0) this.f11719n);
                C4704o0 c4704o0 = (C4704o0) this.f11719n;
                Object obj4 = c4704o0.f18426a;
                C4700m0 c4700m02 = this.f17345u;
                int i19 = c4700m02.f18397c;
                c4682d0 = new C4682d0(obj4, i19, c4704o0.f18428c, c4700m02.f18396b, i19, mo5670L0(), mo5670L0(), -1, -1);
            }
            this.f17349y.m9384c(11, new C4473c(1, c4682d0, m7525a1()));
        }
        boolean z9 = c4483m3.m7797p() != c4483m2.m7797p() || z8;
        if (z9) {
            this.f17349y.m9384c(1, new C4471a(this, 7));
        }
        m7534j1();
        return z9;
    }

    /* renamed from: q1 */
    public final void m7541q1(C4479i c4479i) {
        C2770w c2770w = this.f17322E;
        if (((InterfaceC3093l) c2770w.f9798n) == c4479i) {
            C0890r m2757d = this.f17325H.m2757d();
            m7532h1(((Float) f17315X.clamp(Float.valueOf(m2757d == null ? 1.0f : (float) m2757d.f3216u))).floatValue());
            c2770w.f9798n = null;
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: r */
    public final boolean mo5732r() {
        return false;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: r0 */
    public final AbstractC4706p0 mo5733r0() {
        return this.f17326I;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: s0 */
    public final boolean mo5735s0() {
        return this.f17320C;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    public final void stop() {
        this.f17329L = 1;
        C1305h c1305h = this.f17325H;
        if (c1305h != null) {
            AbstractC3556s.m6541b();
            if (c1305h.m2776x()) {
                C1305h.m2753y(new C1306i(c1305h, 5));
            } else {
                C1305h.m2752s();
            }
        }
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: t */
    public final long mo5736t() {
        return this.f17342r;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: t0 */
    public final void mo5737t0(C4665P c4665p) {
        if (c4665p.equals(this.f17337T)) {
            return;
        }
        this.f17337T = c4665p;
        this.f17349y.m9387f(15, new C4471a(this, 6));
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: u */
    public final void mo5738u(InterfaceC4680c0 interfaceC4680c0) {
        this.f17349y.m9386e(interfaceC4680c0);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: w0 */
    public final void mo5743w0() {
        mo5711g0(0);
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: x0 */
    public final boolean mo5745x0() {
        return false;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: y */
    public final long mo5746y() {
        long mo5670L0 = mo5670L0();
        long mo5670L02 = mo5670L0();
        if (mo5670L0 == -9223372036854775807L || mo5670L02 == -9223372036854775807L) {
            return 0L;
        }
        return mo5670L0 - mo5670L02;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: y0 */
    public final C4718v0 mo5747y0() {
        return C4718v0.f18622F;
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: c */
    public final void mo5702c() {
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: F */
    public final void mo5657F(boolean z8) {
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: F0 */
    public final void mo5658F0(TextureView textureView) {
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: S */
    public final void mo5683S(TextureView textureView) {
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: i0 */
    public final void mo5715i0(SurfaceView surfaceView) {
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: j0 */
    public final void mo5717j0(SurfaceView surfaceView) {
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: p0 */
    public final void mo5729p0(C4718v0 c4718v0) {
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: q */
    public final void mo5730q(Surface surface) {
    }

    @Override // p123O2.AbstractC3243d, p172U1.InterfaceC4684e0
    /* renamed from: Y */
    public final void mo5695Y(C4681d c4681d, boolean z8) {
    }
}
