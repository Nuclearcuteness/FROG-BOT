package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: T.W1 */
/* loaded from: classes3.dex */
public final class C4315W1 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7738q f16385n;

    /* renamed from: o */
    public final /* synthetic */ long f16386o;

    /* renamed from: p */
    public final /* synthetic */ float f16387p;

    /* renamed from: q */
    public final /* synthetic */ long f16388q;

    /* renamed from: r */
    public final /* synthetic */ int f16389r;

    /* renamed from: s */
    public final /* synthetic */ int f16390s;

    /* renamed from: t */
    public final /* synthetic */ int f16391t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4315W1(float f8, int i8, int i9, int i10, long j8, long j9, InterfaceC7738q interfaceC7738q) {
        super(2);
        this.f16385n = interfaceC7738q;
        this.f16386o = j8;
        this.f16387p = f8;
        this.f16388q = j9;
        this.f16389r = i8;
        this.f16390s = i9;
        this.f16391t = i10;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f16390s | 1);
        float f8 = this.f16387p;
        int i8 = this.f16391t;
        InterfaceC7738q interfaceC7738q = this.f16385n;
        long j8 = this.f16386o;
        long j9 = this.f16388q;
        AbstractC4352e2.m7457b(f8, this.f16389r, m8587h0, i8, j8, j9, (C5155q) obj, interfaceC7738q);
        return C0900B.f3255a;
    }
}
