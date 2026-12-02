package androidx.lifecycle;

import android.os.Handler;
import p009B0.C0307x;
import p028D1.RunnableC0550v;
import p106M1.AbstractC2997b;
import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.G */
/* loaded from: classes.dex */
public final class C6184G implements InterfaceC6230w {

    /* renamed from: u */
    public static final C6184G f24785u = new C6184G();

    /* renamed from: m */
    public int f24786m;

    /* renamed from: n */
    public int f24787n;

    /* renamed from: q */
    public Handler f24790q;

    /* renamed from: o */
    public boolean f24788o = true;

    /* renamed from: p */
    public boolean f24789p = true;

    /* renamed from: r */
    public final C6232y f24791r = new C6232y(this);

    /* renamed from: s */
    public final RunnableC0550v f24792s = new RunnableC0550v(9, this);

    /* renamed from: t */
    public final C0307x f24793t = new C0307x(13, this);

    /* renamed from: c */
    public final void m10565c() {
        int i8 = this.f24787n + 1;
        this.f24787n = i8;
        if (i8 == 1) {
            if (this.f24788o) {
                this.f24791r.m10603k(EnumC6222o.ON_RESUME);
                this.f24788o = false;
            } else {
                Handler handler = this.f24790q;
                AbstractC5444k.m9025e(handler);
                handler.removeCallbacks(this.f24792s);
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC6230w
    /* renamed from: h */
    public final AbstractC2997b mo3697h() {
        return this.f24791r;
    }
}
