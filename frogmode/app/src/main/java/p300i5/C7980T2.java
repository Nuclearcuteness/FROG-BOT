package p300i5;

import p041E6.C0900B;
import p150R4.C3926n3;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p261e0.AbstractC6929b;
import p261e0.C6928a;

/* renamed from: i5.T2 */
/* loaded from: classes3.dex */
public final class C7980T2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f33371m;

    /* renamed from: n */
    public final /* synthetic */ C8144k3 f33372n;

    /* renamed from: o */
    public final /* synthetic */ C6928a f33373o;

    public /* synthetic */ C7980T2(C8144k3 c8144k3, C6928a c6928a, int i8) {
        this.f33371m = i8;
        this.f33372n = c8144k3;
        this.f33373o = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f33371m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC5157r.m8572a(AbstractC8154l3.f34756a.mo8381a(this.f33372n), AbstractC6929b.m12224b(-2054364951, new C3926n3(this.f33373o, 9), c5155q), c5155q, 56);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC5157r.m8572a(AbstractC8154l3.f34756a.mo8381a(this.f33372n), AbstractC6929b.m12224b(-946991616, new C3926n3(this.f33373o, 11), c5155q2), c5155q2, 56);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
