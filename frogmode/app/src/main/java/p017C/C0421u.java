package p017C;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: C.u */
/* loaded from: classes3.dex */
public final class C0421u extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C0421u f1470o = new C0421u(1, 0);

    /* renamed from: p */
    public static final C0421u f1471p = new C0421u(1, 1);

    /* renamed from: n */
    public final /* synthetic */ int f1472n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0421u(int i8, int i9) {
        super(i8);
        this.f1472n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo350c(Object obj) {
        switch (this.f1472n) {
            case 0:
                return C0900B.f3255a;
            default:
                ((Number) obj).intValue();
                return null;
        }
    }
}
