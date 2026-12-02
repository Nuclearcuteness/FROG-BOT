package p162T;

import p041E6.C0900B;
import p069I.AbstractC1517a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.C7735n;

/* renamed from: T.B */
/* loaded from: classes3.dex */
public final class C4218B extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C4223C f15804n;

    /* renamed from: o */
    public final /* synthetic */ C7735n f15805o;

    /* renamed from: p */
    public final /* synthetic */ float f15806p;

    /* renamed from: q */
    public final /* synthetic */ float f15807q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC1517a f15808r;

    /* renamed from: s */
    public final /* synthetic */ long f15809s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4218B(C4223C c4223c, C7735n c7735n, float f8, float f9, AbstractC1517a abstractC1517a, long j8, int i8) {
        super(2);
        this.f15804n = c4223c;
        this.f15805o = c7735n;
        this.f15806p = f8;
        this.f15807q = f9;
        this.f15808r = abstractC1517a;
        this.f15809s = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(196609);
        float f8 = this.f15806p;
        float f9 = this.f15807q;
        this.f15804n.m7381a(this.f15805o, f8, f9, this.f15808r, this.f15809s, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
