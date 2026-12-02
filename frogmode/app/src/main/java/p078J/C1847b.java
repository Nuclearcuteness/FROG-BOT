package p078J;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: J.b */
/* loaded from: classes3.dex */
public final class C1847b extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7738q f6605n;

    /* renamed from: o */
    public final /* synthetic */ int f6606o;

    /* renamed from: p */
    public final /* synthetic */ int f6607p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1847b(InterfaceC7738q interfaceC7738q, int i8, int i9) {
        super(2);
        this.f6605n = interfaceC7738q;
        this.f6606o = i8;
        this.f6607p = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        AbstractC1853e.m3914b(AbstractC5157r.m8587h0(this.f6606o | 1), this.f6607p, (C5155q) obj, this.f6605n);
        return C0900B.f3255a;
    }
}
