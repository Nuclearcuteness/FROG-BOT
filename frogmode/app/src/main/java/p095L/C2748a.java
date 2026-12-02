package p095L;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p189W0.C5199m;
import p195W6.AbstractC5445l;

/* renamed from: L.a */
/* loaded from: classes3.dex */
public final class C2748a extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C2748a f9754o = new C2748a(1, 0);

    /* renamed from: p */
    public static final C2748a f9755p = new C2748a(1, 1);

    /* renamed from: q */
    public static final C2748a f9756q = new C2748a(1, 2);

    /* renamed from: n */
    public final /* synthetic */ int f9757n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2748a(int i8, int i9) {
        super(i8);
        this.f9757n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final /* synthetic */ Object mo350c(Object obj) {
        switch (this.f9757n) {
            case 0:
                ((Number) obj).longValue();
                break;
            case 1:
                break;
            default:
                int i8 = ((C5199m) obj).f20939a;
                break;
        }
        return C0900B.f3255a;
    }
}
