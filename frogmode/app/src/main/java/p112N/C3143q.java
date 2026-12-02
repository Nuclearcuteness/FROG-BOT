package p112N;

import p041E6.InterfaceC0908g;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: N.q */
/* loaded from: classes3.dex */
public final class C3143q extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ C3139m f11258n;

    /* renamed from: o */
    public final /* synthetic */ int f11259o;

    /* renamed from: p */
    public final /* synthetic */ int f11260p;

    /* renamed from: q */
    public final /* synthetic */ C3113J f11261q;

    /* renamed from: r */
    public final /* synthetic */ Object f11262r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3143q(C3139m c3139m, int i8, int i9, C3113J c3113j, InterfaceC0908g interfaceC0908g) {
        super(0);
        this.f11258n = c3139m;
        this.f11259o = i8;
        this.f11260p = i9;
        this.f11261q = c3113j;
        this.f11262r = interfaceC0908g;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [E6.g, java.lang.Object] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        int intValue = ((Number) this.f11262r.getValue()).intValue();
        C3113J c3113j = this.f11261q;
        boolean z8 = c3113j.m5487b() == 1;
        C3139m c3139m = this.f11258n;
        C3613I c3613i = (C3613I) c3139m.f11244e;
        int i8 = this.f11259o;
        long m6709l = c3613i.m6709l(i8);
        int i9 = C3616L.f13120c;
        int i10 = (int) (m6709l >> 32);
        int m6703f = c3613i.m6703f(i10);
        int i11 = c3613i.f13106b.f13175f;
        if (m6703f != intValue) {
            i10 = intValue >= i11 ? c3613i.m6706i(i11 - 1) : c3613i.m6706i(intValue);
        }
        int i12 = (int) (m6709l & 4294967295L);
        if (c3613i.m6703f(i12) != intValue) {
            i12 = intValue >= i11 ? c3613i.m6702e(i11 - 1, false) : c3613i.m6702e(intValue, false);
        }
        int i13 = this.f11260p;
        if (i10 == i13) {
            return c3139m.m5529a(i12);
        }
        if (i12 == i13) {
            return c3139m.m5529a(i10);
        }
        if (!(c3113j.f11144n ^ z8) ? i8 >= i10 : i8 > i12) {
            i10 = i12;
        }
        return c3139m.m5529a(i10);
    }
}
