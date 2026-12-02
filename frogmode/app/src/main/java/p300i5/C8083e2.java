package p300i5;

import java.util.List;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p100L4.EnumC2935s;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p342n0.EnumC10262u;
import p442z0.AbstractC12295c;

/* renamed from: i5.e2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8083e2 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f34189m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f34190n;

    public /* synthetic */ C8083e2(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f34189m = i8;
        this.f34190n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8 = 4;
        boolean z8 = true;
        int i9 = 0;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f34190n;
        switch (this.f34189m) {
            case 0:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u.m16367a()));
                break;
            case 1:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                while (i9 < length) {
                    char charAt = str.charAt(i9);
                    if (Character.isDigit(charAt)) {
                        sb.append(charAt);
                    }
                    i9++;
                }
                interfaceC5122Z.setValue(AbstractC7049p.m12332D1(3, sb.toString()));
                break;
            case 2:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                StringBuilder sb2 = new StringBuilder();
                int length2 = str2.length();
                while (i9 < length2) {
                    char charAt2 = str2.charAt(i9);
                    if (Character.isDigit(charAt2)) {
                        sb2.append(charAt2);
                    }
                    i9++;
                }
                interfaceC5122Z.setValue(AbstractC7049p.m12332D1(4, sb2.toString()));
                break;
            case 3:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "it");
                interfaceC5122Z.setValue(str3);
                break;
            case 4:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "it");
                interfaceC5122Z.setValue(str4);
                break;
            case 5:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "it");
                StringBuilder sb3 = new StringBuilder();
                int length3 = str5.length();
                while (i9 < length3) {
                    char charAt3 = str5.charAt(i9);
                    if (Character.isDigit(charAt3)) {
                        sb3.append(charAt3);
                    }
                    i9++;
                }
                interfaceC5122Z.setValue(AbstractC7049p.m12332D1(3, sb3.toString()));
                break;
            case 6:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "it");
                StringBuilder sb4 = new StringBuilder();
                int length4 = str6.length();
                while (i9 < length4) {
                    char charAt4 = str6.charAt(i9);
                    if (Character.isDigit(charAt4)) {
                        sb4.append(charAt4);
                    }
                    i9++;
                }
                interfaceC5122Z.setValue(AbstractC7049p.m12332D1(4, sb4.toString()));
                break;
            case 7:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "it");
                interfaceC5122Z.setValue(str7);
                break;
            case 8:
                String str8 = (String) obj;
                AbstractC5444k.m9028h(str8, "it");
                interfaceC5122Z.setValue(str8);
                break;
            case 9:
                float f8 = AbstractC7998V2.f33537a;
                interfaceC5122Z.setValue((Long) obj);
                break;
            case 10:
                EnumC10262u enumC10262u2 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u2, "it");
                if (!enumC10262u2.m16368b() && !enumC10262u2.m16367a()) {
                    z8 = false;
                }
                interfaceC5122Z.setValue(Boolean.valueOf(z8));
                break;
            case 11:
                EnumC10262u enumC10262u3 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u3, "it");
                boolean m16367a = enumC10262u3.m16367a();
                List list = AbstractC8276x5.f35673a;
                interfaceC5122Z.setValue(Boolean.valueOf(m16367a));
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                EnumC10262u enumC10262u4 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u4, "it");
                boolean m16367a2 = enumC10262u4.m16367a();
                List list2 = AbstractC8276x5.f35673a;
                interfaceC5122Z.setValue(Boolean.valueOf(m16367a2));
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                String str9 = (String) obj;
                AbstractC5444k.m9028h(str9, "it");
                interfaceC5122Z.setValue(str9);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                EnumC10262u enumC10262u5 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u5, "it");
                if (enumC10262u5.m16368b()) {
                    interfaceC5122Z.setValue("Live");
                    break;
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                String str10 = (String) obj;
                AbstractC5444k.m9028h(str10, "it");
                interfaceC5122Z.setValue(str10);
                break;
            case 16:
                String str11 = (String) obj;
                AbstractC5444k.m9028h(str11, "it");
                interfaceC5122Z.setValue(str11);
                break;
            case 17:
                String str12 = (String) obj;
                AbstractC5444k.m9028h(str12, "it");
                interfaceC5122Z.setValue(str12);
                break;
            case 18:
                String str13 = (String) obj;
                AbstractC5444k.m9028h(str13, "it");
                interfaceC5122Z.setValue(str13);
                break;
            case 19:
                String str14 = (String) obj;
                AbstractC5444k.m9028h(str14, "it");
                interfaceC5122Z.setValue(str14);
                break;
            case 20:
                String str15 = (String) obj;
                AbstractC5444k.m9028h(str15, "it");
                interfaceC5122Z.setValue(str15);
                break;
            case 21:
                String str16 = (String) obj;
                AbstractC5444k.m9028h(str16, "it");
                interfaceC5122Z.setValue(str16);
                break;
            case 22:
                String str17 = (String) obj;
                AbstractC5444k.m9028h(str17, "it");
                interfaceC5122Z.setValue(str17);
                break;
            case 23:
                String str18 = (String) obj;
                AbstractC5444k.m9028h(str18, "it");
                interfaceC5122Z.setValue(str18);
                break;
            case 24:
                String str19 = (String) obj;
                AbstractC5444k.m9028h(str19, "it");
                interfaceC5122Z.setValue(str19);
                break;
            case 25:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5634e(c3223k, ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? "Show less" : "Show more", new C7829D4(i8, interfaceC5122Z));
                break;
            case 26:
                interfaceC5122Z.setValue((InterfaceC5040a) obj);
                break;
            case 27:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                interfaceC5122Z.setValue(bool);
                break;
            case 28:
                AbstractC7985T7.m13666t(interfaceC5122Z, ((Boolean) obj).booleanValue());
                break;
            default:
                EnumC2935s enumC2935s = (EnumC2935s) obj;
                AbstractC5444k.m9028h(enumC2935s, "it");
                interfaceC5122Z.setValue(enumC2935s);
                break;
        }
        return c0900b;
    }
}
