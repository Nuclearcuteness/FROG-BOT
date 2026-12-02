package p093K6;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.Media;
import java.util.List;
import org.chromium.net.UrlRequest;
import p039E4.C0799B;
import p041E6.C0900B;
import p041E6.C0911j;
import p150R4.AbstractC3853Z;
import p159S4.AbstractC4107R1;
import p159S4.C4116U1;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p228a5.AbstractC5988i;
import p236b2.AbstractC6325k;
import p239b5.AbstractC6426z0;
import p300i5.AbstractC7972S3;
import p442z0.AbstractC12295c;

/* renamed from: K6.b */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2715b implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f9701m;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f9701m) {
            case 0:
                String str = (String) obj;
                InterfaceC2721h interfaceC2721h = (InterfaceC2721h) obj2;
                AbstractC5444k.m9028h(str, "acc");
                AbstractC5444k.m9028h(interfaceC2721h, "element");
                if (str.length() != 0) {
                    break;
                } else {
                    break;
                }
            case 1:
                Long l8 = (Long) obj;
                Long l9 = (Long) obj2;
                AbstractC5444k.m9028h(l8, "current");
                AbstractC5444k.m9028h(l9, "proposed");
                break;
            case 2:
                AbstractC6325k abstractC6325k = (AbstractC6325k) obj;
                AbstractC6325k abstractC6325k2 = (AbstractC6325k) obj2;
                long j8 = abstractC6325k.f25551r;
                long j9 = abstractC6325k2.f25551r;
                break;
            case 3:
                ((Integer) obj2).getClass();
                AbstractC5427e.m8914a(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 4:
                ((Integer) obj2).getClass();
                AbstractC5852a.m9667f(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 5:
                ((Integer) obj2).getClass();
                AbstractC5852a.m9668g(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 6:
                ((Integer) obj2).getClass();
                AbstractC7972S3.m13587b(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 7:
                ((Integer) obj2).getClass();
                AbstractC3853Z.m7068a(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 8:
                ((Integer) obj).intValue();
                C0911j c0911j = (C0911j) obj2;
                AbstractC5444k.m9028h(c0911j, "list");
                break;
            case 9:
                ((Integer) obj).intValue();
                List list = (List) obj2;
                AbstractC5444k.m9028h(list, "row");
                break;
            case 10:
                ((Integer) obj).intValue();
                EpisodeItem episodeItem = (EpisodeItem) obj2;
                AbstractC5444k.m9028h(episodeItem, "episode");
                break;
            case 11:
                ((Integer) obj).intValue();
                EpisodeItem episodeItem2 = (EpisodeItem) obj2;
                AbstractC5444k.m9028h(episodeItem2, "episode");
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((Integer) obj).intValue();
                C4116U1 c4116u1 = (C4116U1) obj2;
                AbstractC5444k.m9028h(c4116u1, "card");
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((Integer) obj2).getClass();
                AbstractC4107R1.m7288q(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((Integer) obj2).getClass();
                AbstractC4107R1.m7287p(AbstractC5157r.m8587h0(7), (C5155q) obj);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                ((Integer) obj2).getClass();
                AbstractC4582z.m7602a(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 16:
                ((Integer) obj2).getClass();
                AbstractC4554b0.m7598d(AbstractC5157r.m8587h0(7), (C5155q) obj);
                break;
            case 17:
                ((Integer) obj).intValue();
                Media media = (Media) obj2;
                AbstractC5444k.m9028h(media, "item");
                break;
            case 18:
                ((Integer) obj).intValue();
                C0799B c0799b = (C0799B) obj2;
                AbstractC5444k.m9028h(c0799b, "item");
                break;
            case 19:
                ((Integer) obj).intValue();
                C0799B c0799b2 = (C0799B) obj2;
                AbstractC5444k.m9028h(c0799b2, "item");
                break;
            case 20:
                ((Integer) obj).intValue();
                Media media2 = (Media) obj2;
                AbstractC5444k.m9028h(media2, "item");
                break;
            case 21:
                ((Integer) obj2).getClass();
                AbstractC5988i.m9875s(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 22:
                int intValue = ((Integer) obj).intValue();
                AbstractC5444k.m9028h((List) obj2, "<unused var>");
                break;
            case 23:
                ((Integer) obj2).getClass();
                AbstractC6426z0.m10983i(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 24:
                ((Integer) obj2).getClass();
                AbstractC6426z0.m10983i(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 25:
                ((Integer) obj2).getClass();
                AbstractC6426z0.m10983i(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 26:
                ((Integer) obj2).getClass();
                AbstractC6426z0.m10994t(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 27:
                ((Integer) obj2).getClass();
                AbstractC6426z0.m10994t(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 28:
                ((Integer) obj2).getClass();
                AbstractC6426z0.m10994t(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            default:
                ((Integer) obj2).getClass();
                AbstractC6426z0.m10995u(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C2715b(int i8, int i9) {
        this.f9701m = i9;
    }
}
