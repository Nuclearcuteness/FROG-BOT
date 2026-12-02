package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: v7.B */
/* loaded from: classes.dex */
public final class C11558B implements InterfaceC11625z {

    /* renamed from: a */
    public final /* synthetic */ KSerializer f49169a;

    public C11558B(KSerializer kSerializer) {
        this.f49169a = kSerializer;
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{this.f49169a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        throw new IllegalStateException("unsupported");
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        throw new IllegalStateException("unsupported");
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
