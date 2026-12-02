package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.C7735n;

/* renamed from: T.j3 */
/* loaded from: classes3.dex */
public final class C4378j3 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ boolean f16840n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f16841o;

    /* renamed from: p */
    public final /* synthetic */ C7735n f16842p;

    /* renamed from: q */
    public final /* synthetic */ boolean f16843q;

    /* renamed from: r */
    public final /* synthetic */ C6928a f16844r;

    /* renamed from: s */
    public final /* synthetic */ long f16845s;

    /* renamed from: t */
    public final /* synthetic */ long f16846t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4378j3(int i8, long j8, long j9, InterfaceC5040a interfaceC5040a, C6928a c6928a, C7735n c7735n, boolean z8, boolean z9) {
        super(2);
        this.f16840n = z8;
        this.f16841o = interfaceC5040a;
        this.f16842p = c7735n;
        this.f16843q = z9;
        this.f16844r = c6928a;
        this.f16845s = j8;
        this.f16846t = j9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(24577);
        C6928a c6928a = this.f16844r;
        long j8 = this.f16845s;
        boolean z8 = this.f16840n;
        InterfaceC5040a interfaceC5040a = this.f16841o;
        C7735n c7735n = this.f16842p;
        boolean z9 = this.f16843q;
        AbstractC4403o3.m7499b(m8587h0, j8, this.f16846t, interfaceC5040a, (C5155q) obj, c6928a, c7735n, z8, z9);
        return C0900B.f3255a;
    }
}
