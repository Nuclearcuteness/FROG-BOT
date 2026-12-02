package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p398t7.C11140d;

/* renamed from: v7.E */
/* loaded from: classes.dex */
public final class C11561E implements KSerializer {

    /* renamed from: a */
    public static final C11561E f49173a = new C11561E();

    /* renamed from: b */
    public static final C11578W f49174b = new C11578W("kotlin.Int", C11140d.f47427k);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Integer.valueOf(decoder.mo15797v());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49174b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15809p(((Number) obj).intValue());
    }
}
