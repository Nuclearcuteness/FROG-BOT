package p431x7;

import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5444k;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.C11849f;

/* renamed from: x7.y */
/* loaded from: classes3.dex */
public final class C11936y extends AbstractC11913b {

    /* renamed from: f */
    public final C11849f f50412f;

    /* renamed from: g */
    public final int f50413g;

    /* renamed from: h */
    public int f50414h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11936y(AbstractC11847d abstractC11847d, C11849f c11849f) {
        super(abstractC11847d, null);
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC5444k.m9028h(c11849f, "value");
        this.f50412f = c11849f;
        this.f50413g = c11849f.f50146m.size();
        this.f50414h = -1;
    }

    @Override // p431x7.AbstractC11913b
    /* renamed from: F */
    public final AbstractC11857n mo19114F(String str) {
        AbstractC5444k.m9028h(str, "tag");
        return this.f50412f.get(Integer.parseInt(str));
    }

    @Override // p431x7.AbstractC11913b
    /* renamed from: R */
    public final String mo19126R(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return String.valueOf(i8);
    }

    @Override // p431x7.AbstractC11913b
    /* renamed from: T */
    public final AbstractC11857n mo19128T() {
        return this.f50412f;
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: n */
    public final int mo18536n(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        int i8 = this.f50414h;
        if (i8 >= this.f50413g - 1) {
            return -1;
        }
        int i9 = i8 + 1;
        this.f50414h = i9;
        return i9;
    }
}
