package p411v3;

import android.content.Context;
import java.util.List;
import p172U1.C4689h;
import p172U1.C4693j;
import p172U1.C4694j0;
import p172U1.C4724y0;
import p172U1.C4726z0;
import p172U1.InterfaceC4651E0;
import p172U1.InterfaceC4653F0;
import p172U1.InterfaceC4655G0;
import p339m6.EnumC10198w;
import p396t3.C11053Y0;

/* renamed from: v3.q0 */
/* loaded from: classes3.dex */
public final class C11523q0 implements InterfaceC4653F0 {

    /* renamed from: a */
    public final InterfaceC4655G0 f49070a;

    /* renamed from: b */
    public final Object f49071b = new Object();

    /* renamed from: c */
    public final C11053Y0 f49072c;

    /* renamed from: d */
    public final boolean f49073d;

    /* renamed from: e */
    public final long f49074e;

    /* renamed from: f */
    public final int f49075f;

    /* renamed from: g */
    public int f49076g;

    /* renamed from: h */
    public int f49077h;

    /* renamed from: i */
    public final /* synthetic */ C11525r0 f49078i;

    public C11523q0(C11525r0 c11525r0, Context context, InterfaceC4651E0 interfaceC4651E0, C4689h c4689h, C4693j c4693j, C4724y0 c4724y0, List list, C11053Y0 c11053y0, long j8, int i8, boolean z8) {
        this.f49078i = c11525r0;
        this.f49072c = c11053y0;
        this.f49073d = z8;
        this.f49074e = j8;
        this.f49075f = i8;
        InterfaceC4655G0 mo2431a = interfaceC4651E0.mo2431a(context, c4689h, c4693j, this, EnumC10198w.f43564m, j8, z8);
        this.f49070a = mo2431a;
        mo2431a.mo7710n(list);
        mo2431a.mo7711o(c4724y0);
    }

    @Override // p172U1.InterfaceC4653F0
    /* renamed from: a */
    public final void mo2433a(C4726z0 c4726z0) {
        this.f49072c.accept(new C11478N(5001, "Video frame processing error", c4726z0));
    }

    @Override // p172U1.InterfaceC4653F0
    /* renamed from: b */
    public final void mo2434b(int i8, int i9) {
        C4694j0 c4694j0;
        try {
            c4694j0 = this.f49078i.f49083f.m18790a(i8, i9);
        } catch (C11478N e3) {
            this.f49072c.accept(e3);
            c4694j0 = null;
        }
        this.f49070a.mo7707k(c4694j0);
    }

    @Override // p172U1.InterfaceC4653F0
    /* renamed from: c */
    public final void mo2435c(long j8) {
        this.f49078i.f49085h = j8;
        try {
            this.f49078i.f49083f.m18791b();
        } catch (C11478N e3) {
            this.f49072c.accept(e3);
        }
    }

    @Override // p172U1.InterfaceC4653F0
    /* renamed from: d */
    public final void mo2436d(long j8, boolean z8) {
        if (this.f49073d) {
            return;
        }
        synchronized (this.f49071b) {
            this.f49077h++;
        }
        m18805e();
    }

    /* renamed from: e */
    public final void m18805e() {
        boolean z8;
        int i8;
        synchronized (this.f49071b) {
            try {
                int i9 = this.f49077h;
                if (i9 <= 0 || (i8 = this.f49076g) >= this.f49075f) {
                    z8 = false;
                } else {
                    z8 = true;
                    this.f49076g = i8 + 1;
                    this.f49077h = i9 - 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z8) {
            this.f49070a.mo7706j(-3L);
        }
    }

    @Override // p172U1.InterfaceC4653F0
    /* renamed from: f */
    public final /* synthetic */ void mo2437f(float f8) {
    }
}
