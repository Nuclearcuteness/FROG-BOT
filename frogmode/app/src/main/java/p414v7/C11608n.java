package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p398t7.C11140d;

/* renamed from: v7.n */
/* loaded from: classes.dex */
public final class C11608n implements KSerializer {

    /* renamed from: a */
    public static final C11608n f49253a = new C11608n();

    /* renamed from: b */
    public static final C11578W f49254b = new C11578W("kotlin.Char", C11140d.f47424h);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Character.valueOf(decoder.mo15794k());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49254b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15814z(((Character) obj).charValue());
    }
}
