package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: T.d2 */
/* loaded from: classes3.dex */
public final class C4347d2 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7738q f16573n;

    /* renamed from: o */
    public final /* synthetic */ long f16574o;

    /* renamed from: p */
    public final /* synthetic */ long f16575p;

    /* renamed from: q */
    public final /* synthetic */ int f16576q;

    /* renamed from: r */
    public final /* synthetic */ float f16577r;

    /* renamed from: s */
    public final /* synthetic */ int f16578s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4347d2(float f8, int i8, int i9, int i10, long j8, long j9, InterfaceC7738q interfaceC7738q) {
        super(2);
        this.f16573n = interfaceC7738q;
        this.f16574o = j8;
        this.f16575p = j9;
        this.f16576q = i8;
        this.f16577r = f8;
        this.f16578s = i10;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(7);
        long j8 = this.f16575p;
        int i8 = this.f16578s;
        InterfaceC7738q interfaceC7738q = this.f16573n;
        long j9 = this.f16574o;
        int i9 = this.f16576q;
        AbstractC4352e2.m7459d(this.f16577r, i9, m8587h0, i8, j9, j8, (C5155q) obj, interfaceC7738q);
        return C0900B.f3255a;
    }
}
