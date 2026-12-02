package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p398t7.C11140d;

/* renamed from: v7.K */
/* loaded from: classes.dex */
public final class C11567K implements KSerializer {

    /* renamed from: a */
    public static final C11567K f49184a = new C11567K();

    /* renamed from: b */
    public static final C11578W f49185b = new C11578W("kotlin.Long", C11140d.f47428l);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Long.valueOf(decoder.mo15790e());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49185b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15813w(((Number) obj).longValue());
    }
}
