package p273f5;

import p008B.C0183B;
import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5046g;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: f5.n */
/* loaded from: classes3.dex */
public final class C7281n implements InterfaceC5046g {

    /* renamed from: m */
    public static final C7281n f29680m = new C7281n();

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Boolean) obj2).getClass();
        C5155q c5155q = (C5155q) obj3;
        int intValue = ((Number) obj4).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
        if ((intValue & 129) == 128 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4582z.m7613l("MyAnimeList", "Tags shown as lists", "MyAnimeList has no custom lists, so Frog Anime shows your tags as lists instead. Untick a tag to keep it off My List — it stays on MyAnimeList untouched.", null, c5155q, 54);
        }
        return C0900B.f3255a;
    }
}
