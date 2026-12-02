package p228a5;

import java.util.List;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p239b5.C6389h;
import p266e7.AbstractC7049p;
import p342n0.EnumC10262u;
import p442z0.AbstractC12295c;
import p446z4.EnumC12436d;

/* renamed from: a5.t0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6011t0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f23891m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f23892n;

    public /* synthetic */ C6011t0(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f23891m = i8;
        this.f23892n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f23892n;
        switch (this.f23891m) {
            case 0:
                EnumC6012u enumC6012u = (EnumC6012u) obj;
                AbstractC5444k.m9028h(enumC6012u, "it");
                List list = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(AbstractC5927D0.m9810Q((String) interfaceC5122Z.getValue(), enumC6012u));
                break;
            case 1:
                List list2 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue((String) obj);
                break;
            case 2:
                List list3 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue((String) obj);
                break;
            case 3:
                EnumC6010t enumC6010t = (EnumC6010t) obj;
                AbstractC5444k.m9028h(enumC6010t, "it");
                String name = enumC6010t.name();
                List list4 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(name);
                break;
            case 4:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                List list5 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(str);
                break;
            case 5:
                EnumC12436d enumC12436d = (EnumC12436d) obj;
                AbstractC5444k.m9028h(enumC12436d, "it");
                List list6 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(enumC12436d);
                break;
            case 6:
                EnumC6012u enumC6012u2 = (EnumC6012u) obj;
                AbstractC5444k.m9028h(enumC6012u2, "it");
                List list7 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(AbstractC5927D0.m9810Q((String) interfaceC5122Z.getValue(), enumC6012u2));
                break;
            case 7:
                List list8 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue((String) obj);
                break;
            case 8:
                EnumC6010t enumC6010t2 = (EnumC6010t) obj;
                AbstractC5444k.m9028h(enumC6010t2, "it");
                String name2 = enumC6010t2.name();
                List list9 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(name2);
                break;
            case 9:
                List list10 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue((String) obj);
                break;
            case 10:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                List list11 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(str2);
                break;
            case 11:
                EnumC6012u enumC6012u3 = (EnumC6012u) obj;
                AbstractC5444k.m9028h(enumC6012u3, "it");
                List list12 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(AbstractC5927D0.m9810Q((String) interfaceC5122Z.getValue(), enumC6012u3));
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                List list13 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue((String) obj);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                EnumC6010t enumC6010t3 = (EnumC6010t) obj;
                AbstractC5444k.m9028h(enumC6010t3, "it");
                String name3 = enumC6010t3.name();
                List list14 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(name3);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                List list15 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue((String) obj);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "it");
                List list16 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(str3);
                break;
            case 16:
                EnumC6008s enumC6008s = (EnumC6008s) obj;
                AbstractC5444k.m9028h(enumC6008s, "it");
                List list17 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(enumC6008s);
                break;
            case 17:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u.m16368b()));
                break;
            case 18:
                EnumC10262u enumC10262u2 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u2, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u2.m16368b()));
                break;
            case 19:
                EnumC6008s enumC6008s2 = (EnumC6008s) obj;
                AbstractC5444k.m9028h(enumC6008s2, "it");
                interfaceC5122Z.setValue(enumC6008s2);
                break;
            case 20:
                EnumC10262u enumC10262u3 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u3, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u3.m16368b()));
                break;
            case 21:
                EnumC10262u enumC10262u4 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u4, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u4.m16368b()));
                break;
            case 22:
                EnumC10262u enumC10262u5 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u5, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u5.m16368b()));
                break;
            case 23:
                EnumC10262u enumC10262u6 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u6, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u6.m16368b()));
                break;
            case 24:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "it");
                interfaceC5122Z.setValue(str4);
                break;
            case 25:
                EnumC10262u enumC10262u7 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u7, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u7.m16368b()));
                break;
            case 26:
                interfaceC5122Z.setValue(new C6389h((String) obj));
                break;
            case 27:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "it");
                interfaceC5122Z.setValue(str5);
                break;
            case 28:
                EnumC10262u enumC10262u8 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u8, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u8.m16368b()));
                break;
            default:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "it");
                interfaceC5122Z.setValue(AbstractC7049p.m12332D1(20, str6));
                break;
        }
        return c0900b;
    }
}
