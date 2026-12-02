package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p398t7.C11140d;

/* renamed from: v7.y */
/* loaded from: classes.dex */
public final class C11624y implements KSerializer {

    /* renamed from: a */
    public static final C11624y f49284a = new C11624y();

    /* renamed from: b */
    public static final C11578W f49285b = new C11578W("kotlin.Float", C11140d.f47426j);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Float.valueOf(decoder.mo15787D());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49285b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15812t(((Number) obj).floatValue());
    }
}
