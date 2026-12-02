package p259d7;

import java.util.Iterator;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: d7.i */
/* loaded from: classes.dex */
public final class C6898i implements InterfaceC6902m {

    /* renamed from: a */
    public final InterfaceC6902m f27694a;

    /* renamed from: b */
    public final boolean f27695b;

    /* renamed from: c */
    public final InterfaceC5042c f27696c;

    public C6898i(InterfaceC6902m interfaceC6902m, boolean z8, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC6902m, "sequence");
        AbstractC5444k.m9028h(interfaceC5042c, "predicate");
        this.f27694a = interfaceC6902m;
        this.f27695b = z8;
        this.f27696c = interfaceC5042c;
    }

    @Override // p259d7.InterfaceC6902m
    public final Iterator iterator() {
        return new C6897h(this);
    }
}
