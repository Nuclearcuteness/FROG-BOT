package p431x7;

import p042E7.C0943p;
import p195W6.AbstractC5444k;
import p423w7.AbstractC11847d;

/* renamed from: x7.n */
/* loaded from: classes3.dex */
public final class C11925n extends C11922k {

    /* renamed from: c */
    public final AbstractC11847d f50386c;

    /* renamed from: d */
    public int f50387d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11925n(C0943p c0943p, AbstractC11847d abstractC11847d) {
        super(c0943p);
        AbstractC5444k.m9028h(abstractC11847d, "json");
        this.f50386c = abstractC11847d;
    }

    @Override // p431x7.C11922k
    /* renamed from: a */
    public final void mo19136a() {
        this.f50383b = true;
        this.f50387d++;
    }

    @Override // p431x7.C11922k
    /* renamed from: b */
    public final void mo19137b() {
        this.f50383b = false;
        m19143h("\n");
        int i8 = this.f50387d;
        for (int i9 = 0; i9 < i8; i9++) {
            m19143h(this.f50386c.f50143a.f50168f);
        }
    }

    @Override // p431x7.C11922k
    /* renamed from: c */
    public final void mo19138c() {
        if (this.f50383b) {
            this.f50383b = false;
        } else {
            mo19137b();
        }
    }

    @Override // p431x7.C11922k
    /* renamed from: k */
    public final void mo19146k() {
        m19140e(' ');
    }

    @Override // p431x7.C11922k
    /* renamed from: l */
    public final void mo19147l() {
        this.f50387d--;
    }
}
