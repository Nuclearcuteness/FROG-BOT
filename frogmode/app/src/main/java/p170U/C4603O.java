package p170U;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p359p0.C10516Y;
import p407v.C11394r0;

/* renamed from: U.O */
/* loaded from: classes3.dex */
public final class C4603O extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f17846n;

    /* renamed from: o */
    public final /* synthetic */ C11394r0 f17847o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4603O(C11394r0 c11394r0, int i8) {
        super(1);
        this.f17846n = i8;
        this.f17847o = c11394r0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f17846n) {
            case 0:
                ((C10516Y) obj).m16921a(((Number) this.f17847o.f48342v.getValue()).floatValue());
                break;
            default:
                ((C10516Y) obj).m16921a(((Number) this.f17847o.f48342v.getValue()).floatValue());
                break;
        }
        return C0900B.f3255a;
    }
}
