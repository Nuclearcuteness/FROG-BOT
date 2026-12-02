package p333m0;

import p041E6.C0900B;
import p100L4.C2792A;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p359p0.AbstractC10513V;
import p359p0.C10516Y;
import p359p0.C10542r;

/* renamed from: m0.a */
/* loaded from: classes3.dex */
public final class C10097a extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ float f43258n;

    /* renamed from: o */
    public final /* synthetic */ float f43259o;

    /* renamed from: p */
    public final /* synthetic */ int f43260p;

    /* renamed from: q */
    public final /* synthetic */ boolean f43261q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10097a(float f8, float f9, int i8, boolean z8) {
        super(1);
        this.f43258n = f8;
        this.f43259o = f9;
        this.f43260p = i8;
        this.f43261q = z8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C2792A c2792a = AbstractC10513V.f44630a;
        C10516Y c10516y = (C10516Y) obj;
        float mo615b = c10516y.f44640E.mo615b() * this.f43258n;
        float mo615b2 = c10516y.f44640E.mo615b() * this.f43259o;
        c10516y.m16926h((mo615b <= 0.0f || mo615b2 <= 0.0f) ? null : new C10542r(mo615b, mo615b2, this.f43260p));
        c10516y.m16933o(c2792a);
        c10516y.m16924f(this.f43261q);
        return C0900B.f3255a;
    }
}
