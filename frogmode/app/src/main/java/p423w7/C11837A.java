package p423w7;

import java.util.LinkedHashMap;
import p195W6.AbstractC5444k;

/* renamed from: w7.A */
/* loaded from: classes.dex */
public final class C11837A {

    /* renamed from: a */
    public final LinkedHashMap f50130a = new LinkedHashMap();

    /* renamed from: a */
    public final C11869z m19033a() {
        return new C11869z(this.f50130a);
    }

    /* renamed from: b */
    public final AbstractC11857n m19034b(String str, AbstractC11857n abstractC11857n) {
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(abstractC11857n, "element");
        return (AbstractC11857n) this.f50130a.put(str, abstractC11857n);
    }
}
