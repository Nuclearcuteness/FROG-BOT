package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.C0926y;

/* renamed from: v7.p0 */
/* loaded from: classes.dex */
public final class C11613p0 implements KSerializer {

    /* renamed from: a */
    public static final C11613p0 f49261a = new C11613p0();

    /* renamed from: b */
    public static final C11557A f49262b = AbstractC11572P.m18850a("kotlin.UShort", C11587c0.f49219a);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return new C0926y(decoder.mo15796r(f49262b).mo15785B());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49262b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15810q(f49262b).mo15804g(((C0926y) obj).f3291m);
    }
}
