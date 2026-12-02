package p091K4;

import java.io.IOException;
import p041E6.C0900B;
import p042E7.C0937j;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.C5457x;
import p293h7.C7691l;
import p449z7.C12476J;
import p449z7.InterfaceC12489j;

/* renamed from: K4.d1 */
/* loaded from: classes.dex */
public final class C2393d1 implements InterfaceC5042c, InterfaceC12489j {

    /* renamed from: m */
    public final /* synthetic */ int f8673m;

    /* renamed from: n */
    public final C0937j f8674n;

    /* renamed from: o */
    public final Object f8675o;

    public /* synthetic */ C2393d1(C0937j c0937j, Object obj, int i8) {
        this.f8673m = i8;
        this.f8674n = c0937j;
        this.f8675o = obj;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f8673m) {
            case 0:
                this.f8674n.m2008d();
                C12476J c12476j = (C12476J) ((C5457x) this.f8675o).f22113m;
                if (c12476j != null) {
                    c12476j.close();
                }
                break;
            default:
                try {
                    this.f8674n.m2008d();
                } catch (Throwable unused) {
                }
                break;
        }
        return C0900B.f3255a;
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: f */
    public void mo435f(C0937j c0937j, IOException iOException) {
        if (c0937j.f3331B) {
            return;
        }
        ((C7691l) this.f8675o).mo623k(AbstractC4759u.m7903z(iOException));
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: p */
    public void mo445p(C0937j c0937j, C12476J c12476j) {
        ((C7691l) this.f8675o).mo623k(c12476j);
    }
}
