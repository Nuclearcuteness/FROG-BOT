package p273f5;

import java.util.List;
import p041E6.C0900B;
import p100L4.C2880c2;
import p100L4.EnumC2932r;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p195W6.AbstractC5444k;

/* renamed from: f5.F */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7199F implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f28991m;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f28992n;

    /* renamed from: o */
    public final /* synthetic */ C5136g0 f28993o;

    public /* synthetic */ C7199F(C5136g0 c5136g0, C5136g0 c5136g02, int i8) {
        this.f28991m = i8;
        this.f28992n = c5136g0;
        this.f28993o = c5136g02;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f28993o;
        C5136g0 c5136g02 = this.f28992n;
        switch (this.f28991m) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                EnumC2932r enumC2932r = (EnumC2932r) c5136g02.getValue();
                c5136g02.setValue(null);
                if (booleanValue && enumC2932r != null) {
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    C2880c2.m5176m0(enumC2932r);
                    c5136g0.setValue(null);
                    break;
                } else {
                    C2880c2 c2880c22 = C2880c2.f10210a;
                    C2880c2.m5176m0(EnumC2932r.f10591p);
                    c5136g0.setValue("Storage permission is needed for Device Downloads on Android 9 and earlier.");
                    break;
                }
            default:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                List list = AbstractC7277l1.f29576a;
                c5136g02.setValue(str);
                c5136g0.setValue(null);
                break;
        }
        return c0900b;
    }
}
