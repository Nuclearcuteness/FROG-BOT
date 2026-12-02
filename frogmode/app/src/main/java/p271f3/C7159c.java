package p271f3;

import java.util.List;
import p003A2.C0070g0;
import p020C2.C0442b;
import p262e2.AbstractC6940g;
import p280g3.AbstractC7483h;

/* renamed from: f3.c */
/* loaded from: classes3.dex */
public final class C7159c extends AbstractC6940g implements InterfaceC7160d {

    /* renamed from: q */
    public InterfaceC7160d f28827q;

    /* renamed from: r */
    public long f28828r;

    /* renamed from: s */
    public final /* synthetic */ int f28829s = 1;

    /* renamed from: t */
    public Object f28830t;

    public /* synthetic */ C7159c() {
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: a */
    public final int mo430a(long j8) {
        InterfaceC7160d interfaceC7160d = this.f28827q;
        interfaceC7160d.getClass();
        return interfaceC7160d.mo430a(j8 - this.f28828r);
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: e */
    public final long mo434e(int i8) {
        InterfaceC7160d interfaceC7160d = this.f28827q;
        interfaceC7160d.getClass();
        return interfaceC7160d.mo434e(i8) + this.f28828r;
    }

    @Override // p262e2.AbstractC6940g
    /* renamed from: f */
    public final void mo12238f() {
        this.f22682n = 0;
        this.f27791o = 0L;
        this.f27792p = false;
        this.f28827q = null;
    }

    @Override // p262e2.AbstractC6940g
    /* renamed from: g */
    public final void mo12239g() {
        switch (this.f28829s) {
            case 0:
                ((C0442b) this.f28830t).m12244o(this);
                break;
            default:
                C0070g0 c0070g0 = (C0070g0) this.f28830t;
                c0070g0.getClass();
                AbstractC7483h abstractC7483h = (AbstractC7483h) c0070g0.f232n;
                abstractC7483h.getClass();
                mo12238f();
                abstractC7483h.f30871b.add(this);
                break;
        }
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: m */
    public final List mo442m(long j8) {
        InterfaceC7160d interfaceC7160d = this.f28827q;
        interfaceC7160d.getClass();
        return interfaceC7160d.mo442m(j8 - this.f28828r);
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: n */
    public final int mo443n() {
        InterfaceC7160d interfaceC7160d = this.f28827q;
        interfaceC7160d.getClass();
        return interfaceC7160d.mo443n();
    }

    public C7159c(C0442b c0442b) {
        this.f28830t = c0442b;
    }
}
