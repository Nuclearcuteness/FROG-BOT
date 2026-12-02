package p290h4;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p186V6.InterfaceC5042c;

/* renamed from: h4.r */
/* loaded from: classes.dex */
public final /* synthetic */ class C7587r implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f31327m;

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U f31328n;

    public /* synthetic */ C7587r(AbstractC1007U abstractC1007U, int i8) {
        this.f31327m = i8;
        this.f31328n = abstractC1007U;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        switch (this.f31327m) {
            case 0:
                AbstractC1006T.m2108d(0, 0, abstractC1006T, this.f31328n);
                break;
            default:
                AbstractC1006T.m2110f(0, 0, abstractC1006T, this.f31328n);
                break;
        }
        return C0900B.f3255a;
    }
}
