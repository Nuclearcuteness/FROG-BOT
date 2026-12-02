package p175U4;

import com.anilili.data.model.Media;
import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p039E4.AbstractC0855q;
import p041E6.C0900B;
import p184V4.AbstractC4925I1;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5343e2;
import p193W4.C5379n2;
import p193W4.C5411w;
import p193W4.EnumC5375m2;
import p195W6.AbstractC5444k;
import p211Y4.AbstractC5773p;
import p211Y4.EnumC5776s;
import p228a5.AbstractC5927D0;
import p228a5.AbstractC5944M;
import p228a5.C5973a1;
import p228a5.EnumC6010t;
import p228a5.EnumC6012u;
import p304j$.time.YearMonth;
import p304j$.time.format.DateTimeFormatter;
import p342n0.EnumC10262u;
import p442z0.AbstractC12295c;
import p446z4.EnumC12436d;

/* renamed from: U4.j */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4785j implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f18969m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f18970n;

    public /* synthetic */ C4785j(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f18969m = i8;
        this.f18970n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f18970n;
        switch (this.f18969m) {
            case 0:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u.m16368b()));
                break;
            case 1:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                float f8 = AbstractC4775K.f18913a;
                interfaceC5122Z.setValue(str);
                break;
            case 2:
                String str2 = (String) obj;
                if (str2 != null) {
                    float f9 = AbstractC4775K.f18913a;
                    interfaceC5122Z.setValue(str2);
                    break;
                }
                break;
            case 3:
                float f10 = AbstractC4775K.f18913a;
                interfaceC5122Z.setValue((String) obj);
                break;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                interfaceC5122Z.setValue(bool);
                break;
            case 5:
                EnumC10262u enumC10262u2 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u2, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u2.m16368b() || enumC10262u2.m16367a()));
                break;
            case 6:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                float f11 = AbstractC4925I1.f19757a;
                interfaceC5122Z.setValue(bool2);
                break;
            case 7:
                float f12 = AbstractC4925I1.f19757a;
                interfaceC5122Z.setValue((Media) obj);
                break;
            case 8:
                float f13 = AbstractC4925I1.f19757a;
                interfaceC5122Z.setValue((Media) obj);
                break;
            case 9:
                float f14 = AbstractC4925I1.f19757a;
                interfaceC5122Z.setValue((Media) obj);
                break;
            case 10:
                String yearMonth = YearMonth.parse((String) interfaceC5122Z.getValue()).plusMonths(((Long) obj).longValue()).toString();
                AbstractC5444k.m9027g(yearMonth, "toString(...)");
                interfaceC5122Z.setValue(yearMonth);
                break;
            case 11:
                C5411w c5411w = (C5411w) obj;
                AbstractC5444k.m9028h(c5411w, "it");
                int i8 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(c5411w);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5379n2 c5379n2 = (C5379n2) obj;
                AbstractC5444k.m9028h(c5379n2, "it");
                int i9 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(c5379n2);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                EnumC5375m2 enumC5375m2 = (EnumC5375m2) obj;
                AbstractC5444k.m9028h(enumC5375m2, "it");
                int i10 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(enumC5375m2);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5379n2 c5379n22 = (C5379n2) obj;
                AbstractC5444k.m9028h(c5379n22, "it");
                int i11 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(c5379n22);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C5379n2 c5379n23 = (C5379n2) obj;
                AbstractC5444k.m9028h(c5379n23, "it");
                int i12 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(c5379n23);
                break;
            case 16:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "it");
                int i13 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(str3);
                break;
            case 17:
                EnumC5776s enumC5776s = (EnumC5776s) obj;
                AbstractC5444k.m9028h(enumC5776s, "it");
                DateTimeFormatter dateTimeFormatter = AbstractC5773p.f22871a;
                interfaceC5122Z.setValue(enumC5776s);
                break;
            case 18:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "it");
                interfaceC5122Z.setValue(str4);
                break;
            case 19:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "it");
                interfaceC5122Z.setValue(str5);
                break;
            case 20:
                C5973a1 c5973a1 = (C5973a1) obj;
                AbstractC5444k.m9028h(c5973a1, "field");
                Set set = AbstractC5944M.f23518a;
                interfaceC5122Z.setValue(c5973a1);
                break;
            case 21:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "name");
                interfaceC5122Z.setValue(AbstractC5927D0.m9809P((String) interfaceC5122Z.getValue(), AbstractC0855q.m1921b(str6)));
                break;
            case 22:
                EnumC10262u enumC10262u3 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u3, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u3.m16368b()));
                break;
            case 23:
                EnumC10262u enumC10262u4 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u4, "it");
                boolean m16367a = enumC10262u4.m16367a();
                List list = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(Boolean.valueOf(m16367a));
                break;
            case 24:
                EnumC12436d enumC12436d = (EnumC12436d) obj;
                AbstractC5444k.m9028h(enumC12436d, "it");
                List list2 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(enumC12436d);
                break;
            case 25:
                EnumC6012u enumC6012u = (EnumC6012u) obj;
                AbstractC5444k.m9028h(enumC6012u, "it");
                List list3 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(AbstractC5927D0.m9810Q((String) interfaceC5122Z.getValue(), enumC6012u));
                break;
            case 26:
                List list4 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue((String) obj);
                break;
            case 27:
                List list5 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue((String) obj);
                break;
            case 28:
                EnumC6010t enumC6010t = (EnumC6010t) obj;
                AbstractC5444k.m9028h(enumC6010t, "it");
                String name = enumC6010t.name();
                List list6 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(name);
                break;
            default:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "it");
                List list7 = AbstractC5927D0.f23408a;
                interfaceC5122Z.setValue(str7);
                break;
        }
        return c0900b;
    }
}
