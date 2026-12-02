package p420w4;

import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.MediaPage;
import com.anilili.data.model.SkipTimes;
import java.util.Arrays;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p008B.C0199J;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p423w7.AbstractC11857n;
import p423w7.C11852i;
import p431x7.AbstractC11910J;
import p437y4.AbstractC12248u1;
import p437y4.C12120B1;
import p437y4.C12234q;
import p437y4.C12243t;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;
import p445z3.C12367H;

/* renamed from: w4.u */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11826u implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f50098m;

    public /* synthetic */ C11826u(int i8) {
        this.f50098m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f50098m) {
            case 0:
                C12367H c12367h = (C12367H) obj;
                AbstractC5444k.m9028h(c12367h, "$this$navigate");
                c12367h.f52239b = true;
                return c0900b;
            case 1:
                C12367H c12367h2 = (C12367H) obj;
                AbstractC5444k.m9028h(c12367h2, "$this$navigate");
                c12367h2.f52239b = true;
                return c0900b;
            case 2:
                C12367H c12367h3 = (C12367H) obj;
                AbstractC5444k.m9028h(c12367h3, "$this$navigate");
                if (AbstractC7049p.m12354c1("watch/{id}/{provider}/{category}/{episode}?showEpisodes={showEpisodes}&autoAdvanced={autoAdvanced}&fullscreen={fullscreen}&startMs={startMs}")) {
                    throw new IllegalArgumentException("Cannot pop up to an empty route");
                }
                c12367h3.f52242e = "watch/{id}/{provider}/{category}/{episode}?showEpisodes={showEpisodes}&autoAdvanced={autoAdvanced}&fullscreen={fullscreen}&startMs={startMs}";
                c12367h3.f52241d = -1;
                c12367h3.f52243f = false;
                C0199J c0199j = new C0199J();
                c0199j.f694a = true;
                c12367h3.f52243f = c0199j.m491a();
                c12367h3.f52244g = c0199j.m492b();
                return c0900b;
            case 3:
                C12367H c12367h4 = (C12367H) obj;
                AbstractC5444k.m9028h(c12367h4, "$this$navigate");
                if (AbstractC7049p.m12354c1("watch/{id}/{provider}/{category}/{episode}?showEpisodes={showEpisodes}&autoAdvanced={autoAdvanced}&fullscreen={fullscreen}&startMs={startMs}")) {
                    throw new IllegalArgumentException("Cannot pop up to an empty route");
                }
                c12367h4.f52242e = "watch/{id}/{provider}/{category}/{episode}?showEpisodes={showEpisodes}&autoAdvanced={autoAdvanced}&fullscreen={fullscreen}&startMs={startMs}";
                c12367h4.f52241d = -1;
                c12367h4.f52243f = false;
                C0199J c0199j2 = new C0199J();
                c0199j2.f694a = true;
                c12367h4.f52243f = c0199j2.m491a();
                c12367h4.f52244g = c0199j2.m492b();
                return c0900b;
            case 4:
                ((Long) obj).getClass();
                return c0900b;
            case 5:
                C12367H c12367h5 = (C12367H) obj;
                AbstractC5444k.m9028h(c12367h5, "$this$navigate");
                c12367h5.f52239b = true;
                return c0900b;
            case 6:
                C12367H c12367h6 = (C12367H) obj;
                AbstractC5444k.m9028h(c12367h6, "$this$navigate");
                c12367h6.f52239b = true;
                return c0900b;
            case 7:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry, "<destruct>");
                String str = (String) entry.getKey();
                AbstractC11857n abstractC11857n = (AbstractC11857n) entry.getValue();
                StringBuilder sb = new StringBuilder();
                AbstractC11910J.m19092a(sb, str);
                sb.append(':');
                sb.append(abstractC11857n);
                String sb2 = sb.toString();
                AbstractC5444k.m9027g(sb2, "toString(...)");
                return sb2;
            case 8:
                Map.Entry entry2 = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry2, "it");
                return "\"" + entry2.getKey() + "\":" + entry2.getValue();
            case 9:
                return Boolean.valueOf(!AbstractC1147p.m2294F0(C12234q.f51674g, ((C12243t) obj).f51735g));
            case 10:
                EpisodesResult episodesResult = (EpisodesResult) obj;
                AbstractC5444k.m9028h(episodesResult, "it");
                C7047n c7047n = AbstractC12248u1.f51752a;
                return Long.valueOf(episodesResult.getCutOff().isEmpty() ? 7200000L : Math.min(7200000L, 600000L));
            case 11:
                AbstractC5444k.m9028h((MediaPage) obj, "it");
                return Boolean.valueOf(!r12.getItems().isEmpty());
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C12120B1 c12120b1 = (C12120B1) obj;
                AbstractC5444k.m9028h(c12120b1, "it");
                return AbstractC5147m.m8428G(c12120b1.m19357a(), ":", c12120b1.m19358b().getRoute());
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                return Boolean.valueOf(C12263z1.f51820j.contains(str2));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C12120B1 c12120b12 = (C12120B1) obj;
                AbstractC5444k.m9028h(c12120b12, "it");
                return AbstractC5147m.m8428G(c12120b12.m19357a(), ":", c12120b12.m19358b().getRoute());
            case AbstractC12295c.f51960e /* 15 */:
                return Boolean.valueOf(((SkipTimes) obj) != null);
            case 16:
                AbstractC5444k.m9028h((String) obj, "it");
                return c0900b;
            case 17:
                AbstractC5444k.m9028h((String) obj, "it");
                return c0900b;
            case 18:
                Byte b8 = (Byte) obj;
                b8.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b8}, 1));
            case 19:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                return c0900b;
            case 20:
                C11852i c11852i2 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i2, "$this$Json");
                c11852i2.f50154c = true;
                return c0900b;
            default:
                C11852i c11852i3 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i3, "$this$Json");
                c11852i3.f50154c = true;
                return c0900b;
        }
    }
}
