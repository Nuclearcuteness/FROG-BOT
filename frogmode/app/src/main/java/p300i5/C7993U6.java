package p300i5;

import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p100L4.EnumC2932r;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5115V0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.C6457l;
import p290h4.C7575f;
import p290h4.C7577h;
import p320k5.EnumC9062H4;
import p329l5.AbstractC9778V1;
import p342n0.EnumC10262u;
import p442z0.AbstractC12295c;

/* renamed from: i5.U6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7993U6 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f33517m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f33518n;

    public /* synthetic */ C7993U6(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f33517m = i8;
        this.f33518n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f33518n;
        switch (this.f33517m) {
            case 0:
                EnumC2932r enumC2932r = (EnumC2932r) obj;
                AbstractC5444k.m9028h(enumC2932r, "it");
                interfaceC5122Z.setValue(enumC2932r);
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                interfaceC5122Z.setValue(bool);
                break;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                float f8 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(num);
                break;
            case 3:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                float f9 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(str);
                break;
            case 4:
                EnumC8040a enumC8040a = (EnumC8040a) obj;
                AbstractC5444k.m9028h(enumC8040a, "it");
                float f10 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(enumC8040a);
                break;
            case 5:
                float f11 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue((String) obj);
                break;
            case 6:
                EnumC8040a enumC8040a2 = (EnumC8040a) obj;
                AbstractC5444k.m9028h(enumC8040a2, "it");
                float f12 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(enumC8040a2);
                break;
            case 7:
                float f13 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue((String) obj);
                break;
            case 8:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                interfaceC5122Z.setValue(bool2);
                break;
            case 9:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                interfaceC5122Z.setValue(bool3);
                break;
            case 10:
                Integer num2 = (Integer) obj;
                num2.getClass();
                interfaceC5122Z.setValue(num2);
                break;
            case 11:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                interfaceC5122Z.setValue(str2);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                float f14 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                float f15 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(Boolean.valueOf(booleanValue));
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                float f16 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue((InterfaceC5040a) obj);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                float f17 = AbstractC7985T7.f33415a;
                interfaceC5122Z.setValue(bool4);
                break;
            case 16:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                interfaceC5122Z.setValue(bool5);
                break;
            case 17:
                AbstractC5444k.m9028h((C7577h) obj, "it");
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 18:
                AbstractC5444k.m9028h((C7575f) obj, "it");
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 19:
                break;
            case 20:
                Integer num3 = (Integer) obj;
                num3.getClass();
                interfaceC5122Z.setValue(num3);
                break;
            case 21:
                Boolean bool6 = (Boolean) obj;
                bool6.booleanValue();
                interfaceC5122Z.setValue(bool6);
                break;
            case 22:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "it");
                interfaceC5122Z.setValue(str3);
                break;
            case 23:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u.m16368b()));
                break;
            case 24:
                AbstractC5444k.m9028h((C7577h) obj, "it");
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 25:
                interfaceC5122Z.setValue(new C6457l(((C6457l) obj).f25998a));
                break;
            case 26:
                AbstractC5444k.m9028h((C7577h) obj, "it");
                C5115V0 c5115v0 = AbstractC9778V1.f41423a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 27:
                Boolean bool7 = (Boolean) obj;
                bool7.booleanValue();
                interfaceC5122Z.setValue(bool7);
                break;
            case 28:
                EnumC9062H4 enumC9062H4 = (EnumC9062H4) obj;
                AbstractC5444k.m9028h(enumC9062H4, "it");
                interfaceC5122Z.setValue(enumC9062H4);
                break;
            default:
                EnumC9062H4 enumC9062H42 = (EnumC9062H4) obj;
                AbstractC5444k.m9028h(enumC9062H42, "it");
                interfaceC5122Z.setValue(enumC9062H42);
                break;
        }
        return c0900b;
    }
}
