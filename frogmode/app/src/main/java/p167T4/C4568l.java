package p167T4;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p300i5.C7830D5;
import p340m7.C10207e;
import p342n0.EnumC10262u;
import p415w.C11633D0;

/* renamed from: T4.l */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4568l implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f17720m = 1;

    /* renamed from: n */
    public final /* synthetic */ C10207e f17721n;

    /* renamed from: o */
    public final /* synthetic */ C11633D0 f17722o;

    public /* synthetic */ C4568l(C10207e c10207e, C11633D0 c11633d0) {
        this.f17721n = c10207e;
        this.f17722o = c11633d0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f17720m) {
            case 0:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                if (enumC10262u.m16368b()) {
                    C11633D0 c11633d0 = this.f17722o;
                    if (c11633d0.f49301a.m8389f() > 0) {
                        AbstractC7635F.m13243x(this.f17721n, null, null, new C4573q(c11633d0, null), 3);
                    }
                }
                break;
            default:
                AbstractC7635F.m13243x(this.f17721n, null, null, new C7830D5(this.f17722o, null), 3);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4568l(C11633D0 c11633d0, C10207e c10207e) {
        this.f17722o = c11633d0;
        this.f17721n = c10207e;
    }
}
