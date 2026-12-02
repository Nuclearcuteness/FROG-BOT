package p189W0;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p359p0.C10506N;

/* renamed from: W0.d */
/* loaded from: classes3.dex */
public final class C5190d extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C5190d f20903o = new C5190d(1, 0);

    /* renamed from: p */
    public static final C5190d f20904p = new C5190d(1, 1);

    /* renamed from: q */
    public static final C5190d f20905q = new C5190d(1, 2);

    /* renamed from: n */
    public final /* synthetic */ int f20906n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5190d(int i8, int i9) {
        super(i8);
        this.f20906n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final /* synthetic */ Object mo350c(Object obj) {
        switch (this.f20906n) {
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
