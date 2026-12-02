package p344n2;

import java.util.List;
import p011B2.AbstractC0318b;
import p361p2.AbstractC10569j;

/* renamed from: n2.f */
/* loaded from: classes3.dex */
public final class C10276f extends AbstractC0318b {

    /* renamed from: p */
    public final List f43768p;

    /* renamed from: q */
    public final long f43769q;

    public C10276f(long j8, List list) {
        super(0L, list.size() - 1);
        this.f43769q = j8;
        this.f43768p = list;
    }

    @Override // p011B2.InterfaceC0329m
    /* renamed from: a */
    public final long mo839a() {
        m806b();
        AbstractC10569j abstractC10569j = (AbstractC10569j) this.f43768p.get((int) this.f1014o);
        return this.f43769q + abstractC10569j.f44813q + abstractC10569j.f44811o;
    }

    @Override // p011B2.InterfaceC0329m
    /* renamed from: h */
    public final long mo840h() {
        m806b();
        return this.f43769q + ((AbstractC10569j) this.f43768p.get((int) this.f1014o)).f44813q;
    }
}
