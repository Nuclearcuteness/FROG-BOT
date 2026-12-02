package p431x7;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p195W6.AbstractC5444k;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11869z;

/* renamed from: x7.z */
/* loaded from: classes3.dex */
public final class C11937z extends C11935x {

    /* renamed from: j */
    public final C11869z f50415j;

    /* renamed from: k */
    public final List f50416k;

    /* renamed from: l */
    public final int f50417l;

    /* renamed from: m */
    public int f50418m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11937z(AbstractC11847d abstractC11847d, C11869z c11869z) {
        super(abstractC11847d, c11869z, (String) null, 12);
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC5444k.m9028h(c11869z, "value");
        this.f50415j = c11869z;
        List m2332r1 = AbstractC1147p.m2332r1(c11869z.f50184m.keySet());
        this.f50416k = m2332r1;
        this.f50417l = m2332r1.size() * 2;
        this.f50418m = -1;
    }

    @Override // p431x7.C11935x, p431x7.AbstractC11913b
    /* renamed from: F */
    public final AbstractC11857n mo19114F(String str) {
        AbstractC5444k.m9028h(str, "tag");
        return this.f50418m % 2 == 0 ? AbstractC11858o.m19045b(str) : (AbstractC11857n) AbstractC1125G.m2222a0(str, this.f50415j);
    }

    @Override // p431x7.C11935x, p431x7.AbstractC11913b
    /* renamed from: R */
    public final String mo19126R(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return (String) this.f50416k.get(i8 / 2);
    }

    @Override // p431x7.C11935x, p431x7.AbstractC11913b
    /* renamed from: T */
    public final AbstractC11857n mo19128T() {
        return this.f50415j;
    }

    @Override // p431x7.C11935x
    /* renamed from: Y */
    public final C11869z mo19128T() {
        return this.f50415j;
    }

    @Override // p431x7.C11935x, p431x7.AbstractC11913b, p406u7.InterfaceC11321a
    /* renamed from: b */
    public final void mo16087b(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
    }

    @Override // p431x7.C11935x, p406u7.InterfaceC11321a
    /* renamed from: n */
    public final int mo18536n(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        int i8 = this.f50418m;
        if (i8 >= this.f50417l - 1) {
            return -1;
        }
        int i9 = i8 + 1;
        this.f50418m = i9;
        return i9;
    }
}
