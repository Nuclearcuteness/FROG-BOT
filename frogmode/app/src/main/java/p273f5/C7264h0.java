package p273f5;

import java.util.List;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p091K4.EnumC2302W4;
import p100L4.C2843R0;
import p100L4.C2880c2;
import p100L4.EnumC2904i2;
import p100L4.EnumC2916l2;
import p100L4.EnumC2932r;
import p100L4.EnumC2935s;
import p100L4.EnumC2944v;
import p100L4.EnumC2953y;
import p100L4.EnumC2956z;
import p121O0.C3223k;
import p125O4.C3444s1;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5089I;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p300i5.AbstractC8276x5;
import p300i5.C7837E2;
import p300i5.C8004W;
import p300i5.C8103g2;
import p300i5.C8130j;
import p322k7.C9528m0;
import p342n0.C10257p;
import p342n0.InterfaceC10251j;
import p359p0.C10516Y;
import p423w7.C11852i;
import p442z0.AbstractC12295c;

/* renamed from: f5.h0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7264h0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f29529m;

    public /* synthetic */ C7264h0(int i8) {
        this.f29529m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String str;
        int i8 = 0;
        int i9 = 1;
        C0900B c0900b = C0900B.f3255a;
        switch (this.f29529m) {
            case 0:
                EnumC2302W4 enumC2302W4 = (EnumC2302W4) obj;
                AbstractC5444k.m9028h(enumC2302W4, "it");
                return enumC2302W4.f8345o;
            case 1:
                EnumC2944v enumC2944v = (EnumC2944v) obj;
                AbstractC5444k.m9028h(enumC2944v, "it");
                return enumC2944v.f10639n;
            case 2:
                EnumC2953y enumC2953y = (EnumC2953y) obj;
                AbstractC5444k.m9028h(enumC2953y, "it");
                return enumC2953y.f10675o;
            case 3:
                EnumC2916l2 enumC2916l2 = (EnumC2916l2) obj;
                AbstractC5444k.m9028h(enumC2916l2, "it");
                return enumC2916l2.f10522n;
            case 4:
                EnumC2916l2 enumC2916l22 = (EnumC2916l2) obj;
                AbstractC5444k.m9028h(enumC2916l22, "it");
                int ordinal = enumC2916l22.ordinal();
                if (ordinal == 0) {
                    return "Sized to this device's free storage";
                }
                if (ordinal != 1) {
                    return null;
                }
                return "Seeking back downloads again";
            case 5:
                return AbstractC8276x5.m13820a0(((Float) obj).floatValue());
            case 6:
                if (((Float) obj).floatValue() == 1.0f) {
                    return "Normal";
                }
                return null;
            case 7:
                EnumC2956z enumC2956z = (EnumC2956z) obj;
                AbstractC5444k.m9028h(enumC2956z, "it");
                return enumC2956z.f10685n;
            case 8:
                C3444s1 c3444s1 = (C3444s1) obj;
                return (c3444s1 == null || (str = c3444s1.f12439b) == null) ? "Ask every time" : str;
            case 9:
                C3444s1 c3444s12 = (C3444s1) obj;
                C2880c2 c2880c2 = C2880c2.f10210a;
                String str2 = c3444s12 != null ? c3444s12.f12438a : null;
                if (str2 == null) {
                    str2 = "";
                }
                C9528m0 c9528m0 = C2880c2.f10270k;
                c9528m0.getClass();
                c9528m0.m15773k(null, str2);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2843R0(str2, null), 3);
                return c0900b;
            case 10:
                C3444s1 c3444s13 = (C3444s1) obj;
                if (c3444s13 == null) {
                    return "Android's chooser asks which app opens each episode";
                }
                boolean z8 = c3444s13.f12440c;
                String str3 = c3444s13.f12438a;
                return z8 ? AbstractC5147m.m8427F("Built for a remote · ", str3) : str3;
            case 11:
                EnumC2935s enumC2935s = (EnumC2935s) obj;
                AbstractC5444k.m9028h(enumC2935s, "it");
                return enumC2935s.f10606n;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                EnumC2932r enumC2932r = (EnumC2932r) obj;
                AbstractC5444k.m9028h(enumC2932r, "it");
                return enumC2932r.f10596n;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                List list = (List) obj;
                AbstractC5444k.m9028h(list, "it");
                return ((C7301t1) AbstractC1147p.m2299K0(list)).f29986a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C7283n1 c7283n1 = (C7283n1) obj;
                AbstractC5444k.m9028h(c7283n1, "it");
                return c7283n1.f29686b;
            case AbstractC12295c.f51960e /* 15 */:
                C7283n1 c7283n12 = (C7283n1) obj;
                AbstractC5444k.m9028h(c7283n12, "it");
                return c7283n12.f29687c;
            case 16:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "it");
                return "recent-".concat(str4);
            case 17:
                C7283n1 c7283n13 = (C7283n1) obj;
                AbstractC5444k.m9028h(c7283n13, "it");
                return c7283n13.f29685a + "-" + c7283n13.f29687c;
            case 18:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                return new C7310w1();
            case 19:
                EnumC2904i2 enumC2904i2 = (EnumC2904i2) obj;
                AbstractC5444k.m9028h(enumC2904i2, "it");
                return enumC2904i2.name();
            case 20:
                AbstractC5444k.m9028h((C3223k) obj, "$this$clearAndSetSemantics");
                return c0900b;
            case 21:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3058g(C10257p.f43721c);
                return c0900b;
            case 22:
                InterfaceC10251j interfaceC10251j2 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j2, "$this$focusProperties");
                interfaceC10251j2.mo3052a(C10257p.f43721c);
                return c0900b;
            case 23:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                c10516y.m16925g(1);
                return c0900b;
            case 24:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                return new C8130j(i9);
            case 25:
                InterfaceC10251j interfaceC10251j3 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j3, "$this$focusProperties");
                interfaceC10251j3.mo3055d(false);
                return c0900b;
            case 26:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                c11852i.f50155d = true;
                return c0900b;
            case 27:
                AbstractC5444k.m9028h((C7837E2) obj, "it");
                return c0900b;
            case 28:
                C8004W c8004w = (C8004W) obj;
                AbstractC5444k.m9028h(c8004w, "it");
                return c8004w.f33570b;
            default:
                InterfaceC10251j interfaceC10251j4 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j4, "$this$focusProperties");
                interfaceC10251j4.mo3059h(new C8103g2(i8));
                return c0900b;
        }
    }
}
