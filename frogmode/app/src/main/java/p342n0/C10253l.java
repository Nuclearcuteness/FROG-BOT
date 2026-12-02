package p342n0;

import p041E6.InterfaceC0906e;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.InterfaceC5440g;

/* renamed from: n0.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C10253l implements InterfaceC5440g {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC5042c f43715m;

    public C10253l(InterfaceC5042c interfaceC5042c) {
        this.f43715m = interfaceC5042c;
    }

    @Override // p195W6.InterfaceC5440g
    /* renamed from: a */
    public final InterfaceC0906e mo5125a() {
        return this.f43715m;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10253l) || ((C10253l) obj) == null) {
            return false;
        }
        return AbstractC5444k.m9023c(this.f43715m, ((InterfaceC5440g) obj).mo5125a());
    }

    public final int hashCode() {
        return this.f43715m.hashCode();
    }
}
