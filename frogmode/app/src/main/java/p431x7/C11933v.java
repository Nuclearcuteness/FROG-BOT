package p431x7;

import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5444k;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;

/* renamed from: x7.v */
/* loaded from: classes3.dex */
public final class C11933v extends AbstractC11913b {

    /* renamed from: f */
    public final AbstractC11857n f50399f;

    public /* synthetic */ C11933v(AbstractC11847d abstractC11847d, AbstractC11857n abstractC11857n) {
        this(abstractC11847d, abstractC11857n, null);
    }

    @Override // p431x7.AbstractC11913b
    /* renamed from: F */
    public final AbstractC11857n mo19114F(String str) {
        AbstractC5444k.m9028h(str, "tag");
        if (str == "primitive") {
            return this.f50399f;
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // p431x7.AbstractC11913b
    /* renamed from: T */
    public final AbstractC11857n mo19128T() {
        return this.f50399f;
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: n */
    public final int mo18536n(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11933v(AbstractC11847d abstractC11847d, AbstractC11857n abstractC11857n, String str) {
        super(abstractC11847d, str);
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC5444k.m9028h(abstractC11857n, "value");
        this.f50399f = abstractC11857n;
        this.f50359a.add("primitive");
    }
}
