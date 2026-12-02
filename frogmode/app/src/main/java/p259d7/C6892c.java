package p259d7;

import java.util.Iterator;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: d7.c */
/* loaded from: classes.dex */
public final class C6892c implements InterfaceC6902m {

    /* renamed from: a */
    public final /* synthetic */ int f27680a = 1;

    /* renamed from: b */
    public final InterfaceC5042c f27681b;

    /* renamed from: c */
    public final Object f27682c;

    public C6892c(InterfaceC6902m interfaceC6902m, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC5042c, "keySelector");
        this.f27682c = interfaceC6902m;
        this.f27681b = interfaceC5042c;
    }

    @Override // p259d7.InterfaceC6902m
    public final Iterator iterator() {
        switch (this.f27680a) {
            case 0:
                return new C6891b(((InterfaceC6902m) this.f27682c).iterator(), this.f27681b);
            default:
                return new C6901l(this);
        }
    }

    public C6892c(InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC5042c, "getNextValue");
        this.f27682c = interfaceC5040a;
        this.f27681b = interfaceC5042c;
    }
}
