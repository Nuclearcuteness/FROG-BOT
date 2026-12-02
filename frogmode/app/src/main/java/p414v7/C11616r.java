package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p398t7.C11140d;

/* renamed from: v7.r */
/* loaded from: classes.dex */
public final class C11616r implements KSerializer {

    /* renamed from: a */
    public static final C11616r f49266a = new C11616r();

    /* renamed from: b */
    public static final C11578W f49267b = new C11578W("kotlin.Double", C11140d.f47425i);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Double.valueOf(decoder.mo15788E());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49267b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15803f(((Number) obj).doubleValue());
    }
}
