package p259d7;

import java.util.Iterator;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: d7.v */
/* loaded from: classes.dex */
public final class C6911v implements InterfaceC6902m {

    /* renamed from: a */
    public final InterfaceC6902m f27721a;

    /* renamed from: b */
    public final InterfaceC5042c f27722b;

    public C6911v(InterfaceC6902m interfaceC6902m, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC6902m, "sequence");
        AbstractC5444k.m9028h(interfaceC5042c, "transformer");
        this.f27721a = interfaceC6902m;
        this.f27722b = interfaceC5042c;
    }

    @Override // p259d7.InterfaceC6902m
    public final Iterator iterator() {
        return new C6910u(this);
    }
}
