package p109M4;

import android.net.Uri;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.SourceVariant;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p069I.C1522f;
import p100L4.EnumC2935s;
import p159S4.AbstractC4167m0;
import p159S4.EnumC4098O0;
import p159S4.EnumC4110S1;
import p159S4.EnumC4170n0;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.C6457l;
import p266e7.AbstractC7049p;
import p342n0.EnumC10262u;
import p350o0.C10333c;
import p442z0.AbstractC12295c;

/* renamed from: M4.F */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3010F implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f10845m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f10846n;

    public /* synthetic */ C3010F(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f10845m = i8;
        this.f10846n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String str = null;
        boolean z8 = true;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f10846n;
        switch (this.f10845m) {
            case 0:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    interfaceC5122Z.setValue(uri);
                    break;
                }
                break;
            case 1:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                interfaceC5122Z.setValue(AbstractC7049p.m12332D1(2000, str2));
                break;
            case 2:
                interfaceC5122Z.setValue(new C6457l(((C6457l) obj).f25998a));
                break;
            case 3:
                interfaceC5122Z.setValue(new C6457l(((C6457l) obj).f25998a));
                break;
            case 4:
                EnumC10262u enumC10262u = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u.m16368b()));
                break;
            case 5:
                if (((Boolean) obj).booleanValue()) {
                    str = "Episodes watched";
                } else {
                    String str3 = (String) interfaceC5122Z.getValue();
                    if (!AbstractC5444k.m9023c(str3, "Episodes watched")) {
                        str = str3;
                    }
                }
                interfaceC5122Z.setValue(str);
                break;
            case 6:
                if (((Boolean) obj).booleanValue()) {
                    str = "Close";
                } else {
                    String str4 = (String) interfaceC5122Z.getValue();
                    if (!AbstractC5444k.m9023c(str4, "Close")) {
                        str = str4;
                    }
                }
                interfaceC5122Z.setValue(str);
                break;
            case 7:
                Integer num = (Integer) obj;
                num.getClass();
                C1522f c1522f = AbstractC4167m0.f15566a;
                interfaceC5122Z.setValue(num);
                break;
            case 8:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "it");
                C1522f c1522f2 = AbstractC4167m0.f15566a;
                interfaceC5122Z.setValue(str5);
                break;
            case 9:
                EnumC4098O0 enumC4098O0 = (EnumC4098O0) obj;
                AbstractC5444k.m9028h(enumC4098O0, "it");
                C1522f c1522f3 = AbstractC4167m0.f15566a;
                interfaceC5122Z.setValue(enumC4098O0);
                break;
            case 10:
                EnumC4170n0 enumC4170n0 = (EnumC4170n0) obj;
                AbstractC5444k.m9028h(enumC4170n0, "it");
                C1522f c1522f4 = AbstractC4167m0.f15566a;
                interfaceC5122Z.setValue(enumC4170n0);
                break;
            case 11:
                Category category = (Category) obj;
                AbstractC5444k.m9028h(category, "it");
                interfaceC5122Z.setValue(category);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "it");
                interfaceC5122Z.setValue(str6);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                SourceVariant sourceVariant = (SourceVariant) obj;
                AbstractC5444k.m9028h(sourceVariant, "it");
                interfaceC5122Z.setValue(sourceVariant);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                interfaceC5122Z.setValue(bool);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                EnumC2935s enumC2935s = (EnumC2935s) obj;
                AbstractC5444k.m9028h(enumC2935s, "it");
                interfaceC5122Z.setValue(enumC2935s);
                break;
            case 16:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "it");
                interfaceC5122Z.setValue(str7);
                break;
            case 17:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                interfaceC5122Z.setValue(bool2);
                break;
            case 18:
                EnumC4110S1 enumC4110S1 = (EnumC4110S1) obj;
                AbstractC5444k.m9028h(enumC4110S1, "it");
                interfaceC5122Z.setValue(enumC4110S1);
                break;
            case 19:
                EnumC4098O0 enumC4098O02 = (EnumC4098O0) obj;
                AbstractC5444k.m9028h(enumC4098O02, "it");
                interfaceC5122Z.setValue(enumC4098O02);
                break;
            case 20:
                String str8 = (String) obj;
                AbstractC5444k.m9028h(str8, "it");
                interfaceC5122Z.setValue(str8);
                break;
            case 21:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                interfaceC5122Z.setValue(bool3);
                break;
            case 22:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "it");
                interfaceC5122Z.setValue(episodeItem.getPipeId());
                break;
            case 23:
                EnumC10262u enumC10262u2 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u2, "it");
                interfaceC5122Z.setValue(Boolean.valueOf(enumC10262u2.m16368b()));
                break;
            case 24:
                interfaceC5122Z.setValue((InterfaceC1041r) obj);
                break;
            case 25:
                InterfaceC1041r interfaceC1041r = (InterfaceC1041r) obj;
                AbstractC5444k.m9028h(interfaceC1041r, "it");
                interfaceC5122Z.setValue(interfaceC1041r);
                break;
            case 26:
                EnumC10262u enumC10262u3 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u3, "it");
                if (!enumC10262u3.m16368b() && !enumC10262u3.m16367a()) {
                    z8 = false;
                }
                interfaceC5122Z.setValue(Boolean.valueOf(z8));
                break;
            case 27:
                EnumC10262u enumC10262u4 = (EnumC10262u) obj;
                AbstractC5444k.m9028h(enumC10262u4, "it");
                if (!enumC10262u4.m16368b() && !enumC10262u4.m16367a()) {
                    z8 = false;
                }
                interfaceC5122Z.setValue(Boolean.valueOf(z8));
                break;
            case 28:
                interfaceC5122Z.setValue(new C6457l(((C6457l) obj).f25998a));
                break;
            default:
                InterfaceC1041r interfaceC1041r2 = (InterfaceC1041r) obj;
                AbstractC5444k.m9028h(interfaceC1041r2, "it");
                interfaceC5122Z.setValue(new C10333c(interfaceC1041r2.mo2086a(0L)));
                break;
        }
        return c0900b;
    }
}
