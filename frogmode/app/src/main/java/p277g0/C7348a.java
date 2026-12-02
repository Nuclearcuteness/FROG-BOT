package p277g0;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: g0.a */
/* loaded from: classes.dex */
public final class C7348a extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f30144n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f30145o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f30146p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7348a(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, int i8) {
        super(1);
        this.f30144n = i8;
        this.f30145o = interfaceC5042c;
        this.f30146p = interfaceC5042c2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8;
        switch (this.f30144n) {
            case 0:
                C7358k c7358k = (C7358k) obj;
                synchronized (AbstractC7361n.f30185b) {
                    i8 = AbstractC7361n.f30187d;
                    AbstractC7361n.f30187d = i8 + 1;
                }
                return new C7350c(i8, c7358k, this.f30145o, this.f30146p);
            case 1:
                this.f30145o.mo350c(obj);
                this.f30146p.mo350c(obj);
                return C0900B.f3255a;
            default:
                this.f30145o.mo350c(obj);
                this.f30146p.mo350c(obj);
                return C0900B.f3255a;
        }
    }
}
