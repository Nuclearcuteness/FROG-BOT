package p259d7;

import java.util.Iterator;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: d7.k */
/* loaded from: classes3.dex */
public final class C6900k implements InterfaceC6902m {

    /* renamed from: a */
    public final InterfaceC6902m f27702a;

    /* renamed from: b */
    public final InterfaceC5042c f27703b;

    /* renamed from: c */
    public final InterfaceC5042c f27704c;

    public C6900k(InterfaceC6902m interfaceC6902m, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        AbstractC5444k.m9028h(interfaceC6902m, "sequence");
        AbstractC5444k.m9028h(interfaceC5042c, "transformer");
        this.f27702a = interfaceC6902m;
        this.f27703b = interfaceC5042c;
        this.f27704c = interfaceC5042c2;
    }

    @Override // p259d7.InterfaceC6902m
    public final Iterator iterator() {
        return new C6899j(this);
    }
}
