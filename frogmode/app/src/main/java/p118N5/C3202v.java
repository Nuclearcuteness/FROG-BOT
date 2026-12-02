package p118N5;

import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC6568a;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.Locale;
import p008B.AbstractC0203L;
import p026D.C0478A;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p101L5.C2959a;
import p110M5.C3085d;
import p110M5.InterfaceC3084c;
import p134P5.C3541d;
import p134P5.C3544g;
import p134P5.C3545h;
import p134P5.C3546i;
import p134P5.C3562y;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p220Z5.HandlerC5847e;
import p283g6.InterfaceC7513a;
import p402u2.C11236h;
import p402u2.C11238j;
import p410v2.InterfaceC11463h;

/* renamed from: N5.v */
/* loaded from: classes3.dex */
public final class C3202v implements InterfaceC7513a, InterfaceC11463h {

    /* renamed from: m */
    public long f11559m;

    /* renamed from: n */
    public long f11560n;

    /* renamed from: o */
    public int f11561o;

    /* renamed from: p */
    public final Object f11562p;

    /* renamed from: q */
    public Object f11563q;

    public C3202v(C3185e c3185e, int i8, C3182b c3182b, long j8, long j9) {
        this.f11562p = c3185e;
        this.f11561o = i8;
        this.f11563q = c3182b;
        this.f11559m = j8;
        this.f11560n = j9;
    }

    /* renamed from: f */
    public static C3541d m5603f(C3196p c3196p, AbstractC6568a abstractC6568a, int i8) {
        C3562y c3562y = abstractC6568a.f26721H;
        C3541d c3541d = c3562y == null ? null : c3562y.f12926p;
        if (c3541d != null && c3541d.f12850n) {
            int[] iArr = c3541d.f12852p;
            int i9 = 0;
            if (iArr == null) {
                int[] iArr2 = c3541d.f12854r;
                if (iArr2 != null) {
                    while (i9 < iArr2.length) {
                        if (iArr2[i9] == i8) {
                            return null;
                        }
                        i9++;
                    }
                }
            } else {
                while (i9 < iArr.length) {
                    if (iArr[i9] != i8) {
                        i9++;
                    }
                }
            }
            if (c3196p.f11546p < c3541d.f12853q) {
                return c3541d;
            }
        }
        return null;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: a */
    public void mo55a(long j8) {
        this.f11559m = j8;
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: b */
    public void mo56b(long j8, long j9) {
        this.f11559m = j8;
        this.f11560n = j9;
    }

    @Override // p283g6.InterfaceC7513a
    /* renamed from: c */
    public void mo2192c(C0478A c0478a) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        long j8;
        long j9;
        int i13;
        C3185e c3185e = (C3185e) this.f11562p;
        if (c3185e.m5570a()) {
            C3546i c3546i = (C3546i) C3545h.m6528b().f12882a;
            if (c3546i == null || c3546i.f12884n) {
                C3196p c3196p = (C3196p) c3185e.f11521v.get((C3182b) this.f11563q);
                if (c3196p != null) {
                    InterfaceC3084c interfaceC3084c = c3196p.f11536f;
                    if (interfaceC3084c instanceof AbstractC6568a) {
                        AbstractC6568a abstractC6568a = (AbstractC6568a) interfaceC3084c;
                        long j10 = this.f11559m;
                        boolean z8 = j10 > 0;
                        int i14 = abstractC6568a.f26716C;
                        if (c3546i != null) {
                            z8 &= c3546i.f12885o;
                            boolean z9 = abstractC6568a.f26721H != null;
                            int i15 = c3546i.f12886p;
                            i10 = c3546i.f12883m;
                            if (!z9 || abstractC6568a.mo5459A()) {
                                i8 = c3546i.f12887q;
                            } else {
                                C3541d m5603f = m5603f(c3196p, abstractC6568a, this.f11561o);
                                if (m5603f == null) {
                                    return;
                                }
                                boolean z10 = m5603f.f12851o && j10 > 0;
                                i8 = m5603f.f12853q;
                                z8 = z10;
                            }
                            i9 = i15;
                        } else {
                            i8 = 100;
                            i9 = 5000;
                            i10 = 0;
                        }
                        if (c0478a.m1213e()) {
                            i11 = 0;
                            i12 = 0;
                        } else {
                            Exception m1211c = c0478a.m1211c();
                            if (m1211c instanceof C3085d) {
                                Status status = ((C3085d) m1211c).f11096m;
                                int i16 = status.f26697m;
                                C2959a c2959a = status.f26700p;
                                if (c2959a == null) {
                                    i11 = i16;
                                } else {
                                    i12 = c2959a.f10692n;
                                    i11 = i16;
                                }
                            } else {
                                i11 = 101;
                            }
                            i12 = -1;
                        }
                        if (z8) {
                            long currentTimeMillis = System.currentTimeMillis();
                            j8 = j10;
                            i13 = (int) (SystemClock.elapsedRealtime() - this.f11560n);
                            j9 = currentTimeMillis;
                        } else {
                            j8 = 0;
                            j9 = 0;
                            i13 = -1;
                        }
                        C3203w c3203w = new C3203w(new C3544g(this.f11561o, i11, i12, j8, j9, null, null, i14, i13), i10, i9, i8);
                        HandlerC5847e handlerC5847e = c3185e.f11524y;
                        handlerC5847e.sendMessage(handlerC5847e.obtainMessage(18, c3203w));
                    }
                }
            }
        }
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: d */
    public void mo57d(InterfaceC1745q interfaceC1745q, int i8) {
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(i8, 1);
        this.f11563q = mo233B;
        mo233B.mo298f(((C11238j) this.f11562p).f47776c);
    }

    @Override // p410v2.InterfaceC11463h
    /* renamed from: e */
    public void mo58e(C5642y c5642y, long j8, int i8, boolean z8) {
        int m18446a;
        ((InterfaceC1724I) this.f11563q).getClass();
        int i9 = this.f11561o;
        if (i9 != -1 && i8 != (m18446a = C11236h.m18446a(i9))) {
            String str = AbstractC5617G.f22445a;
            Locale locale = Locale.US;
            Log.w("RtpPcmReader", AbstractC0203L.m510k(m18446a, i8, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", "."));
        }
        long m11773A = AbstractC6581D.m11773A(this.f11560n, j8, this.f11559m, ((C11238j) this.f11562p).f47775b);
        int m9410a = c5642y.m9410a();
        ((InterfaceC1724I) this.f11563q).mo296d(m9410a, c5642y);
        ((InterfaceC1724I) this.f11563q).mo294b(m11773A, 1, m9410a, 0, null);
        this.f11561o = i8;
    }

    public C3202v(C11238j c11238j) {
        this.f11562p = c11238j;
        this.f11559m = -9223372036854775807L;
        this.f11560n = 0L;
        this.f11561o = -1;
    }
}
