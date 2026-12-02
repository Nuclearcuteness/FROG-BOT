package p329l5;

import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p290h4.C7575f;
import p395t2.AbstractC10980c;
import p400u0.AbstractC11205b;

/* renamed from: l5.r */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9978r implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f42683m;

    /* renamed from: n */
    public final /* synthetic */ List f42684n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f42685o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f42686p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f42687q;

    public /* synthetic */ C9978r(List list, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f42683m = i8;
        this.f42684n = list;
        this.f42685o = c5130d0;
        this.f42686p = interfaceC5122Z;
        this.f42687q = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f42683m) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "message");
                C5130d0 c5130d0 = this.f42685o;
                int m8389f = c5130d0.m8389f();
                int m2344g0 = AbstractC1148q.m2344g0(this.f42684n);
                InterfaceC5122Z interfaceC5122Z = this.f42686p;
                InterfaceC5122Z interfaceC5122Z2 = this.f42687q;
                if (m8389f < m2344g0) {
                    AbstractC10980c.m17936r(c5130d0, 1);
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    interfaceC5122Z2.setValue("Reconnecting…");
                } else {
                    interfaceC5122Z.setValue(Boolean.TRUE);
                    interfaceC5122Z2.setValue(str);
                }
                break;
            default:
                AbstractC5444k.m9028h((C7575f) obj, "it");
                C5130d0 c5130d02 = this.f42685o;
                c5130d02.m8390g(c5130d02.m8389f() + 1);
                if (c5130d02.m8389f() >= this.f42684n.size()) {
                    this.f42687q.setValue((AbstractC11205b) this.f42686p.getValue());
                }
                break;
        }
        return C0900B.f3255a;
    }
}
