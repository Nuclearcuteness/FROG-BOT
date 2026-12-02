package p150R4;

import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p290h4.C7575f;
import p342n0.EnumC10262u;
import p359p0.C10516Y;

/* renamed from: R4.t */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3952t implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f14501m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f14502n;

    public /* synthetic */ C3952t(int i8, InterfaceC5040a interfaceC5040a) {
        this.f14501m = i8;
        this.f14502n = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f14501m) {
            case 0:
                ((Boolean) obj).booleanValue();
                this.f14502n.mo15a();
                break;
            case 1:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                c10516y.m16921a(1.0f - ((Number) this.f14502n.mo15a()).floatValue());
                break;
            case 2:
                C10516Y c10516y2 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y2, "$this$graphicsLayer");
                c10516y2.m16921a(AbstractC3487a.m6300D((((Number) this.f14502n.mo15a()).floatValue() - 0.35f) / 0.65f, 0.0f, 1.0f));
                break;
            case 3:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                if (enumC10262u.m16368b() || enumC10262u.m16367a()) {
                    this.f14502n.mo15a();
                }
                break;
            case 4:
                this.f14502n.mo15a();
                break;
            case 5:
                EnumC10262u enumC10262u2 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u2, "it");
                if (enumC10262u2.m16368b()) {
                    this.f14502n.mo15a();
                }
                break;
            case 6:
                this.f14502n.mo15a();
                break;
            case 7:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Play");
                AbstractC3234v.m5634e(c3223k, "Play", new C3954t1(14, this.f14502n));
                break;
            case 8:
                this.f14502n.mo15a();
                break;
            case 9:
                AbstractC5444k.m9028h((C7575f) obj, "it");
                this.f14502n.mo15a();
                break;
            default:
                AbstractC5444k.m9028h((C7575f) obj, "it");
                this.f14502n.mo15a();
                break;
        }
        return C0900B.f3255a;
    }
}
