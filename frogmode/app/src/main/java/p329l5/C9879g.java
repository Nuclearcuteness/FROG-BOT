package p329l5;

import com.google.android.gms.internal.cast.AbstractC6577C;
import com.google.android.gms.internal.cast.AbstractC6689e;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: l5.g */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9879g implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42075m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f42076n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f42077o;

    public /* synthetic */ C9879g(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, int i8, int i9) {
        this.f42075m = i9;
        this.f42076n = interfaceC5040a;
        this.f42077o = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f42075m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC6689e.m11958a(this.f42076n, this.f42077o, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                AbstractC6577C.m11721i(this.f42076n, this.f42077o, c5155q, AbstractC5157r.m8587h0(1));
                break;
        }
        return C0900B.f3255a;
    }
}
