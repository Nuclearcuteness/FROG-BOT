package p004A3;

import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p322k7.InterfaceC9517h;
import p445z3.C12391m;

/* renamed from: A3.C */
/* loaded from: classes.dex */
public final class C0111C extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f428q;

    /* renamed from: r */
    public /* synthetic */ Object f429r;

    /* renamed from: s */
    public final /* synthetic */ C0135i f430s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f431t;

    /* renamed from: u */
    public final /* synthetic */ C5128c0 f432u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f433v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0111C(C0135i c0135i, InterfaceC5122Z interfaceC5122Z, C5128c0 c5128c0, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f430s = c0135i;
        this.f431t = interfaceC5122Z;
        this.f432u = c5128c0;
        this.f433v = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0111C) mo4m((InterfaceC2717d) obj2, (InterfaceC9517h) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0111C c0111c = new C0111C(this.f430s, this.f431t, this.f432u, this.f433v, interfaceC2717d);
        c0111c.f429r = obj;
        return c0111c;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C12391m c12391m;
        C12391m c12391m2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f428q;
        C0135i c0135i = this.f430s;
        InterfaceC5122Z interfaceC5122Z = this.f431t;
        InterfaceC5122Z interfaceC5122Z2 = this.f433v;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC9517h interfaceC9517h = (InterfaceC9517h) this.f429r;
                int size = ((List) interfaceC5122Z.getValue()).size();
                C5128c0 c5128c0 = this.f432u;
                if (size > 1) {
                    c5128c0.m8387g(0.0f);
                    c12391m = (C12391m) AbstractC1147p.m2308T0((List) interfaceC5122Z.getValue());
                    AbstractC5444k.m9025e(c12391m);
                    c0135i.m365g(c12391m);
                    c0135i.m365g((C12391m) ((List) interfaceC5122Z.getValue()).get(((List) interfaceC5122Z.getValue()).size() - 2));
                } else {
                    c12391m = null;
                }
                C0110B c0110b = new C0110B(interfaceC5122Z, interfaceC5122Z2, c5128c0, 0);
                this.f429r = c12391m;
                this.f428q = 1;
                if (interfaceC9517h.mo5838b(c0110b, this) == enumC2975a) {
                    return enumC2975a;
                }
                c12391m2 = c12391m;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c12391m2 = (C12391m) this.f429r;
                AbstractC4759u.m7881Y(obj);
            }
            if (((List) interfaceC5122Z.getValue()).size() > 1) {
                interfaceC5122Z2.setValue(Boolean.FALSE);
                AbstractC5444k.m9025e(c12391m2);
                c0135i.mo364e(c12391m2, false);
            }
        } catch (CancellationException unused) {
            if (((List) interfaceC5122Z.getValue()).size() > 1) {
                interfaceC5122Z2.setValue(Boolean.FALSE);
            }
        }
        return C0900B.f3255a;
    }
}
