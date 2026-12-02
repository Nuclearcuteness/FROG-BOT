package p329l5;

import java.util.List;
import org.chromium.net.UrlRequest;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p193W4.C5398s1;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p304j$.time.format.DateTimeFormatter;
import p320k5.C9203X2;
import p342n0.EnumC10262u;
import p359p0.C10516Y;
import p442z0.AbstractC12295c;

/* renamed from: l5.s2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9990s2 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f42763m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f42764n;

    public /* synthetic */ C9990s2(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f42763m = i8;
        this.f42764n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8 = 5;
        boolean z8 = true;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f42764n;
        switch (this.f42763m) {
            case 0:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                c10516y.m16921a(AbstractC9761T2.m15925n(interfaceC5122Z) ? 0.45f : 1.0f);
                break;
            case 1:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                interfaceC5122Z.setValue(AbstractC7049p.m12332D1(80, str));
                break;
            case 2:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                interfaceC5122Z.setValue(AbstractC7049p.m12332D1(80, str2));
                break;
            case 3:
                C9203X2 c9203x2 = (C9203X2) obj;
                AbstractC5444k.m9028h(c9203x2, "it");
                break;
            case 4:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "it");
                interfaceC5122Z.setValue(AbstractC7049p.m12332D1(80, str3));
                break;
            case 5:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "it");
                interfaceC5122Z.setValue(str4);
                break;
            case 6:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "it");
                interfaceC5122Z.setValue(str5);
                break;
            case 7:
                Integer num = (Integer) obj;
                num.getClass();
                interfaceC5122Z.setValue(num);
                break;
            case 8:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "it");
                interfaceC5122Z.setValue(str6);
                break;
            case 9:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "it");
                List list = AbstractC9674J4.f40847a;
                interfaceC5122Z.setValue(str7);
                break;
            case 10:
                String str8 = (String) obj;
                AbstractC5444k.m9028h(str8, "it");
                interfaceC5122Z.setValue(str8);
                break;
            case 11:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u.m16368b()));
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                List list2 = (List) interfaceC5122Z.getValue();
                interfaceC0425y.mo988c(list2.size(), null, new C9647G4(8, list2), new C6928a(new C5398s1(list2, interfaceC5122Z, i8), true, -1091073711));
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                String str9 = (String) obj;
                AbstractC5444k.m9028h(str9, "it");
                interfaceC5122Z.setValue(str9);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                String str10 = (String) obj;
                AbstractC5444k.m9028h(str10, "it");
                interfaceC5122Z.setValue(str10);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                String str11 = (String) obj;
                AbstractC5444k.m9028h(str11, "it");
                interfaceC5122Z.setValue(str11);
                break;
            case 16:
                String str12 = (String) obj;
                AbstractC5444k.m9028h(str12, "it");
                interfaceC5122Z.setValue(str12);
                break;
            case 17:
                EnumC10262u enumC10262u2 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u2, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u2.m16367a()));
                break;
            case 18:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                interfaceC5122Z.setValue(bool);
                break;
            case 19:
                String str13 = (String) obj;
                AbstractC5444k.m9028h(str13, "it");
                DateTimeFormatter dateTimeFormatter = AbstractC9802X7.f41586a;
                interfaceC5122Z.setValue(str13);
                break;
            case 20:
                String str14 = (String) obj;
                AbstractC5444k.m9028h(str14, "it");
                DateTimeFormatter dateTimeFormatter2 = AbstractC9802X7.f41586a;
                interfaceC5122Z.setValue(str14);
                break;
            case 21:
                EnumC10262u enumC10262u3 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u3, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u3.m16368b()));
                break;
            default:
                EnumC10262u enumC10262u4 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u4, "it");
                if (!enumC10262u4.m16368b() && !enumC10262u4.m16367a()) {
                    z8 = false;
                }
                interfaceC5122Z.setValue(Boolean.valueOf(z8));
                break;
        }
        return c0900b;
    }
}
