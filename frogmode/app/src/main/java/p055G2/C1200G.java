package p055G2;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p199X1.C5612B;

/* renamed from: G2.G */
/* loaded from: classes3.dex */
public final class C1200G {

    /* renamed from: a */
    public final C1230o f4109a;

    /* renamed from: b */
    public final C1205L f4110b;

    /* renamed from: c */
    public final long f4111c;

    /* renamed from: d */
    public boolean f4112d;

    /* renamed from: g */
    public long f4115g;

    /* renamed from: j */
    public boolean f4118j;

    /* renamed from: m */
    public boolean f4121m;

    /* renamed from: n */
    public boolean f4122n;

    /* renamed from: e */
    public int f4113e = 0;

    /* renamed from: f */
    public long f4114f = -9223372036854775807L;

    /* renamed from: h */
    public long f4116h = -9223372036854775807L;

    /* renamed from: i */
    public long f4117i = -9223372036854775807L;

    /* renamed from: k */
    public float f4119k = 1.0f;

    /* renamed from: l */
    public C5612B f4120l = C5612B.f22435a;

    public C1200G(Context context, C1230o c1230o, long j8) {
        this.f4109a = c1230o;
        this.f4111c = j8;
        this.f4110b = new C1205L(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x014c, code lost:
    
        if (r4 > 100000) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0158, code lost:
    
        if (r30 >= r34) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x007a, code lost:
    
        if ((r13 == 0 ? false : r11.f4198g[(int) ((r13 - 1) % 15)]) != false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x015f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0160  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m2441a(long j8, long j9, long j10, long j11, boolean z8, boolean z9, C1199F c1199f) {
        long j12;
        long j13;
        long j14;
        boolean z10;
        long j15;
        long j16;
        int i8;
        int i9;
        long j17;
        long j18;
        c1199f.f4107a = -9223372036854775807L;
        c1199f.f4108b = -9223372036854775807L;
        if (this.f4112d && this.f4114f == -9223372036854775807L) {
            this.f4114f = j9;
        }
        if (this.f4116h != j8) {
            C1205L c1205l = this.f4110b;
            j12 = -9223372036854775807L;
            long j19 = c1205l.f4147n;
            if (j19 != -1) {
                c1205l.f4149p = j19;
                c1205l.f4150q = c1205l.f4148o;
            }
            c1205l.f4146m++;
            long j20 = j8 * 1000;
            C1222g c1222g = c1205l.f4134a;
            j13 = -1;
            c1222g.f4200a.m2524b(j20);
            if (c1222g.f4200a.m2523a()) {
                c1222g.f4202c = false;
            } else if (c1222g.f4203d != -9223372036854775807L) {
                if (c1222g.f4202c) {
                    C1221f c1221f = c1222g.f4201b;
                    j14 = 0;
                    long j21 = c1221f.f4195d;
                } else {
                    j14 = 0;
                }
                c1222g.f4201b.m2525c();
                c1222g.f4201b.m2524b(c1222g.f4203d);
                c1222g.f4202c = true;
                c1222g.f4201b.m2524b(j20);
                if (c1222g.f4202c && c1222g.f4201b.m2523a()) {
                    C1221f c1221f2 = c1222g.f4200a;
                    c1222g.f4200a = c1222g.f4201b;
                    c1222g.f4201b = c1221f2;
                    c1222g.f4202c = false;
                }
                c1222g.f4203d = j20;
                c1222g.f4204e = !c1222g.f4200a.m2523a() ? 0 : c1222g.f4204e + 1;
                c1205l.m2483c();
                this.f4116h = j8;
            }
            j14 = 0;
            if (c1222g.f4202c) {
                C1221f c1221f22 = c1222g.f4200a;
                c1222g.f4200a = c1222g.f4201b;
                c1222g.f4201b = c1221f22;
                c1222g.f4202c = false;
            }
            c1222g.f4203d = j20;
            c1222g.f4204e = !c1222g.f4200a.m2523a() ? 0 : c1222g.f4204e + 1;
            c1205l.m2483c();
            this.f4116h = j8;
        } else {
            j12 = -9223372036854775807L;
            j13 = -1;
            j14 = 0;
        }
        long j22 = (long) ((j8 - j9) / this.f4119k);
        if (this.f4112d) {
            this.f4120l.getClass();
            j22 -= AbstractC5617G.m9277V(SystemClock.elapsedRealtime()) - j10;
        }
        c1199f.f4107a = j22;
        if (!z8 || z9) {
            if (this.f4121m) {
                if (this.f4117i == j12 || this.f4118j) {
                    int i10 = this.f4113e;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    throw new IllegalStateException();
                                }
                                this.f4120l.getClass();
                                long m9277V = AbstractC5617G.m9277V(SystemClock.elapsedRealtime()) - this.f4115g;
                                if (this.f4112d) {
                                    long j23 = this.f4114f;
                                    if (j23 != j12) {
                                        if (j23 != j9) {
                                            if (j22 < -30000) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z10 = true;
                    } else {
                        z10 = this.f4112d;
                    }
                    if (!z10) {
                        return 0;
                    }
                    if (!this.f4112d || j9 == this.f4114f) {
                        return 5;
                    }
                    this.f4120l.getClass();
                    long nanoTime = System.nanoTime();
                    C1205L c1205l2 = this.f4110b;
                    long j24 = c1199f.f4107a;
                    Long.signum(j24);
                    long j25 = (j24 * 1000) + nanoTime;
                    if (c1205l2.f4149p == j13 || !c1205l2.f4134a.f4200a.m2523a()) {
                        j15 = nanoTime;
                        j16 = -30000;
                        i8 = 3;
                        i9 = 2;
                    } else {
                        C1222g c1222g2 = c1205l2.f4134a;
                        if (c1222g2.f4200a.m2523a()) {
                            C1221f c1221f3 = c1222g2.f4200a;
                            long j26 = c1221f3.f4196e;
                            j16 = -30000;
                            if (j26 == j14) {
                                j18 = j14;
                                i8 = 3;
                            } else {
                                i8 = 3;
                                j18 = c1221f3.f4197f / j26;
                            }
                        } else {
                            j16 = -30000;
                            i8 = 3;
                            j18 = j12;
                        }
                        i9 = 2;
                        j15 = nanoTime;
                        long j27 = c1205l2.f4150q + ((long) (((c1205l2.f4146m - c1205l2.f4149p) * j18) / c1205l2.f4142i));
                        if (Math.abs(j25 - j27) <= 20000000) {
                            j25 = j27;
                        } else {
                            c1205l2.f4146m = j14;
                            long j28 = j13;
                            c1205l2.f4149p = j28;
                            c1205l2.f4147n = j28;
                        }
                    }
                    c1205l2.f4147n = c1205l2.f4146m;
                    c1205l2.f4148o = j25;
                    ChoreographerFrameCallbackC1204K choreographerFrameCallbackC1204K = c1205l2.f4136c;
                    if (choreographerFrameCallbackC1204K != null && c1205l2.f4144k != j12) {
                        long j29 = choreographerFrameCallbackC1204K.f4130m;
                        if (j29 != j12) {
                            long j30 = c1205l2.f4144k;
                            long j31 = (((j25 - j29) / j30) * j30) + j29;
                            if (j25 <= j31) {
                                j17 = j31 - j30;
                            } else {
                                j17 = j31;
                                j31 = j30 + j31;
                            }
                            if (j31 - j25 >= j25 - j17) {
                                j31 = j17;
                            }
                            j25 = j31 - c1205l2.f4145l;
                        }
                    }
                    c1199f.f4108b = j25;
                    long j32 = (j25 - j15) / 1000;
                    c1199f.f4107a = j32;
                    boolean z11 = (this.f4117i == j12 || this.f4118j) ? false : true;
                    if (this.f4109a.m2597Z0(j32, j9, z9, z11)) {
                        return 4;
                    }
                    long j33 = c1199f.f4107a;
                    return (j33 > j16 ? 1 : (j33 == j16 ? 0 : -1)) < 0 && !z9 ? z11 ? i8 : i9 : j33 > 50000 ? 5 : 1;
                }
                z10 = false;
                if (!z10) {
                }
            } else {
                this.f4122n = true;
                if (this.f4109a.m2597Z0(j22, j9, z9, true)) {
                    return 4;
                }
                if (!this.f4112d || c1199f.f4107a >= 30000) {
                    return 5;
                }
            }
        }
        return 3;
    }

    /* renamed from: b */
    public final boolean m2442b(boolean z8) {
        if (z8 && (this.f4113e == 3 || (!this.f4121m && this.f4122n))) {
            this.f4117i = -9223372036854775807L;
            return true;
        }
        if (this.f4117i == -9223372036854775807L) {
            return false;
        }
        this.f4120l.getClass();
        if (SystemClock.elapsedRealtime() < this.f4117i) {
            return true;
        }
        this.f4117i = -9223372036854775807L;
        return false;
    }

    /* renamed from: c */
    public final void m2443c(boolean z8) {
        long j8;
        this.f4118j = z8;
        long j9 = this.f4111c;
        if (j9 > 0) {
            this.f4120l.getClass();
            j8 = SystemClock.elapsedRealtime() + j9;
        } else {
            j8 = -9223372036854775807L;
        }
        this.f4117i = j8;
    }

    /* renamed from: d */
    public final void m2444d() {
        this.f4112d = true;
        this.f4120l.getClass();
        this.f4115g = AbstractC5617G.m9277V(SystemClock.elapsedRealtime());
        C1205L c1205l = this.f4110b;
        c1205l.f4137d = true;
        c1205l.f4146m = 0L;
        c1205l.f4149p = -1L;
        c1205l.f4147n = -1L;
        C1203J c1203j = c1205l.f4135b;
        if (c1203j != null) {
            ChoreographerFrameCallbackC1204K choreographerFrameCallbackC1204K = c1205l.f4136c;
            choreographerFrameCallbackC1204K.getClass();
            choreographerFrameCallbackC1204K.f4131n.sendEmptyMessage(2);
            Handler m9308n = AbstractC5617G.m9308n(null);
            DisplayManager displayManager = c1203j.f4127a;
            displayManager.registerDisplayListener(c1203j, m9308n);
            C1205L.m2481a(c1203j.f4128b, displayManager.getDisplay(0));
        }
        c1205l.m2484d(false);
    }

    /* renamed from: e */
    public final void m2445e() {
        this.f4112d = false;
        this.f4117i = -9223372036854775807L;
        C1205L c1205l = this.f4110b;
        c1205l.f4137d = false;
        C1203J c1203j = c1205l.f4135b;
        if (c1203j != null) {
            c1203j.f4127a.unregisterDisplayListener(c1203j);
            ChoreographerFrameCallbackC1204K choreographerFrameCallbackC1204K = c1205l.f4136c;
            choreographerFrameCallbackC1204K.getClass();
            choreographerFrameCallbackC1204K.f4131n.sendEmptyMessage(3);
        }
        c1205l.m2482b();
    }

    /* renamed from: f */
    public final void m2446f(int i8) {
        if (i8 == 0) {
            this.f4113e = 1;
        } else if (i8 == 1) {
            this.f4113e = 0;
        } else {
            if (i8 != 2) {
                throw new IllegalStateException();
            }
            this.f4113e = Math.min(this.f4113e, 2);
        }
    }

    /* renamed from: g */
    public final void m2447g(float f8) {
        C1205L c1205l = this.f4110b;
        c1205l.f4139f = f8;
        C1222g c1222g = c1205l.f4134a;
        c1222g.f4200a.m2525c();
        c1222g.f4201b.m2525c();
        c1222g.f4202c = false;
        c1222g.f4203d = -9223372036854775807L;
        c1222g.f4204e = 0;
        c1205l.m2483c();
    }

    /* renamed from: h */
    public final void m2448h(Surface surface) {
        this.f4121m = surface != null;
        this.f4122n = false;
        C1205L c1205l = this.f4110b;
        if (c1205l.f4138e != surface) {
            c1205l.m2482b();
            c1205l.f4138e = surface;
            c1205l.m2484d(true);
        }
        this.f4113e = Math.min(this.f4113e, 1);
    }

    /* renamed from: i */
    public final void m2449i(float f8) {
        AbstractC3489c.m6489z(f8 > 0.0f);
        if (f8 == this.f4119k) {
            return;
        }
        this.f4119k = f8;
        C1205L c1205l = this.f4110b;
        c1205l.f4142i = f8;
        c1205l.f4146m = 0L;
        c1205l.f4149p = -1L;
        c1205l.f4147n = -1L;
        c1205l.m2484d(false);
    }
}
