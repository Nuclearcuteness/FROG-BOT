package p431x7;

import java.util.LinkedHashMap;
import p041E6.C0907f;
import p195W6.AbstractC5444k;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.C11839C;
import p423w7.C11849f;
import p423w7.C11851h;
import p423w7.C11869z;

/* renamed from: x7.A */
/* loaded from: classes3.dex */
public final class C11901A extends C11934w {

    /* renamed from: i */
    public String f50308i;

    /* renamed from: j */
    public boolean f50309j;

    @Override // p431x7.C11934w
    /* renamed from: K */
    public final AbstractC11857n mo19072K() {
        return new C11869z((LinkedHashMap) this.f50407h);
    }

    @Override // p431x7.C11934w
    /* renamed from: N */
    public final void mo19073N(String str, AbstractC11857n abstractC11857n) {
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(abstractC11857n, "element");
        if (!this.f50309j) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f50407h;
            String str2 = this.f50308i;
            if (str2 == null) {
                AbstractC5444k.m9032l("tag");
                throw null;
            }
            linkedHashMap.put(str2, abstractC11857n);
            this.f50309j = true;
            return;
        }
        if (abstractC11857n instanceof AbstractC11841E) {
            this.f50308i = ((AbstractC11841E) abstractC11857n).mo19035a();
            this.f50309j = false;
        } else {
            if (abstractC11857n instanceof C11869z) {
                throw AbstractC11931t.m19149b(C11839C.f50135b);
            }
            if (!(abstractC11857n instanceof C11849f)) {
                throw new C0907f();
            }
            throw AbstractC11931t.m19149b(C11851h.f50151b);
        }
    }
}
