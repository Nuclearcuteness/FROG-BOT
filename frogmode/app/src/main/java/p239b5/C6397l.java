package p239b5;

import java.util.List;
import p041E6.C0900B;
import p100L4.C2880c2;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p125O4.C3332U2;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p300i5.AbstractC8276x5;
import p322k7.C9528m0;

/* renamed from: b5.l */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6397l implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f25827m;

    /* renamed from: n */
    public final /* synthetic */ int f25828n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f25829o;

    public /* synthetic */ C6397l(int i8, InterfaceC5122Z interfaceC5122Z, int i9) {
        this.f25827m = i9;
        this.f25828n = i8;
        this.f25829o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        int i8 = this.f25828n;
        InterfaceC5122Z interfaceC5122Z = this.f25829o;
        switch (this.f25827m) {
            case 0:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, ((String) interfaceC5122Z.getValue()).length() + " of " + i8 + " digits entered");
                break;
            case 1:
                C3332U2.m5900b(((Long) obj).longValue(), false);
                List list = AbstractC8276x5.f35673a;
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    C2880c2.m5186r0(i8, (Long) ((C9528m0) C3332U2.f11978b.f40064m).getValue());
                    break;
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                List list2 = AbstractC8276x5.f35673a;
                interfaceC5122Z.setValue(bool);
                C2880c2 c2880c22 = C2880c2.f10210a;
                Object value = ((C9528m0) C3332U2.f11978b.f40064m).getValue();
                ((Number) value).longValue();
                if (!booleanValue) {
                    value = null;
                }
                C2880c2.m5186r0(i8, (Long) value);
                break;
        }
        return c0900b;
    }
}
