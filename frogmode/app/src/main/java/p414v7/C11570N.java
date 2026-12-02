package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;

/* renamed from: v7.N */
/* loaded from: classes.dex */
public final class C11570N implements KSerializer {

    /* renamed from: a */
    public final KSerializer f49189a;

    /* renamed from: b */
    public final C11580Y f49190b;

    public C11570N(KSerializer kSerializer) {
        AbstractC5444k.m9028h(kSerializer, "serializer");
        this.f49189a = kSerializer;
        this.f49190b = new C11580Y(kSerializer.getDescriptor());
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        if (decoder.mo15793j()) {
            return decoder.mo15791g(this.f49189a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C11570N.class == obj.getClass() && AbstractC5444k.m9023c(this.f49189a, ((C11570N) obj).f49189a);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.f49190b;
    }

    public final int hashCode() {
        return this.f49189a.hashCode();
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        if (obj != null) {
            encoder.mo15811s(this.f49189a, obj);
        } else {
            encoder.mo15802e();
        }
    }
}
