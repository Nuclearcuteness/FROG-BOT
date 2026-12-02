package p193W4;

import java.util.Comparator;
import org.json.JSONObject;
import p041E6.C0911j;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p442z0.AbstractC12295c;

/* renamed from: W4.e */
/* loaded from: classes3.dex */
public final class C5340e implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f21641m;

    public /* synthetic */ C5340e(int i8) {
        this.f21641m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f21641m) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9025e(str);
                Integer m12394L0 = AbstractC7056w.m12394L0(str);
                Integer valueOf = Integer.valueOf(m12394L0 != null ? m12394L0.intValue() : Integer.MAX_VALUE);
                String str2 = (String) obj2;
                AbstractC5444k.m9025e(str2);
                Integer m12394L02 = AbstractC7056w.m12394L0(str2);
                return AbstractC12295c.m19535l(valueOf, Integer.valueOf(m12394L02 != null ? m12394L02.intValue() : Integer.MAX_VALUE));
            case 1:
                return AbstractC12295c.m19535l(Integer.valueOf(((JSONObject) obj).optInt("order", Integer.MAX_VALUE)), Integer.valueOf(((JSONObject) obj2).optInt("order", Integer.MAX_VALUE)));
            case 2:
                return AbstractC12295c.m19535l(((C5318Y) obj).f21515e, ((C5318Y) obj2).f21515e);
            case 3:
                return AbstractC12295c.m19535l(((C5318Y) obj).f21511a, ((C5318Y) obj2).f21511a);
            case 4:
                return AbstractC12295c.m19535l(Integer.valueOf(((C5379n2) obj2).f21852i), Integer.valueOf(((C5379n2) obj).f21852i));
            case 5:
                return AbstractC12295c.m19535l(Integer.valueOf(((C5379n2) obj2).f21851h), Integer.valueOf(((C5379n2) obj).f21851h));
            case 6:
                return AbstractC12295c.m19535l(Long.valueOf(((C5379n2) obj2).f21854k), Long.valueOf(((C5379n2) obj).f21854k));
            default:
                return AbstractC12295c.m19535l((Integer) ((C0911j) obj).f3268m, (Integer) ((C0911j) obj2).f3268m);
        }
    }
}
