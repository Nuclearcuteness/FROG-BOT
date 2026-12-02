package p413v6;

import org.chromium.net.UrlRequest;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p439y6.AbstractC12273a;
import p439y6.EnumC12276d;
import p442z0.AbstractC12295c;

/* renamed from: v6.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C11551d implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f49161m;

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC12273a abstractC12273a = (AbstractC12273a) obj;
        switch (this.f49161m) {
            case 0:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return Double.valueOf(abstractC12273a.f51854c ? 6.0d : 98.0d);
            case 1:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51861j;
            case 2:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                boolean z8 = abstractC12273a.f51853b == EnumC12276d.f51865m;
                boolean z9 = abstractC12273a.f51854c;
                return Double.valueOf((!z8 ? z9 : z9) ? 10.0d : 90.0d);
            case 3:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51859h;
            case 4:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return Double.valueOf(abstractC12273a.f51854c ? 20.0d : 95.0d);
            case 5:
                AbstractC5444k.m9028h(abstractC12273a, "it");
                return C11554g.m18826d();
            case 6:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51859h;
            case 7:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return Double.valueOf(abstractC12273a.f51854c ? new C11548a(24.0d, 24.0d, 29.0d, 34.0d).m18823a(abstractC12273a.f51855d) : 98.0d);
            case 8:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51858g;
            case 9:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51856e;
            case 10:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51860i;
            case 11:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return Double.valueOf(abstractC12273a.f51854c ? 80.0d : 30.0d);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return C11554g.m18825c(abstractC12273a);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51856e;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return Double.valueOf(abstractC12273a.f51854c ? 40.0d : 80.0d);
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC5444k.m9028h(abstractC12273a, "it");
                return C11554g.m18826d();
            case 16:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                boolean z10 = abstractC12273a.f51853b == EnumC12276d.f51865m;
                boolean z11 = abstractC12273a.f51854c;
                return Double.valueOf(z10 ? z11 ? 10.0d : 90.0d : z11 ? 20.0d : 100.0d);
            case 17:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51861j;
            case 18:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return Double.valueOf(abstractC12273a.f51854c ? 20.0d : 100.0d);
            case 19:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51861j;
            case 20:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return Double.valueOf(abstractC12273a.f51854c ? 30.0d : 90.0d);
            case 21:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51858g;
            case 22:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                boolean z12 = abstractC12273a.f51853b == EnumC12276d.f51865m;
                boolean z13 = abstractC12273a.f51854c;
                return Double.valueOf(z12 ? z13 ? 90.0d : 25.0d : z13 ? 80.0d : 40.0d);
            case 23:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51856e;
            case 24:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51856e;
            case 25:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51857f;
            case 26:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51858g;
            case 27:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51859h;
            case 28:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return Double.valueOf(abstractC12273a.f51854c ? 90.0d : 10.0d);
            default:
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return C11554g.m18825c(abstractC12273a);
        }
    }
}
