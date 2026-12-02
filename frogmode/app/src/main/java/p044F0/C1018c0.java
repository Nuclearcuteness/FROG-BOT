package p044F0;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: F0.c0 */
/* loaded from: classes3.dex */
public final class C1018c0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7738q f3656n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5044e f3657o;

    /* renamed from: p */
    public final /* synthetic */ int f3658p;

    /* renamed from: q */
    public final /* synthetic */ int f3659q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1018c0(InterfaceC7738q interfaceC7738q, InterfaceC5044e interfaceC5044e, int i8, int i9) {
        super(2);
        this.f3656n = interfaceC7738q;
        this.f3657o = interfaceC5044e;
        this.f3658p = i8;
        this.f3659q = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f3658p | 1);
        InterfaceC5044e interfaceC5044e = this.f3657o;
        int i8 = this.f3659q;
        AbstractC1022e0.m2125c(this.f3656n, interfaceC5044e, (C5155q) obj, m8587h0, i8);
        return C0900B.f3255a;
    }
}
