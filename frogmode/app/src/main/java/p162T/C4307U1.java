package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: T.U1 */
/* loaded from: classes3.dex */
public final class C4307U1 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f16326n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f16327o;

    /* renamed from: p */
    public final /* synthetic */ long f16328p;

    /* renamed from: q */
    public final /* synthetic */ float f16329q;

    /* renamed from: r */
    public final /* synthetic */ long f16330r;

    /* renamed from: s */
    public final /* synthetic */ int f16331s;

    /* renamed from: t */
    public final /* synthetic */ float f16332t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4307U1(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, long j8, float f8, long j9, int i8, float f9, int i9) {
        super(2);
        this.f16326n = interfaceC5040a;
        this.f16327o = interfaceC7738q;
        this.f16328p = j8;
        this.f16329q = f8;
        this.f16330r = j9;
        this.f16331s = i8;
        this.f16332t = f9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(3073);
        float f8 = this.f16329q;
        long j8 = this.f16330r;
        AbstractC4352e2.m7456a(this.f16326n, this.f16327o, this.f16328p, f8, j8, this.f16331s, this.f16332t, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
