package p170U;

import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p407v.C11394r0;

/* renamed from: U.Q */
/* loaded from: classes3.dex */
public final class C4605Q extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f17852n;

    /* renamed from: o */
    public final /* synthetic */ C11394r0 f17853o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4605Q(C11394r0 c11394r0, int i8) {
        super(0);
        this.f17852n = i8;
        this.f17853o = c11394r0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f17852n) {
            case 0:
                return Boolean.valueOf(((Number) this.f17853o.f48342v.getValue()).floatValue() > 0.0f);
            default:
                return Boolean.valueOf(((Number) this.f17853o.f48342v.getValue()).floatValue() > 0.0f);
        }
    }
}
