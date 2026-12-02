package p189W0;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p359p0.C10506N;

/* renamed from: W0.e */
/* loaded from: classes.dex */
public final class C5191e extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C5191e f20907o = new C5191e(1, 0);

    /* renamed from: p */
    public static final C5191e f20908p = new C5191e(1, 1);

    /* renamed from: q */
    public static final C5191e f20909q = new C5191e(1, 2);

    /* renamed from: n */
    public final /* synthetic */ int f20910n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5191e(int i8, int i9) {
        super(i8);
        this.f20910n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final /* synthetic */ Object mo350c(Object obj) {
        switch (this.f20910n) {
            case 0:
                float[] fArr = ((C10506N) obj).f44621a;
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
