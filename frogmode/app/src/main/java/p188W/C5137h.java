package p188W;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;

/* renamed from: W.h */
/* loaded from: classes.dex */
public final class C5137h extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: o */
    public static final C5137h f20676o = new C5137h(2, 0);

    /* renamed from: p */
    public static final C5137h f20677p = new C5137h(2, 1);

    /* renamed from: n */
    public final /* synthetic */ int f20678n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5137h(int i8, int i9) {
        super(i8);
        this.f20678n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f20678n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                }
                break;
        }
        return C0900B.f3255a;
    }
}
