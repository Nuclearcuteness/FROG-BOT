package p415w;

import android.widget.Magnifier;
import p129P.AbstractC3487a;
import p350o0.C10333c;

/* renamed from: w.v0 */
/* loaded from: classes3.dex */
public class C11699v0 implements InterfaceC11695t0 {

    /* renamed from: a */
    public final Magnifier f49527a;

    public C11699v0(Magnifier magnifier) {
        this.f49527a = magnifier;
    }

    @Override // p415w.InterfaceC11695t0
    /* renamed from: a */
    public void mo18913a(long j8, long j9) {
        this.f49527a.show(C10333c.m16533f(j8), C10333c.m16534g(j8));
    }

    /* renamed from: b */
    public final void m18916b() {
        this.f49527a.dismiss();
    }

    /* renamed from: c */
    public final long m18917c() {
        return AbstractC3487a.m6332g(this.f49527a.getWidth(), this.f49527a.getHeight());
    }

    /* renamed from: d */
    public final void m18918d() {
        this.f49527a.update();
    }
}
