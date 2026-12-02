package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p013B4.C0339a;
import p041E6.C0900B;
import p041E6.EnumC0909h;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p383r7.C10808d;
import p406u7.InterfaceC11321a;
import p442z0.AbstractC12295c;

/* renamed from: v7.O */
/* loaded from: classes.dex */
public final class C11571O implements KSerializer {

    /* renamed from: a */
    public final Object f49191a = AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0339a(13, this));

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC11321a mo15789a = decoder.mo15789a(descriptor);
        int mo18536n = mo15789a.mo18536n(getDescriptor());
        if (mo18536n != -1) {
            throw new C10808d(AbstractC10303E.m16467u(mo18536n, "Unexpected index "));
        }
        mo15789a.mo16087b(descriptor);
        return C0900B.f3255a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E6.g, java.lang.Object] */
    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.f49191a.getValue();
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        AbstractC5444k.m9028h(obj, "value");
        encoder.mo15800a(getDescriptor()).mo16153b(getDescriptor());
    }
}
