package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p398t7.C11140d;

/* renamed from: v7.j */
/* loaded from: classes.dex */
public final class C11600j implements KSerializer {

    /* renamed from: a */
    public static final C11600j f49241a = new C11600j();

    /* renamed from: b */
    public static final C11578W f49242b = new C11578W("kotlin.Byte", C11140d.f47423g);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Byte.valueOf(decoder.mo15798y());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49242b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15806k(((Number) obj).byteValue());
    }
}
