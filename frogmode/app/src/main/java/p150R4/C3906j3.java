package p150R4;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.Media;
import com.anilili.data.model.ProviderData;
import com.anilili.data.model.SourceVariant;
import java.net.URI;
import java.util.Arrays;
import org.chromium.net.UrlRequest;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p062H0.C1353I;
import p100L4.C2880c2;
import p100L4.EnumC2935s;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p159S4.C4119V1;
import p159S4.EnumC4098O0;
import p167T4.AbstractC4554b0;
import p184V4.AbstractC4912E0;
import p184V4.C4977g;
import p186V6.InterfaceC5042c;
import p188W.C5173z;
import p193W4.C5364k;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p349o.AbstractC10303E;
import p359p0.C10505M;
import p359p0.C10516Y;
import p423w7.C11852i;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;

/* renamed from: R4.j3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3906j3 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f14264m;

    public /* synthetic */ C3906j3(int i8) {
        this.f14264m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f14264m) {
            case 0:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                c10516y.m16925g(1);
                return c0900b;
            case 1:
                C4119V1 c4119v1 = (C4119V1) obj;
                AbstractC5444k.m9028h(c4119v1, "entry");
                return AbstractC10303E.m16467u(c4119v1.m7324b().getId(), "watch-order-");
            case 2:
                Media media = (Media) obj;
                AbstractC5444k.m9028h(media, "media");
                return AbstractC10303E.m16467u(media.getId(), "suggested-");
            case 3:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5632c(c3223k);
                return c0900b;
            case 4:
                EnumC4098O0 enumC4098O0 = (EnumC4098O0) obj;
                AbstractC5444k.m9028h(enumC4098O0, "it");
                return enumC4098O0.name();
            case 5:
                ProviderData providerData = (ProviderData) obj;
                AbstractC5444k.m9028h(providerData, "provider");
                return AbstractC6904o.m12212y0(AbstractC1147p.m2292D0(providerData.getSub()), AbstractC1147p.m2292D0(providerData.getDub()));
            case 6:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "it");
                return Boolean.valueOf(episodeItem.getFiller());
            case 7:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                if (str.equals("auto")) {
                    return "Auto";
                }
                C12263z1 c12263z1 = C12263z1.f51811a;
                return C12263z1.m19477e(str);
            case 8:
                Category category = (Category) obj;
                AbstractC5444k.m9028h(category, "it");
                return category == Category.DUB ? "Dub" : "Sub";
            case 9:
                SourceVariant sourceVariant = (SourceVariant) obj;
                AbstractC5444k.m9028h(sourceVariant, "it");
                return sourceVariant.getLabel();
            case 10:
                EnumC2935s enumC2935s = (EnumC2935s) obj;
                AbstractC5444k.m9028h(enumC2935s, "it");
                return enumC2935s == EnumC2935s.f10602q ? "Best" : enumC2935s.f10606n;
            case 11:
                return AbstractC0203L.m511l(((Integer) obj).intValue(), "p");
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5173z c5173z = AbstractC4554b0.f17667a;
                return Boolean.TRUE;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return AbstractC10303E.m16467u(((Integer) obj).intValue(), "dl_row_");
            case AbstractC12295c.f51960e /* 15 */:
                C4977g c4977g = (C4977g) obj;
                AbstractC5444k.m9028h(c4977g, "next");
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5184q0(c4977g.m8213b());
                return c0900b;
            case 16:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                return str2;
            case 17:
                ((Boolean) obj).getClass();
                C10505M c10505m = AbstractC4912E0.f19679a;
                return c0900b;
            case 18:
                C10516Y c10516y2 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y2, "$this$graphicsLayer");
                c10516y2.m16925g(1);
                return c0900b;
            case 19:
                C1353I c1353i = (C1353I) obj;
                AbstractC5444k.m9028h(c1353i, "$this$drawWithContent");
                c1353i.m2900a();
                AbstractC10303E.m16457k(c1353i, AbstractC4912E0.f19679a, 0L, 0L, 0.0f, null, null, 62);
                return c0900b;
            case 20:
                JSONObject jSONObject = (JSONObject) obj;
                AbstractC5444k.m9028h(jSONObject, "it");
                String optString = jSONObject.optString("name");
                AbstractC5444k.m9027g(optString, "optString(...)");
                return optString;
            case 21:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "match");
                String m12388F0 = AbstractC7056w.m12388F0((String) ((C1127I) c7045l.m12317a()).get(1), "&amp;", "&", false);
                C5364k c5364k = C5364k.f21771a;
                String m8846e = C5364k.m8846e((String) ((C1127I) c7045l.m12317a()).get(2));
                String uri = new URI("https://demonicscans.org").resolve(m12388F0).toString();
                AbstractC5444k.m9027g(uri, "toString(...)");
                return new C5411w(m8846e, uri);
            case 22:
                AbstractC5444k.m9028h((C5411w) obj, "it");
                return Boolean.valueOf(!AbstractC7049p.m12354c1(r0.f22017a));
            case 23:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "it");
                C5364k c5364k2 = C5364k.f21771a;
                return AbstractC7056w.m12388F0(C5364k.m8847f(str3), "+", "%20", false);
            case 24:
                C7045l c7045l2 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l2, "it");
                return AbstractC7056w.m12388F0(AbstractC7056w.m12388F0((String) ((C1127I) c7045l2.m12317a()).get(1), "&amp;", "&", false), " ", "%20", false);
            case 25:
                C7045l c7045l3 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l3, "it");
                return (String) ((C1127I) c7045l3.m12317a()).get(1);
            case 26:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                return c0900b;
            case 27:
                Byte b8 = (Byte) obj;
                b8.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b8}, 1));
            case 28:
                Byte b9 = (Byte) obj;
                b9.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b9}, 1));
            default:
                C0911j c0911j = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j, "it");
                return (String) c0911j.f3269n;
        }
    }
}
