package p329l5;

import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p320k5.C9132P2;
import p437y4.C12156N1;
import p437y4.EnumC12162P1;

/* renamed from: l5.j5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9912j5 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42294m;

    public /* synthetic */ C9912j5(int i8) {
        this.f42294m = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        NextAiringEpisode nextAiringEpisode;
        Long airingAt;
        switch (this.f42294m) {
            case 0:
                int intValue = ((Integer) obj).intValue();
                String str = (String) obj2;
                AbstractC5444k.m9028h(str, "url");
                return intValue + "|" + str;
            case 1:
                ((Integer) obj).intValue();
                C9132P2 c9132p2 = (C9132P2) obj2;
                AbstractC5444k.m9028h(c9132p2, "item");
                return Integer.valueOf(c9132p2.f38350a);
            case 2:
                ((Integer) obj).intValue();
                String str2 = (String) obj2;
                AbstractC5444k.m9028h(str2, "t");
                return str2;
            case 3:
                ((Integer) obj).intValue();
                C9132P2 c9132p22 = (C9132P2) obj2;
                AbstractC5444k.m9028h(c9132p22, "it");
                return Integer.valueOf(c9132p22.f38350a);
            case 4:
                ((Integer) obj).intValue();
                C9132P2 c9132p23 = (C9132P2) obj2;
                AbstractC5444k.m9028h(c9132p23, "it");
                return Integer.valueOf(c9132p23.f38350a);
            case 5:
                Media media = (Media) obj;
                long longValue = ((Long) obj2).longValue();
                Long valueOf = (media == null || (nextAiringEpisode = media.getNextAiringEpisode()) == null || (airingAt = nextAiringEpisode.getAiringAt()) == null) ? null : Long.valueOf(airingAt.longValue() * 1000);
                return Boolean.valueOf(valueOf != null && valueOf.longValue() > longValue && valueOf.longValue() <= System.currentTimeMillis());
            case 6:
                AbstractC5444k.m9028h((String) obj, "<unused var>");
                AbstractC5444k.m9028h((Exception) obj2, "<unused var>");
                return C0900B.f3255a;
            default:
                C12156N1 c12156n1 = (C12156N1) obj2;
                AbstractC5444k.m9028h((String) obj, "<unused var>");
                AbstractC5444k.m9028h(c12156n1, "cooldown");
                if (c12156n1.f51277b == EnumC12162P1.f51306p) {
                    return c12156n1;
                }
                return null;
        }
    }
}
