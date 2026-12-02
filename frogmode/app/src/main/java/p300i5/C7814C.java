package p300i5;

import p041E6.C0900B;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3213a;
import p121O0.C3219g;
import p121O0.C3223k;
import p125O4.C3356a2;
import p150R4.C3874d1;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p241b7.C6429a;

/* renamed from: i5.C */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7814C implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f32012m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f32013n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f32014o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f32015p;

    public /* synthetic */ C7814C(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, int i8) {
        this.f32012m = i8;
        this.f32013n = interfaceC5122Z;
        this.f32014o = interfaceC5122Z2;
        this.f32015p = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f32012m) {
            case 0:
                C3356a2 c3356a2 = (C3356a2) obj;
                AbstractC5444k.m9028h(c3356a2, "target");
                this.f32013n.setValue(Boolean.FALSE);
                this.f32014o.setValue(c3356a2.f12094a);
                this.f32015p.setValue(null);
                break;
            case 1:
                C3356a2 c3356a22 = (C3356a2) obj;
                AbstractC5444k.m9028h(c3356a22, "target");
                this.f32013n.setValue(Boolean.TRUE);
                this.f32014o.setValue(c3356a22.f12094a);
                this.f32015p.setValue(null);
                break;
            default:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5638i(c3223k, new C3219g(((Number) this.f32013n.getValue()).floatValue(), new C6429a(0.0f, 1.0f), 19));
                c3223k.m5610h(AbstractC3222j.f11602g, new C3213a(null, new C3874d1(this.f32014o, this.f32015p, 25)));
                break;
        }
        return C0900B.f3255a;
    }
}
