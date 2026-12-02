package p112N;

import p041E6.C0900B;
import p078J.EnumC1835V;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p333m0.AbstractC10102f;

/* renamed from: N.e */
/* loaded from: classes3.dex */
public final class C3131e extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC3138l f11219n;

    /* renamed from: o */
    public final /* synthetic */ boolean f11220o;

    /* renamed from: p */
    public final /* synthetic */ boolean f11221p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3131e(InterfaceC3138l interfaceC3138l, boolean z8, boolean z9) {
        super(1);
        this.f11219n = interfaceC3138l;
        this.f11220o = z8;
        this.f11221p = z9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C3223k c3223k = (C3223k) obj;
        long mo3871a = this.f11219n.mo3871a();
        c3223k.m5610h(AbstractC3104A.f11120c, new C3152z(this.f11220o ? EnumC1835V.f6567n : EnumC1835V.f6568o, mo3871a, this.f11221p ? 1 : 3, AbstractC10102f.m16064l0(mo3871a)));
        return C0900B.f3255a;
    }
}
