package p017C;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p432y.InterfaceC12023l0;

/* renamed from: C.F */
/* loaded from: classes3.dex */
public final class C0393F extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C0396I f1333q;

    /* renamed from: r */
    public final /* synthetic */ int f1334r;

    /* renamed from: s */
    public final /* synthetic */ int f1335s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0393F(C0396I c0396i, int i8, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1333q = c0396i;
        this.f1334r = i8;
        this.f1335s = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0393F c0393f = (C0393F) mo4m((InterfaceC2717d) obj2, (InterfaceC12023l0) obj);
        C0900B c0900b = C0900B.f3255a;
        c0393f.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0393F(this.f1333q, this.f1334r, this.f1335s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f1333q.m968k(this.f1334r, this.f1335s);
        return C0900B.f3255a;
    }
}
