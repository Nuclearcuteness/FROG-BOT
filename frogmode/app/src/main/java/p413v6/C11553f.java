package p413v6;

import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaRelationEdge;
import java.util.List;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p150R4.C3829T;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p398t7.C11137a;
import p423w7.C11852i;
import p423w7.C11860q;
import p439y6.AbstractC12273a;
import p439y6.EnumC12276d;
import p442z0.AbstractC12295c;
import p445z3.C12367H;

/* renamed from: v6.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C11553f implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f49163m;

    public /* synthetic */ C11553f(int i8) {
        this.f49163m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        double d8;
        switch (this.f49163m) {
            case 0:
                AbstractC12273a abstractC12273a = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                break;
            case 1:
                AbstractC12273a abstractC12273a2 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a2, "scheme");
                break;
            case 2:
                AbstractC12273a abstractC12273a3 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a3, "scheme");
                break;
            case 3:
                AbstractC12273a abstractC12273a4 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a4, "scheme");
                boolean z8 = abstractC12273a4.f51853b == EnumC12276d.f51865m;
                boolean z9 = abstractC12273a4.f51854c;
                break;
            case 4:
                AbstractC12273a abstractC12273a5 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a5, "scheme");
                break;
            case 5:
                AbstractC12273a abstractC12273a6 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a6, "scheme");
                break;
            case 6:
                AbstractC12273a abstractC12273a7 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a7, "scheme");
                break;
            case 7:
                AbstractC12273a abstractC12273a8 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a8, "scheme");
                boolean z10 = abstractC12273a8.f51853b == EnumC12276d.f51865m;
                boolean z11 = abstractC12273a8.f51854c;
                if (z10) {
                    if (z11) {
                        d8 = 10.0d;
                    }
                    d8 = 100.0d;
                } else {
                    if (z11) {
                        d8 = 20.0d;
                    }
                    d8 = 100.0d;
                }
                break;
            case 8:
                AbstractC12273a abstractC12273a9 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a9, "scheme");
                break;
            case 9:
                AbstractC12273a abstractC12273a10 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a10, "scheme");
                break;
            case 10:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                break;
            case 11:
                AbstractC12273a abstractC12273a11 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a11, "scheme");
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((C12367H) obj).f52239b = true;
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((C12367H) obj).f52239b = true;
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C11137a c11137a = (C11137a) obj;
                AbstractC5444k.m9028h(c11137a, "$this$buildSerialDescriptor");
                C11137a.m18398a(c11137a, "JsonPrimitive", new C11860q(new C3829T(10)));
                C11137a.m18398a(c11137a, "JsonNull", new C11860q(new C3829T(11)));
                C11137a.m18398a(c11137a, "JsonLiteral", new C11860q(new C3829T(12)));
                C11137a.m18398a(c11137a, "JsonObject", new C11860q(new C3829T(13)));
                C11137a.m18398a(c11137a, "JsonArray", new C11860q(new C3829T(14)));
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                c11852i.f50155d = true;
                c11852i.f50158g = true;
                c11852i.f50153b = false;
                break;
            case 16:
                break;
            case 17:
                AbstractC5444k.m9028h((List) obj, "it");
                break;
            case 18:
                Media media = (Media) obj;
                AbstractC5444k.m9028h(media, "it");
                FuzzyDate startDate = media.getStartDate();
                if (startDate == null || (r0 = startDate.getYear()) == null) {
                    Integer seasonYear = media.getSeasonYear();
                    if (seasonYear == null) {
                        break;
                    }
                }
                break;
            case 19:
                Media media2 = (Media) obj;
                AbstractC5444k.m9028h(media2, "it");
                FuzzyDate startDate2 = media2.getStartDate();
                if (startDate2 == null || (r10 = startDate2.getMonth()) == null) {
                    break;
                }
                break;
            case 20:
                Media media3 = (Media) obj;
                AbstractC5444k.m9028h(media3, "it");
                FuzzyDate startDate3 = media3.getStartDate();
                if (startDate3 == null || (r10 = startDate3.getDay()) == null) {
                    break;
                }
                break;
            case 21:
                Media media4 = (Media) obj;
                AbstractC5444k.m9028h(media4, "it");
                break;
            case 22:
                MediaRelationEdge mediaRelationEdge = (MediaRelationEdge) obj;
                AbstractC5444k.m9028h(mediaRelationEdge, "it");
                break;
            case 23:
                MediaRelationEdge mediaRelationEdge2 = (MediaRelationEdge) obj;
                AbstractC5444k.m9028h(mediaRelationEdge2, "it");
                break;
            case 24:
                C11852i c11852i2 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i2, "$this$Json");
                c11852i2.f50154c = true;
                break;
            default:
                C11852i c11852i3 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i3, "$this$Json");
                c11852i3.f50154c = true;
                break;
        }
        return C0900B.f3255a;
    }
}
