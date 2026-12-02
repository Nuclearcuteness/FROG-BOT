package p125O4;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p225a2.C5901y;
import p266e7.AbstractC7056w;

/* renamed from: O4.A2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3253A2 extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public static final C3253A2 f11749u = new C3253A2(1, AbstractC3265D2.class, "rateLimitOf", "rateLimitOf(Ljava/io/IOException;)Lcom/anilili/playback/RateLimited;", 1);

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object obj2;
        List list;
        IOException iOException = (IOException) obj;
        AbstractC5444k.m9028h(iOException, "p0");
        String str = null;
        if (iOException instanceof C5901y) {
            C5901y c5901y = (C5901y) iOException;
            if (c5901y.f23223q == 429) {
                Iterator it = c5901y.f23224r.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj2).getKey(), "Retry-After", true)) {
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) obj2;
                if (entry != null && (list = (List) entry.getValue()) != null) {
                    str = (String) AbstractC1147p.m2301M0(list);
                }
                return new C3269E2(str);
            }
        }
        return null;
    }
}
