package p445z3;

import java.util.LinkedHashMap;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;

/* renamed from: z3.T */
/* loaded from: classes.dex */
public final class C12378T {

    /* renamed from: b */
    public static final LinkedHashMap f52265b = new LinkedHashMap();

    /* renamed from: a */
    public final LinkedHashMap f52266a = new LinkedHashMap();

    /* renamed from: a */
    public final void m19619a(AbstractC12377S abstractC12377S) {
        AbstractC5444k.m9028h(abstractC12377S, "navigator");
        String m15040y = AbstractC8970b.m15040y(abstractC12377S.getClass());
        if (m15040y.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        LinkedHashMap linkedHashMap = this.f52266a;
        AbstractC12377S abstractC12377S2 = (AbstractC12377S) linkedHashMap.get(m15040y);
        if (AbstractC5444k.m9023c(abstractC12377S2, abstractC12377S)) {
            return;
        }
        boolean z8 = false;
        if (abstractC12377S2 != null && abstractC12377S2.f52264b) {
            z8 = true;
        }
        if (z8) {
            throw new IllegalStateException(("Navigator " + abstractC12377S + " is replacing an already attached " + abstractC12377S2).toString());
        }
        if (!abstractC12377S.f52264b) {
            return;
        }
        throw new IllegalStateException(("Navigator " + abstractC12377S + " is already attached to another NavController").toString());
    }

    /* renamed from: b */
    public final AbstractC12377S m19620b(String str) {
        AbstractC5444k.m9028h(str, "name");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        AbstractC12377S abstractC12377S = (AbstractC12377S) this.f52266a.get(str);
        if (abstractC12377S != null) {
            return abstractC12377S;
        }
        throw new IllegalStateException(AbstractC5147m.m8443n("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
