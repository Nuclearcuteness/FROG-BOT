package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: T.q3 */
/* loaded from: classes3.dex */
public final class C4413q3 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C4418r3 f17017n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f17018o;

    /* renamed from: p */
    public final /* synthetic */ float f17019p;

    /* renamed from: q */
    public final /* synthetic */ long f17020q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4413q3(C4418r3 c4418r3, InterfaceC7738q interfaceC7738q, float f8, long j8, int i8) {
        super(2);
        this.f17017n = c4418r3;
        this.f17018o = interfaceC7738q;
        this.f17019p = f8;
        this.f17020q = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(3073);
        InterfaceC7738q interfaceC7738q = this.f17018o;
        this.f17017n.m7510a(interfaceC7738q, this.f17019p, this.f17020q, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
