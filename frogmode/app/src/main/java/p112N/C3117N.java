package p112N;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.view.ActionMode;
import java.util.ArrayList;
import org.chromium.net.UrlRequest;
import p003A2.C0061c;
import p020C2.C0445e;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1148q;
import p058G5.AbstractC1302e;
import p068H7.C1497g;
import p070I0.C1595d0;
import p070I0.C1605g1;
import p070I0.C1606h;
import p070I0.C1660z;
import p070I0.InterfaceC1602f1;
import p070I0.InterfaceC1640s0;
import p078J.AbstractC1842Y0;
import p078J.C1808H;
import p078J.C1825P0;
import p078J.C1840X0;
import p078J.C1860h0;
import p078J.EnumC1837W;
import p087K0.ActionModeCallbackC1974b;
import p087K0.C1973a;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p137Q0.C3620a;
import p137Q0.C3622c;
import p137Q0.C3625f;
import p137Q0.C3634o;
import p137Q0.C3637r;
import p146R0.C3721A;
import p153R7.AbstractC4002a;
import p176U5.AbstractC4802a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p189W0.C5176B;
import p189W0.C5185K;
import p189W0.C5208v;
import p189W0.InterfaceC5186L;
import p189W0.InterfaceC5207u;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p300i5.AbstractC7972S3;
import p333m0.AbstractC10102f;
import p342n0.C10257p;
import p350o0.C10333c;
import p350o0.C10334d;
import p425x0.C11885b;
import p425x0.InterfaceC11884a;

/* renamed from: N.N */
/* loaded from: classes3.dex */
public final class C3117N {

    /* renamed from: a */
    public final C1840X0 f11160a;

    /* renamed from: b */
    public InterfaceC5207u f11161b = AbstractC1842Y0.f6591a;

    /* renamed from: c */
    public AbstractC5445l f11162c = C3105B.f11123q;

    /* renamed from: d */
    public C1860h0 f11163d;

    /* renamed from: e */
    public final C5136g0 f11164e;

    /* renamed from: f */
    public InterfaceC5186L f11165f;

    /* renamed from: g */
    public InterfaceC1640s0 f11166g;

    /* renamed from: h */
    public InterfaceC1602f1 f11167h;

    /* renamed from: i */
    public InterfaceC11884a f11168i;

    /* renamed from: j */
    public C10257p f11169j;

    /* renamed from: k */
    public final C5136g0 f11170k;

    /* renamed from: l */
    public final C5136g0 f11171l;

    /* renamed from: m */
    public long f11172m;

    /* renamed from: n */
    public Integer f11173n;

    /* renamed from: o */
    public long f11174o;

    /* renamed from: p */
    public final C5136g0 f11175p;

    /* renamed from: q */
    public final C5136g0 f11176q;

    /* renamed from: r */
    public int f11177r;

    /* renamed from: s */
    public C5176B f11178s;

    /* renamed from: t */
    public C3113J f11179t;

    /* renamed from: u */
    public final C3115L f11180u;

    /* renamed from: v */
    public final C0445e f11181v;

    public C3117N(C1840X0 c1840x0) {
        this.f11160a = c1840x0;
        C5176B c5176b = new C5176B((String) null, 0L, 7);
        C5112U c5112u = C5112U.f20651r;
        this.f11164e = AbstractC5157r.m8564S(c5176b, c5112u);
        this.f11165f = C5185K.f20900a;
        Boolean bool = Boolean.TRUE;
        this.f11170k = AbstractC5157r.m8564S(bool, c5112u);
        this.f11171l = AbstractC5157r.m8564S(bool, c5112u);
        this.f11172m = 0L;
        this.f11174o = 0L;
        this.f11175p = AbstractC5157r.m8564S(null, c5112u);
        this.f11176q = AbstractC5157r.m8564S(null, c5112u);
        this.f11177r = -1;
        this.f11178s = new C5176B((String) null, 0L, 7);
        this.f11180u = new C3115L(this, 1);
        this.f11181v = new C0445e(18, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x012e, code lost:
    
        if (r4.f11246b == r2.f11246b) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0157, code lost:
    
        r6 = ((p137Q0.C3613I) r5.f11244e).f13105a.f13095a.f13147m;
        r7 = (p112N.C3141o) r13.f11145o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0165, code lost:
    
        if (r7 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x016b, code lost:
    
        if (r6.length() != 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x016f, code lost:
    
        r6 = ((p137Q0.C3613I) r5.f11244e).f13105a.f13095a.f13147m;
        r8 = r6.length();
        r10 = r13.f11144n;
        r11 = r5.f11241b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0182, code lost:
    
        if (r11 != 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0184, code lost:
    
        r6 = p078J.AbstractC1852d0.m3907j(0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0189, code lost:
    
        if (r10 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x018b, code lost:
    
        r2 = p112N.C3141o.m5534a(r3, p176U5.AbstractC4802a.m7935f(r4, r5, r6), null, true, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0197, code lost:
    
        r2 = p112N.C3141o.m5534a(r3, null, p176U5.AbstractC4802a.m7935f(r2, r5, r6), false, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01a6, code lost:
    
        if (r11 != r8) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01a8, code lost:
    
        r6 = p078J.AbstractC1852d0.m3910m(r8, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01ac, code lost:
    
        if (r10 == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01ae, code lost:
    
        r2 = p112N.C3141o.m5534a(r3, p176U5.AbstractC4802a.m7935f(r4, r5, r6), null, false, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x01b7, code lost:
    
        r2 = p112N.C3141o.m5534a(r3, null, p176U5.AbstractC4802a.m7935f(r2, r5, r6), true, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01c2, code lost:
    
        if (r7.f11250c != true) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x01c4, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01c9, code lost:
    
        if ((r10 ^ r7) == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01cb, code lost:
    
        r6 = p078J.AbstractC1852d0.m3910m(r11, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01d4, code lost:
    
        if (r10 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01d6, code lost:
    
        r2 = p112N.C3141o.m5534a(r3, p176U5.AbstractC4802a.m7935f(r4, r5, r6), null, r7, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01e0, code lost:
    
        r2 = p112N.C3141o.m5534a(r3, null, p176U5.AbstractC4802a.m7935f(r2, r5, r6), r7, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01d0, code lost:
    
        r6 = p078J.AbstractC1852d0.m3907j(r11, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x01c6, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0153, code lost:
    
        if (((p137Q0.C3613I) r5.f11244e).f13105a.f13095a.f13147m.length() != (r6 ? r2 : r4).f11246b) goto L108;
     */
    /* JADX WARN: Type inference failed for: r4v11, types: [V6.c, W6.l] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long m5511a(C3117N c3117n, C5176B c5176b, long j8, boolean z8, boolean z9, C0061c c0061c, boolean z10) {
        C1825P0 m3921d;
        long j9;
        int i8;
        char c6;
        long j10;
        C3141o c3141o;
        int i9;
        C3141o c3141o2;
        InterfaceC11884a interfaceC11884a;
        C3140n m7932c;
        C3140n c3140n;
        C1860h0 c1860h0 = c3117n.f11163d;
        if (c1860h0 == null || (m3921d = c1860h0.m3921d()) == null) {
            return C3616L.f13119b;
        }
        InterfaceC5207u interfaceC5207u = c3117n.f11161b;
        long j11 = c5176b.f20868b;
        int i10 = C3616L.f13120c;
        int mo3886e = interfaceC5207u.mo3886e((int) (j11 >> 32));
        InterfaceC5207u interfaceC5207u2 = c3117n.f11161b;
        long j12 = c5176b.f20868b;
        long m6471m = AbstractC3489c.m6471m(mo3886e, interfaceC5207u2.mo3886e((int) (j12 & 4294967295L)));
        int m3874b = m3921d.m3874b(j8, false);
        int i11 = (z9 || z8) ? m3874b : (int) (m6471m >> 32);
        if (!z9 || z8) {
            j9 = j12;
            i8 = m3874b;
        } else {
            j9 = j12;
            i8 = (int) (m6471m & 4294967295L);
        }
        C3113J c3113j = c3117n.f11179t;
        int i12 = -1;
        if (z8 || c3113j == null) {
            c6 = ' ';
        } else {
            c6 = ' ';
            int i13 = c3117n.f11177r;
            if (i13 != -1) {
                i12 = i13;
            }
        }
        C3613I c3613i = m3921d.f6542a;
        if (z8) {
            i9 = m3874b;
            j10 = 4294967295L;
            c3141o = null;
        } else {
            j10 = 4294967295L;
            int i14 = (int) (m6471m >> c6);
            C3140n c3140n2 = new C3140n(AbstractC5427e.m8942z(c3613i, i14), i14, 1L);
            int i15 = (int) (m6471m & 4294967295L);
            i9 = m3874b;
            c3141o = new C3141o(c3140n2, new C3140n(AbstractC5427e.m8942z(c3613i, i15), i15, 1L), C3616L.m6721f(m6471m));
        }
        C3113J c3113j2 = new C3113J(z9, c3141o, new C3139m(i11, i8, i12, c3613i));
        if (c3141o != null && c3113j != null && z9 == c3113j.f11144n) {
            C3139m c3139m = (C3139m) c3113j.f11146p;
            if (i11 == c3139m.f11241b && i8 == c3139m.f11242c) {
                return j9;
            }
        }
        c3117n.f11179t = c3113j2;
        c3117n.f11177r = i9;
        switch (c0061c.f156m) {
            case 11:
                C3139m c3139m2 = (C3139m) c3113j2.f11146p;
                c3141o2 = new C3141o(c3139m2.m5529a(c3139m2.f11241b), c3139m2.m5529a(c3139m2.f11242c), c3113j2.m5487b() == 1);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                c3141o2 = AbstractC4802a.m7930a(c3113j2, C3142p.f11252c);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                c3141o2 = AbstractC4802a.m7930a(c3113j2, C3142p.f11251b);
                break;
            default:
                c3141o2 = (C3141o) c3113j2.f11145o;
                if (c3141o2 != null) {
                    C3139m c3139m3 = (C3139m) c3113j2.f11146p;
                    boolean z11 = c3113j2.f11144n;
                    C3140n c3140n3 = c3141o2.f11249b;
                    C3140n c3140n4 = c3141o2.f11248a;
                    if (z11) {
                        m7932c = AbstractC4802a.m7932c(c3113j2, c3139m3, c3140n4);
                        c3140n = c3140n3;
                        c3140n3 = c3140n4;
                        c3140n4 = m7932c;
                    } else {
                        m7932c = AbstractC4802a.m7932c(c3113j2, c3139m3, c3140n3);
                        c3140n = m7932c;
                    }
                    if (!AbstractC5444k.m9023c(m7932c, c3140n3)) {
                        C3141o c3141o3 = new C3141o(c3140n4, c3140n, c3113j2.m5487b() == 1 || (c3113j2.m5487b() == 3 && c3140n4.f11246b > c3140n.f11246b));
                        C3140n c3140n5 = c3141o3.f11249b;
                        C3140n c3140n6 = c3141o3.f11248a;
                        C3139m c3139m4 = (C3139m) c3113j2.f11146p;
                        if (c3140n6.f11247c != c3140n5.f11247c) {
                            boolean z12 = c3141o3.f11250c;
                            if ((z12 ? c3140n6 : c3140n5).f11246b == 0) {
                                break;
                            }
                            c3141o2 = c3141o3;
                            break;
                        } else {
                            break;
                        }
                    }
                } else {
                    c3141o2 = AbstractC4802a.m7930a(c3113j2, C3142p.f11252c);
                    break;
                }
                break;
        }
        long m6471m2 = AbstractC3489c.m6471m(c3117n.f11161b.mo3885d(c3141o2.f11248a.f11246b), c3117n.f11161b.mo3885d(c3141o2.f11249b.f11246b));
        long j13 = j9;
        if (C3616L.m6716a(m6471m2, j13)) {
            return j13;
        }
        boolean z13 = C3616L.m6721f(m6471m2) != C3616L.m6721f(j13) && C3616L.m6716a(AbstractC3489c.m6471m((int) (m6471m2 & j10), (int) (m6471m2 >> c6)), j13);
        boolean z14 = C3616L.m6717b(m6471m2) && C3616L.m6717b(j13);
        C3625f c3625f = c5176b.f20867a;
        if (z10 && c3625f.f13147m.length() > 0 && !z13 && !z14 && (interfaceC11884a = c3117n.f11168i) != null) {
            ((C11885b) interfaceC11884a).m19065a(9);
        }
        c3117n.f11162c.mo350c(m5512c(c3625f, m6471m2));
        if (!z10) {
            c3117n.m5526p(!C3616L.m6717b(m6471m2));
        }
        C1860h0 c1860h02 = c3117n.f11163d;
        if (c1860h02 != null) {
            c1860h02.f6658q.setValue(Boolean.valueOf(z10));
        }
        C1860h0 c1860h03 = c3117n.f11163d;
        if (c1860h03 != null) {
            c1860h03.f6654m.setValue(Boolean.valueOf(!C3616L.m6717b(m6471m2) && AbstractC1302e.m2705M(c3117n, true)));
        }
        C1860h0 c1860h04 = c3117n.f11163d;
        if (c1860h04 != null) {
            c1860h04.f6655n.setValue(Boolean.valueOf(!C3616L.m6717b(m6471m2) && AbstractC1302e.m2705M(c3117n, false)));
        }
        C1860h0 c1860h05 = c3117n.f11163d;
        if (c1860h05 == null) {
            return m6471m2;
        }
        c1860h05.f6656o.setValue(Boolean.valueOf(C3616L.m6717b(m6471m2) && AbstractC1302e.m2705M(c3117n, true)));
        return m6471m2;
    }

    /* renamed from: c */
    public static C5176B m5512c(C3625f c3625f, long j8) {
        return new C5176B(c3625f, j8, (C3616L) null);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [V6.c, W6.l] */
    /* renamed from: b */
    public final void m5513b(boolean z8) {
        if (C3616L.m6717b(m5520j().f20868b)) {
            return;
        }
        InterfaceC1640s0 interfaceC1640s0 = this.f11166g;
        if (interfaceC1640s0 != null) {
            ((C1606h) interfaceC1640s0).f5636a.setPrimaryClip(ClipData.newPlainText("plain text", AbstractC4002a.m7167i(AbstractC7972S3.m13608w(m5520j()))));
        }
        if (z8) {
            int m6719d = C3616L.m6719d(m5520j().f20868b);
            this.f11162c.mo350c(m5512c(m5520j().f20867a, AbstractC3489c.m6471m(m6719d, m6719d)));
            m5524n(EnumC1837W.f6573m);
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [V6.c, W6.l] */
    /* renamed from: d */
    public final void m5514d() {
        if (C3616L.m6717b(m5520j().f20868b)) {
            return;
        }
        InterfaceC1640s0 interfaceC1640s0 = this.f11166g;
        if (interfaceC1640s0 != null) {
            ((C1606h) interfaceC1640s0).f5636a.setPrimaryClip(ClipData.newPlainText("plain text", AbstractC4002a.m7167i(AbstractC7972S3.m13608w(m5520j()))));
        }
        C3625f m13610y = AbstractC7972S3.m13610y(m5520j(), m5520j().f20867a.f13147m.length());
        C3625f m13609x = AbstractC7972S3.m13609x(m5520j(), m5520j().f20867a.f13147m.length());
        C3622c c3622c = new C3622c(m13610y);
        c3622c.m6739b(m13609x);
        C3625f m6743f = c3622c.m6743f();
        int m6720e = C3616L.m6720e(m5520j().f20868b);
        this.f11162c.mo350c(m5512c(m6743f, AbstractC3489c.m6471m(m6720e, m6720e)));
        m5524n(EnumC1837W.f6573m);
        this.f11160a.f6585e = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [V6.c, W6.l] */
    /* renamed from: e */
    public final void m5515e(C10333c c10333c) {
        if (!C3616L.m6717b(m5520j().f20868b)) {
            C1860h0 c1860h0 = this.f11163d;
            C1825P0 m3921d = c1860h0 != null ? c1860h0.m3921d() : null;
            int m6719d = (c10333c == null || m3921d == null) ? C3616L.m6719d(m5520j().f20868b) : this.f11161b.mo3885d(m3921d.m3874b(c10333c.f44133a, true));
            this.f11162c.mo350c(C5176B.m8653a(m5520j(), null, AbstractC3489c.m6471m(m6719d, m6719d), 5));
        }
        m5524n((c10333c == null || m5520j().f20867a.f13147m.length() <= 0) ? EnumC1837W.f6573m : EnumC1837W.f6575o);
        m5526p(false);
    }

    /* renamed from: f */
    public final void m5516f(boolean z8) {
        C10257p c10257p;
        C1860h0 c1860h0 = this.f11163d;
        if (c1860h0 != null && !c1860h0.m3919b() && (c10257p = this.f11169j) != null) {
            c10257p.m16366b();
        }
        this.f11178s = m5520j();
        m5526p(z8);
        m5524n(EnumC1837W.f6574n);
    }

    /* renamed from: g */
    public final C10333c m5517g() {
        return (C10333c) this.f11176q.getValue();
    }

    /* renamed from: h */
    public final boolean m5518h() {
        return ((Boolean) this.f11171l.getValue()).booleanValue();
    }

    /* renamed from: i */
    public final long m5519i(boolean z8) {
        C1825P0 m3921d;
        long j8;
        C1860h0 c1860h0 = this.f11163d;
        if (c1860h0 == null || (m3921d = c1860h0.m3921d()) == null) {
            return 9205357640488583168L;
        }
        C3613I c3613i = m3921d.f6542a;
        C1860h0 c1860h02 = this.f11163d;
        C3625f c3625f = c1860h02 != null ? c1860h02.f6642a.f6786a : null;
        if (c3625f == null) {
            return 9205357640488583168L;
        }
        if (!AbstractC5444k.m9023c(c3625f.f13147m, c3613i.f13105a.f13095a.f13147m)) {
            return 9205357640488583168L;
        }
        C5176B m5520j = m5520j();
        if (z8) {
            long j9 = m5520j.f20868b;
            int i8 = C3616L.f13120c;
            j8 = j9 >> 32;
        } else {
            long j10 = m5520j.f20868b;
            int i9 = C3616L.f13120c;
            j8 = j10 & 4294967295L;
        }
        int mo3886e = this.f11161b.mo3886e((int) j8);
        boolean m6721f = C3616L.m6721f(m5520j().f20868b);
        int m6703f = c3613i.m6703f(mo3886e);
        C3634o c3634o = c3613i.f13106b;
        if (m6703f >= c3634o.f13175f) {
            return 9205357640488583168L;
        }
        boolean z9 = c3613i.m6698a(((!z8 || m6721f) && (z8 || !m6721f)) ? Math.max(mo3886e + (-1), 0) : mo3886e) == c3613i.m6707j(mo3886e);
        c3634o.m6761i(mo3886e);
        int length = ((C3625f) c3634o.f13170a.f13180a).f13147m.length();
        ArrayList arrayList = c3634o.f13177h;
        C3637r c3637r = (C3637r) arrayList.get(mo3886e == length ? AbstractC1148q.m2344g0(arrayList) : AbstractC4802a.m7939j(mo3886e, arrayList));
        C3620a c3620a = c3637r.f13185a;
        int m6769b = c3637r.m6769b(mo3886e);
        C3721A c3721a = c3620a.f13131d;
        float m6888h = z9 ? c3721a.m6888h(m6769b, false) : c3721a.m6889i(m6769b, false);
        long j11 = c3613i.f13107c;
        return AbstractC10102f.m16042I(AbstractC3487a.m6300D(m6888h, 0.0f, (int) (j11 >> 32)), AbstractC3487a.m6300D(c3634o.m6755b(m6703f), 0.0f, (int) (j11 & 4294967295L)));
    }

    /* renamed from: j */
    public final C5176B m5520j() {
        return (C5176B) this.f11164e.getValue();
    }

    /* renamed from: k */
    public final void m5521k() {
        InterfaceC1602f1 interfaceC1602f1 = this.f11167h;
        if ((interfaceC1602f1 != null ? ((C1595d0) interfaceC1602f1).f5628d : 0) != 1 || interfaceC1602f1 == null) {
            return;
        }
        C1595d0 c1595d0 = (C1595d0) interfaceC1602f1;
        c1595d0.f5628d = 2;
        ActionMode actionMode = c1595d0.f5626b;
        if (actionMode != null) {
            actionMode.finish();
        }
        c1595d0.f5626b = null;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [V6.c, W6.l] */
    /* renamed from: l */
    public final void m5522l() {
        InterfaceC1640s0 interfaceC1640s0 = this.f11166g;
        if (interfaceC1640s0 != null) {
            ClipData primaryClip = ((C1606h) interfaceC1640s0).f5636a.getPrimaryClip();
            C3625f c3625f = null;
            c3625f = null;
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                c3625f = AbstractC4002a.m7166h(itemAt != null ? itemAt.getText() : null);
            }
            if (c3625f == null) {
                return;
            }
            C3622c c3622c = new C3622c(AbstractC7972S3.m13610y(m5520j(), m5520j().f20867a.f13147m.length()));
            c3622c.m6739b(c3625f);
            C3625f m6743f = c3622c.m6743f();
            C3625f m13609x = AbstractC7972S3.m13609x(m5520j(), m5520j().f20867a.f13147m.length());
            C3622c c3622c2 = new C3622c(m6743f);
            c3622c2.m6739b(m13609x);
            C3625f m6743f2 = c3622c2.m6743f();
            int length = c3625f.f13147m.length() + C3616L.m6720e(m5520j().f20868b);
            this.f11162c.mo350c(m5512c(m6743f2, AbstractC3489c.m6471m(length, length)));
            m5524n(EnumC1837W.f6573m);
            this.f11160a.f6585e = true;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [V6.c, W6.l] */
    /* renamed from: m */
    public final void m5523m() {
        C5176B m5512c = m5512c(m5520j().f20867a, AbstractC3489c.m6471m(0, m5520j().f20867a.f13147m.length()));
        this.f11162c.mo350c(m5512c);
        this.f11178s = C5176B.m8653a(this.f11178s, null, m5512c.f20868b, 5);
        m5516f(true);
    }

    /* renamed from: n */
    public final void m5524n(EnumC1837W enumC1837W) {
        C1860h0 c1860h0 = this.f11163d;
        if (c1860h0 != null) {
            if (c1860h0.m3918a() == enumC1837W) {
                c1860h0 = null;
            }
            if (c1860h0 != null) {
                c1860h0.f6652k.setValue(enumC1837W);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00a8  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5525o() {
        C1808H c1808h;
        InterfaceC1602f1 interfaceC1602f1;
        InterfaceC1602f1 interfaceC1602f12;
        C10334d c10334d;
        ActionMode actionMode;
        float f8;
        InterfaceC1041r m3920c;
        InterfaceC1041r m3920c2;
        InterfaceC1041r m3920c3;
        InterfaceC1041r m3920c4;
        InterfaceC1640s0 interfaceC1640s0;
        if (!m5518h()) {
            return;
        }
        C1860h0 c1860h0 = this.f11163d;
        if (c1860h0 != null && !((Boolean) c1860h0.f6658q.getValue()).booleanValue()) {
            return;
        }
        boolean z8 = this.f11165f instanceof C5208v;
        C1808H c1808h2 = (C3616L.m6717b(m5520j().f20868b) || z8) ? null : new C1808H(this, 4);
        boolean m6717b = C3616L.m6717b(m5520j().f20868b);
        C5136g0 c5136g0 = this.f11170k;
        C1808H c1808h3 = (m6717b || !((Boolean) c5136g0.getValue()).booleanValue() || z8) ? null : new C1808H(this, 5);
        if (((Boolean) c5136g0.getValue()).booleanValue() && (interfaceC1640s0 = this.f11166g) != null) {
            ClipDescription primaryClipDescription = ((C1606h) interfaceC1640s0).f5636a.getPrimaryClipDescription();
            if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                c1808h = new C1808H(this, 6);
                C1808H c1808h4 = C3616L.m6718c(m5520j().f20868b) == m5520j().f20867a.f13147m.length() ? new C1808H(this, 7) : null;
                interfaceC1602f1 = this.f11167h;
                if (interfaceC1602f1 != null) {
                    return;
                }
                C1860h0 c1860h02 = this.f11163d;
                if (c1860h02 != null) {
                    C1860h0 c1860h03 = c1860h02.f6657p ? null : c1860h02;
                    if (c1860h03 != null) {
                        int mo3886e = this.f11161b.mo3886e((int) (m5520j().f20868b >> 32));
                        int mo3886e2 = this.f11161b.mo3886e((int) (m5520j().f20868b & 4294967295L));
                        C1860h0 c1860h04 = this.f11163d;
                        long j8 = 0;
                        long mo2085L = (c1860h04 == null || (m3920c4 = c1860h04.m3920c()) == null) ? 0L : m3920c4.mo2085L(m5519i(true));
                        C1860h0 c1860h05 = this.f11163d;
                        if (c1860h05 != null && (m3920c3 = c1860h05.m3920c()) != null) {
                            j8 = m3920c3.mo2085L(m5519i(false));
                        }
                        C1860h0 c1860h06 = this.f11163d;
                        float f9 = 0.0f;
                        if (c1860h06 == null || (m3920c2 = c1860h06.m3920c()) == null) {
                            interfaceC1602f12 = interfaceC1602f1;
                            f8 = 0.0f;
                        } else {
                            C1825P0 m3921d = c1860h03.m3921d();
                            interfaceC1602f12 = interfaceC1602f1;
                            f8 = C10333c.m16534g(m3920c2.mo2085L(AbstractC10102f.m16042I(0.0f, m3921d != null ? m3921d.f6542a.m6700c(mo3886e).f44136b : 0.0f)));
                        }
                        C1860h0 c1860h07 = this.f11163d;
                        if (c1860h07 != null && (m3920c = c1860h07.m3920c()) != null) {
                            C1825P0 m3921d2 = c1860h03.m3921d();
                            f9 = C10333c.m16534g(m3920c.mo2085L(AbstractC10102f.m16042I(0.0f, m3921d2 != null ? m3921d2.f6542a.m6700c(mo3886e2).f44136b : 0.0f)));
                        }
                        c10334d = new C10334d(Math.min(C10333c.m16533f(mo2085L), C10333c.m16533f(j8)), Math.min(f8, f9), Math.max(C10333c.m16533f(mo2085L), C10333c.m16533f(j8)), (c1860h03.f6642a.f6792g.mo615b() * 25) + Math.max(C10333c.m16534g(mo2085L), C10333c.m16534g(j8)));
                        C1595d0 c1595d0 = (C1595d0) interfaceC1602f12;
                        C1497g c1497g = c1595d0.f5627c;
                        c1497g.f5255c = c10334d;
                        c1497g.f5256d = c1808h2;
                        c1497g.f5258f = c1808h3;
                        c1497g.f5257e = c1808h;
                        c1497g.f5259g = c1808h4;
                        actionMode = c1595d0.f5626b;
                        if (actionMode == null) {
                            actionMode.invalidate();
                            return;
                        }
                        c1595d0.f5628d = 1;
                        int i8 = Build.VERSION.SDK_INT;
                        C1660z c1660z = c1595d0.f5625a;
                        c1595d0.f5626b = i8 >= 23 ? C1605g1.f5635a.m3537b(c1660z, new C1973a(c1497g), 1) : c1660z.startActionMode(new ActionModeCallbackC1974b(c1497g));
                        return;
                    }
                }
                interfaceC1602f12 = interfaceC1602f1;
                c10334d = C10334d.f44134e;
                C1595d0 c1595d02 = (C1595d0) interfaceC1602f12;
                C1497g c1497g2 = c1595d02.f5627c;
                c1497g2.f5255c = c10334d;
                c1497g2.f5256d = c1808h2;
                c1497g2.f5258f = c1808h3;
                c1497g2.f5257e = c1808h;
                c1497g2.f5259g = c1808h4;
                actionMode = c1595d02.f5626b;
                if (actionMode == null) {
                }
            }
        }
        c1808h = null;
        if (C3616L.m6718c(m5520j().f20868b) == m5520j().f20867a.f13147m.length()) {
        }
        interfaceC1602f1 = this.f11167h;
        if (interfaceC1602f1 != null) {
        }
    }

    /* renamed from: p */
    public final void m5526p(boolean z8) {
        C1860h0 c1860h0 = this.f11163d;
        if (c1860h0 != null) {
            c1860h0.f6653l.setValue(Boolean.valueOf(z8));
        }
        if (z8) {
            m5525o();
        } else {
            m5521k();
        }
    }
}
