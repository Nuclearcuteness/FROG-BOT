package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p398t7.C11140d;

/* renamed from: v7.c0 */
/* loaded from: classes.dex */
public final class C11587c0 implements KSerializer {

    /* renamed from: a */
    public static final C11587c0 f49219a = new C11587c0();

    /* renamed from: b */
    public static final C11578W f49220b = new C11578W("kotlin.Short", C11140d.f47429m);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Short.valueOf(decoder.mo15785B());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49220b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15804g(((Number) obj).shortValue());
    }
}
