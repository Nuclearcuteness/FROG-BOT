package p162T;

import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.C7735n;

/* renamed from: T.A */
/* loaded from: classes3.dex */
public final class C4213A extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ float f15794n;

    /* renamed from: o */
    public final /* synthetic */ float f15795o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4213A(float f8, float f9) {
        super(2);
        this.f15794n = f8;
        this.f15795o = f9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC0254s.m583a(AbstractC6079e.m10222m(C7735n.f31624m, this.f15794n, this.f15795o), c5155q, 0);
        }
        return C0900B.f3255a;
    }
}
