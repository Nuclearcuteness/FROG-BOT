package p091K4;

import java.io.IOException;
import p042E7.C0937j;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p293h7.C7691l;
import p449z7.AbstractC12477K;
import p449z7.C12476J;
import p449z7.InterfaceC12489j;

/* renamed from: K4.j3 */
/* loaded from: classes3.dex */
public final class C2479j3 implements InterfaceC12489j {

    /* renamed from: m */
    public final /* synthetic */ int f8966m;

    /* renamed from: n */
    public final /* synthetic */ C7691l f8967n;

    /* renamed from: o */
    public final /* synthetic */ String f8968o;

    public /* synthetic */ C2479j3(C7691l c7691l, String str, int i8) {
        this.f8966m = i8;
        this.f8967n = c7691l;
        this.f8968o = str;
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: f */
    public final void mo435f(C0937j c0937j, IOException iOException) {
        switch (this.f8966m) {
            case 0:
                AbstractC5444k.m9028h(c0937j, "call");
                this.f8967n.mo623k(AbstractC4759u.m7903z(iOException));
                break;
            default:
                AbstractC5444k.m9028h(c0937j, "call");
                this.f8967n.mo623k(AbstractC4759u.m7903z(iOException));
                break;
        }
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: p */
    public final void mo445p(C0937j c0937j, C12476J c12476j) {
        switch (this.f8966m) {
            case 0:
                C7691l c7691l = this.f8967n;
                AbstractC5444k.m9028h(c0937j, "call");
                try {
                    String str = this.f8968o;
                    try {
                        if (!c12476j.m19739e()) {
                            throw new IOException("HTTP " + c12476j.f52603p + " fetching " + str);
                        }
                        AbstractC12477K abstractC12477K = c12476j.f52606s;
                        String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                        if (m19744m == null) {
                            m19744m = "";
                        }
                        c12476j.close();
                        c7691l.mo623k(m19744m);
                        return;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } catch (Exception e3) {
                    c7691l.mo623k(AbstractC4759u.m7903z(e3));
                    return;
                }
            default:
                C7691l c7691l2 = this.f8967n;
                AbstractC5444k.m9028h(c0937j, "call");
                try {
                    String str2 = this.f8968o;
                    try {
                        if (!c12476j.m19739e()) {
                            throw new IOException("HTTP " + c12476j.f52603p + " fetching " + str2);
                        }
                        AbstractC12477K abstractC12477K2 = c12476j.f52606s;
                        String m19744m2 = abstractC12477K2 != null ? abstractC12477K2.m19744m() : null;
                        if (m19744m2 == null) {
                            m19744m2 = "";
                        }
                        c12476j.close();
                        c7691l2.mo623k(m19744m2);
                        return;
                    } finally {
                    }
                } catch (Exception e8) {
                    c7691l2.mo623k(AbstractC4759u.m7903z(e8));
                    return;
                }
        }
    }
}
