package p278g1;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: g1.k */
/* loaded from: classes3.dex */
public final class C7384k extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: o */
    public static final C7384k f30266o = new C7384k(2, 0);

    /* renamed from: p */
    public static final C7384k f30267p = new C7384k(2, 1);

    /* renamed from: n */
    public final /* synthetic */ int f30268n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7384k(int i8, int i9) {
        super(i8);
        this.f30268n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f30268n) {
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
