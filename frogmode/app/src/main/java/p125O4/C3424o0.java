package p125O4;

import android.content.Context;
import p035E.C0698o0;
import p050F6.AbstractC1147p;
import p081J3.C1902a;
import p081J3.InterfaceC1903b;
import p081J3.InterfaceC1904c;
import p090K3.C1990g;
import p091K4.C2294V9;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p247c4.C6491A;
import p247c4.C6496e;
import p276g.InterfaceC7331b;
import p277g0.AbstractC7361n;

/* renamed from: O4.o0 */
/* loaded from: classes.dex */
public final /* synthetic */ class C3424o0 implements InterfaceC5883g, InterfaceC1903b, InterfaceC7331b {

    /* renamed from: m */
    public final /* synthetic */ int f12382m;

    /* renamed from: n */
    public final /* synthetic */ Object f12383n;

    public /* synthetic */ C3424o0(int i8, Object obj) {
        this.f12382m = i8;
        this.f12383n = obj;
    }

    @Override // p081J3.InterfaceC1903b
    /* renamed from: a */
    public InterfaceC1904c mo33a(C1902a c1902a) {
        Context context = (Context) this.f12383n;
        C0698o0 c0698o0 = c1902a.f6879c;
        AbstractC5444k.m9028h(c0698o0, "callback");
        String str = c1902a.f6878b;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        return new C1990g(context, str, c0698o0, true, true);
    }

    /* renamed from: b */
    public void m6107b() {
        AbstractC5445l abstractC5445l = (AbstractC5445l) this.f12383n;
        synchronized (AbstractC7361n.f30185b) {
            AbstractC7361n.f30190g = AbstractC1147p.m2315a1((Iterable) AbstractC7361n.f30190g, abstractC5445l);
        }
    }

    @Override // p225a2.InterfaceC5883g
    /* renamed from: d */
    public InterfaceC5884h mo254d() {
        switch (this.f12382m) {
            case 0:
                return new C3257B2(((C6491A) this.f12383n).mo254d(), C3467y0.f12551m);
            default:
                return new C3382f3(new C3460w1(((C6496e) this.f12383n).mo254d(), new C2294V9(16)), new C2294V9(17));
        }
    }

    @Override // p276g.InterfaceC7331b
    /* renamed from: f */
    public void mo186f(Object obj) {
        ((InterfaceC5042c) ((InterfaceC5122Z) this.f12383n).getValue()).mo350c(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C3424o0(InterfaceC5044e interfaceC5044e) {
        this.f12382m = 4;
        this.f12383n = (AbstractC5445l) interfaceC5044e;
    }
}
